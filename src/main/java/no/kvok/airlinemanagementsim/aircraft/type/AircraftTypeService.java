package no.kvok.airlinemanagementsim.aircraft.type;

import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.springframework.boot.ApplicationRunner;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AircraftTypeService {

    private final AircraftTypeRepository repository;

    public AircraftTypeService(AircraftTypeRepository repository) {
        this.repository = repository;
    }

    @Cacheable(cacheNames = "manufacturer")
    public List<AircraftType> findAircraftTypeByManufacturer(String manufacturerName){
        return repository.findAircraftTypesByManufacturer(manufacturerName).toList();
    }

    @Cacheable(cacheNames = "aircraftTypeIcao")
    public AircraftType findAircraftTypeByIcaoCode(String code){
        return repository.findAircraftTypeByIcaoCode(code);
    }


    @Bean
    ApplicationRunner aircraftTypePopulator(AircraftTypeRepository repository,ObjectMapper mapper) {
        return args -> {
            if (repository.existsById("A319")){ // random ID, but works for confirming the existence of documents in the db.

                System.out.println("Skipping population of aircraft");
            }
            else{
                // Using the ICAO code as the key.
                Map<String,EngineType> engineTypeMap = new HashMap<>();
                Map<String, AircraftType> aircraftTypeMap = new HashMap<>();
                try{
                    // Compiled manually from information gathered from Jane's All the World's Aircraft and Skybrary.com
                    File aircraftTypeFile = new File("src/main/resources/external/aircraft/skybrary_and_janes_aircraft.csv");
                    CSVUtils.performAction(aircraftTypeFile,line -> {
                        AircraftTypeDTO dto = new AircraftTypeDTO(CSVUtils.getColumnIndexes(aircraftTypeFile),CSVUtils.parseLine(line));
                        aircraftTypeMap.put(dto.getIcaoCode(),new AircraftType(dto));
                    });


                    File aircraftTypeLiveryFile = new File("src/main/resources/external/aircraft/liveries/aircraft_liveries.csv");
                    Map<String,List<AircraftType.LiveryInformation>> liveryMap = new HashMap<>();
                    CSVUtils.performAction(aircraftTypeLiveryFile,line -> {

                        Map<String,Integer> headers = CSVUtils.getColumnIndexes(aircraftTypeLiveryFile);
                        List<String> lines = CSVUtils.parseLine(line);
                        AircraftType.LiveryInformation info = new AircraftType.LiveryInformation(
                                lines.get(headers.get("aircraft_engine_type")),
                                lines.get(headers.get("aircraft_wing_type")),
                                lines.get(headers.get("livery_name")),
                                lines.get(headers.get("livery_landed_url")),
                                lines.get(headers.get("livery_flight_url"))
                                );

                        if (!liveryMap.containsKey(lines.get(headers.get("aircraft_icao")))){
                            liveryMap.put(lines.get(headers.get("aircraft_icao")),new ArrayList<>());
                            liveryMap.get(lines.get(headers.get("aircraft_icao"))).add(info);
                        }
                        else {
                            liveryMap.get(lines.get(headers.get("aircraft_icao"))).add(info);
                        }
                    });
                    for (String key: liveryMap.keySet()){
                        aircraftTypeMap.get(key).setLiveryInformation(liveryMap.get(key));
                    }

                    repository.saveAll(aircraftTypeMap.values());
                } catch (JacksonException e) {
                    throw new RuntimeException(e);
                }
            }
        };
    }
}
