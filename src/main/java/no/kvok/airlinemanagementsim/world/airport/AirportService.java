package no.kvok.airlinemanagementsim.world.airport;

import no.kvok.airlinemanagementsim.utils.CSVUtils;
import no.kvok.airlinemanagementsim.world.airport.runways.Runway;
import no.kvok.airlinemanagementsim.world.airport.runways.RunwayDTO;
import no.kvok.airlinemanagementsim.world.weather.Weather;
import org.springframework.boot.ApplicationRunner;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

@Service
public class AirportService{

    private final AirportRepository airportRepository;


    public AirportService(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    @Cacheable("airport")
    public Airport findAirportByIcaoCode(String icaoCode){
        return airportRepository.findAirportByIcaoCode(icaoCode);
    }
    @Cacheable(cacheNames = "airport")
    public Airport findAirportByIataCode(String iataCode){
        return airportRepository.findAirportByIataCode(iataCode);
    }

    public Airport updateWeatherforAirport(String icaoCode){
        Airport airport = airportRepository.findAirportByIcaoCode(icaoCode);

        StringBuilder sb = new StringBuilder();
        sb.append("https://api.open-meteo.com/v1/forecast?");
        sb.append("latitude=");
        sb.append(airport.getLocation().getX());
        sb.append("&longitude=");
        sb.append(airport.getLocation().getY());
        sb.append("&daily=wind_direction_10m_dominant,temperature_2m_mean,wind_speed_10m_mean,visibility_mean&forecast_days=1&wind_speed_unit=ms&");

        try(HttpClient client = HttpClient.newBuilder().build()){
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(sb.toString()))
                    .build();

            ObjectMapper objectMapper = new ObjectMapper();
            String result = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .join();
            JsonNode jsonNode = objectMapper.readTree(result).get("daily");
            Weather weather = new Weather.Builder()
                    .temperature(jsonNode.get("temperature_2m_mean").get(0).asDouble())
                    .windSpeed(jsonNode.get("wind_speed_10m_mean").get(0).asDouble())
                    .windDirection(jsonNode.get("wind_direction_10m_dominant").get(0).asInt())
                    .visibility(jsonNode.get("visibility_mean").get(0).asDouble()).build();

            airport.addWeatherInfo(LocalDateTime.parse(jsonNode.get("time").get(0).asString()),weather);

            airportRepository.save(airport);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return airport;
    }

    /**
     * Populates MongoDB database with airport and country details.
     * @param repository airportDetails Repository
     */
    @Bean
    ApplicationRunner airportPopulator(AirportRepository repository) {
        return args -> {
            if (repository.existsById("ZHCC")){ // random ass ID, but should still work for confirming the existence of documents in the db.

                System.out.println("Skipping population of airports");
            }
            else{
                Map<String, Airport> airportMap = new HashMap<>();
                try{
                    // Acquired from https://ourairports.com/data/
                    File airportsFile = new File("src/main/resources/external/airports/airports.csv");
                    CSVUtils.performAction(airportsFile,(line)->{
                        AirportDTO dto = new AirportDTO(CSVUtils.parseLine(line));
                        airportMap.put(dto.identification,new Airport(dto));
                    });

                    // Same source
                    File runwaysFile = new File("src/main/resources/external/airports/runways.csv");
                    CSVUtils.performAction(runwaysFile,(line)->{
                        RunwayDTO dto = new RunwayDTO(CSVUtils.parseLine(line));
                        airportMap.get(dto.airport).addRunway(new Runway(dto));
                    });
                    Stream<Airport> airportStream = airportMap.values().stream().filter((Airport airport) -> !airport.getIcaoCode().isEmpty());
                    repository.saveAll(airportStream.toList());
                } catch (JacksonException e) {
                    throw new RuntimeException(e);
                }
            }
        };
    }

}
