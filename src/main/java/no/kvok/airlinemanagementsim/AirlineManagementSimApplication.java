package no.kvok.airlinemanagementsim;

import no.kvok.airlinemanagementsim.utils.CSVUtils;
import no.kvok.airlinemanagementsim.world.airport.Airport;
import no.kvok.airlinemanagementsim.world.airport.AirportDTO;
import no.kvok.airlinemanagementsim.world.airport.AirportRepository;
import no.kvok.airlinemanagementsim.world.airport.runways.Runway;
import no.kvok.airlinemanagementsim.world.airport.runways.RunwayDTO;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

@SpringBootApplication
public class AirlineManagementSimApplication {

    public static void main(String[] args) {
        SpringApplication.run(AirlineManagementSimApplication.class, args);
    }


    /**
     * Populates MongoDB database with airport details,
     * @param repository airportDetails Repository
     */
    @Bean
    ApplicationRunner runner(AirportRepository repository) {
        return args -> {
            ObjectMapper objectMapper = new ObjectMapper();
            if (repository.existsById("00FL")){ // random ass ID, but should still work for confirming the existence of documents in the db.

                System.out.println("Skipping population of airports");
            }
            else{
                Map<String, Airport> airportMap = new HashMap<>();
                try{
                    File airportsFile = new File("src/main/resources/external/airports.csv");
                    BufferedReader airportReader = new BufferedReader(new FileReader(airportsFile));
                    Stream<String> lines = airportReader.lines().skip(1);
                    lines.forEach((String line) -> {
                        AirportDTO dto = new AirportDTO(CSVUtils.parseLine(line));
                        airportMap.put(dto.identification,new Airport(dto));
                    });

                    File runwaysFile = new File("src/main/resources/external/runways.csv");
                    BufferedReader runwayReader = new BufferedReader(new FileReader(runwaysFile));
                    Stream<String> runwayLines = runwayReader.lines().skip(1);
                    runwayLines.forEach((String line) -> {
                        RunwayDTO dto = new RunwayDTO(CSVUtils.parseLine(line));
                        airportMap.get(dto.airport).addRunway(new Runway(dto));
                    });
                    Stream<Airport> airportStream = airportMap.values().stream().filter((Airport airport) -> !airport.icaoCode.isEmpty());
                    repository.saveAll(airportStream.toList());
                } catch (JacksonException e) {
                    throw new RuntimeException(e);
                }
            }
        };
    }
}
