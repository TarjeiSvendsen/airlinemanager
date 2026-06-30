package no.kvok.airlinemanagementsim;

import no.kvok.airlinemanagementsim.utils.CSVUtils;
import no.kvok.airlinemanagementsim.world.airport.Airport;
import no.kvok.airlinemanagementsim.world.airport.AirportDTO;
import no.kvok.airlinemanagementsim.world.airport.AirportRepository;
import no.kvok.airlinemanagementsim.world.airport.runways.Runway;
import no.kvok.airlinemanagementsim.world.airport.runways.RunwayDTO;
import no.kvok.airlinemanagementsim.world.country.Country;
import no.kvok.airlinemanagementsim.world.country.CountryDTO;
import no.kvok.airlinemanagementsim.world.country.CountryRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tools.jackson.core.JacksonException;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@SpringBootApplication
public class AirlineManagementSimApplication {

    static void main(String[] args) {
        SpringApplication.run(AirlineManagementSimApplication.class, args);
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
    @Bean
    ApplicationRunner countryPopulator(CountryRepository repository) {
        return args -> {
            if (repository.existsById("NO")){
                System.out.println("Skipping population of countries");
            }
            else{
                Map<String,Country> countries = new HashMap<>(300);
                try{
                    // Acquired from: https://github.com/lukes/ISO-3166-Countries-with-Regional-Codes/blob/master/all/all.csv
                    File countryFile = new File("src/main/resources/external/countries/iso_countries.csv");
                    CSVUtils.performAction(countryFile, (line)-> {
                        CountryDTO dto = new CountryDTO(CSVUtils.parseLine(line));
                        countries.put(dto.alpha3,new Country(dto));
                    });

                    // Acquired from: https://ourworldindata.org/grapher/number-airline-passengers
                    File travelFile = new File("src/main/resources/external/countries/travel_numbers_by_year.csv");
                    CSVUtils.performAction(travelFile,(line)->{
                        List<String> params = CSVUtils.parseLine(line);
                        if (countries.containsKey(params.get(1))){
                            countries.get(params.get(1)).addTravelStat(Integer.parseInt(params.get(2)),Double.parseDouble(params.get(3)));
                        }
                    });

                    // Acquired from: https://www.kaggle.com/datasets/warnely/warnely-country-risk-dataset
                    File travelRiskFile = new File("src/main/resources/external/countries/travel_risk.csv");
                    CSVUtils.performAction(travelRiskFile,(line)->{
                        List<String> params = CSVUtils.parseLine(line);
                        if (countries.containsKey(params.get(1))){
                            countries.get(params.get(1)).setTravelRisk(new Country.TravelRisk(Integer.parseInt(params.get(4)),params.get(5)));
                        }
                    });


                    repository.saveAll(countries.values());
                } catch (JacksonException e) {
                    throw new RuntimeException(e);
                }
            }
        };
    }
}
