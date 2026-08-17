package no.kvok.airlinemanagementsim.world.airport;

import no.kvok.airlinemanagementsim.utils.AirportUtils;
import no.kvok.airlinemanagementsim.utils.CSVUtils;
import no.kvok.airlinemanagementsim.world.airport.runways.Runway;
import no.kvok.airlinemanagementsim.world.airport.runways.RunwayDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.data.geo.Shape;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@Service
public class AirportService{

    private final Logger logger = LoggerFactory.getLogger(AirportService.class);
    private final AirportRepository airportRepository;


    public AirportService(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    @Cacheable(cacheNames = "airport")
    public Airport findAirportByIcaoCode(String icaoCode){
        return airportRepository.findAirportByIcaoCode(icaoCode);
    }

    @Cacheable(cacheNames = "airport")
    public Airport findAirportByIataCode(String iataCode){
        return airportRepository.findAirportByIataCode(iataCode);
    }

    @Cacheable(cacheNames = "country")
    public List<Airport> findAirportsByAlpha2CountryCode(String isoCode,Map<String,String> requestParams){
        Stream<Airport> airports = airportRepository.findAirportsByIsoCountry(isoCode);
        airports = AirportUtils.filterStreamBasedOnRequestParams(airports,requestParams);
        return airports.toList();
    }

    @Cacheable(cacheNames = "continent")
    public List<Airport> findAirportsByContinentCode(String continentCode,Map<String,String> requestParams){
        Stream<Airport> airports = airportRepository.findAirportsByContinent(continentCode);
        airports = AirportUtils.filterStreamBasedOnRequestParams(airports,requestParams);
        return airports.toList();
    }

    @Cacheable(cacheNames = "airportArea")
    public List<Airport> findAllWithinArea(Shape shape,Map<String,String> requestParams){
        Stream<Airport> airports = airportRepository.findAllByLocationWithin(shape);
        airports = AirportUtils.filterStreamBasedOnRequestParams(airports,requestParams);
        return airports.toList();
    }

    @Cacheable(cacheNames = "airportAreaMin")
    public List<AirportController.MinimalAirportDTO> findAllMinimalWithinArea(Shape shape, Map<String,String> requestParams){
        Stream<Airport> airports = airportRepository.findAllByLocationWithin(shape);
        airports = AirportUtils.filterStreamBasedOnRequestParams(airports,requestParams);
        List<AirportController.MinimalAirportDTO> airportDTOS = new ArrayList<>();
        airports.forEach(airport -> airportDTOS.add(new AirportController.MinimalAirportDTO(airport.getName(),airport.getIataCode(),airport.getIcaoCode(),airport.getLocation())));
        return airportDTOS;
    }


    /**
     * Populates MongoDB database with airport and country details.
     * @param repository airportDetails Repository
     */
    @Async
    @Bean
    CompletableFuture<String> airportPopulator(AirportRepository repository) {
            if (repository.existsById("ZHCC")){ // random ass ID, but should still work for confirming the existence of documents in the db.
                logger.info("Skipping ingestion of airports");
                return CompletableFuture.completedFuture("Skipping ingestion of airports");
            }
            else{
                Map<String, Airport> airportMap = new HashMap<>();
                try{
                    // Acquired from https://ourairports.com/data/
                    File airportsFile = new File("src/main/resources/external/airports/airports.csv");
                    CSVUtils.performAction(airportsFile,(line)->{
                        AirportDTO dto = new AirportDTO(CSVUtils.parseLine(line,','));
                        airportMap.put(dto.identification,new Airport(dto));
                    });

                    // Same source
                    File runwaysFile = new File("src/main/resources/external/airports/runways.csv");
                    Map<String,Integer> headers = CSVUtils.getColumnIndexes(runwaysFile);
                    CSVUtils.performAction(runwaysFile,(line)->{
                        RunwayDTO dto = new RunwayDTO(headers,CSVUtils.parseLine(line,','));
                        airportMap.get(dto.airport).addRunway(new Runway(dto));
                    });
                    Stream<Airport> airportStream = filterAirportStream(airportMap);

                    logger.info("Finished ingesting {} airports",airportMap.size());

                    repository.saveAll(airportStream.toList());
                    return CompletableFuture.completedFuture("Finished ingesting airports");
                } catch (JacksonException e) {
                    throw new RuntimeException(e);
                }
            }
    }

    private static Stream<Airport> filterAirportStream(Map<String, Airport> airportMap) {
        Stream<Airport> airportStream = airportMap.values().stream();

        airportStream = airportStream.filter((Airport airport) -> !airport.getIcaoCode().isEmpty());
        // Filters away heliports for now, will probably be readded sometime in the future, but unsure...
        airportStream = airportStream.filter(airport -> !airport.getType().equals("heliport"));
        airportStream = airportStream.filter(airport -> !airport.getType().equals("closed")); // Filters if the airport is closed
        airportStream = airportStream.filter(airport -> !airport.getType().equals("balloonport")); // Filters away balloon ports
        airportStream = airportStream.filter(airport -> !airport.getType().equals("seaplane_base")); // Filters away seaplane bases
        airportStream = airportStream.filter(airport -> !airport.getRunways().isEmpty()); // Filters away airports with no available runway info.

        airportStream = airportStream.filter((Airport airport) -> !airport.getIataCode().isEmpty()); // Filtering to further reduce the amount of airports to a more manageable size.

        return airportStream;
    }

}
