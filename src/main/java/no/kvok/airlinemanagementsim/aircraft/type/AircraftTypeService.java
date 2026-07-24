package no.kvok.airlinemanagementsim.aircraft.type;

import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.springframework.boot.ApplicationRunner;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.time.LocalDate;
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

    public boolean queryAircraftTypeExists(String code){
        return repository.existsById(code);
    }

    @Bean
    ApplicationRunner aircraftTypePopulator(AircraftTypeRepository repository,ObjectMapper mapper) {
        return _ -> {
            if (repository.existsById("A319")){ // random ID, but works for confirming the existence of documents in the db.

                System.out.println("Skipping population of aircraft");
            }
            else{
                // Using the ICAO code as the key.
                Map<String, AircraftType> aircraftTypeMap = new HashMap<>();
                try{

                    // Acquired from: https://www.icao.int/operational-safety/doc-8643-aircraft-type-designators/search
                    File completeIcaoFile = new File("src/main/resources/external/aircraft/AircraftTypes.json");
                    JsonNode icaoNodes = mapper.readTree(completeIcaoFile);
                    for (JsonNode node : icaoNodes){
                        aircraftTypeMap.put(node.get("Designator").asString(),new AircraftType(new AircraftTypeDTO(node)));
                    }

                    // Manually collected...
                    File aircraftTypeLiveryFile = new File("src/main/resources/external/aircraft/liveries/aircraft_liveries.csv");
                    Map<String,List<AircraftType.LiveryInformation>> liveryMap = new HashMap<>();
                    Map<String,Integer> headers = CSVUtils.getColumnIndexes(aircraftTypeLiveryFile);

                    CSVUtils.performAction(aircraftTypeLiveryFile,line -> {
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
                    // Information collected from Jane's All the World's Aircraft
                    File developmentMilestonesFile = new File("src/main/resources/external/aircraft/janes_development_milestones.csv");
                    Map<String,Integer> milestoneHeaders = CSVUtils.getColumnIndexes(developmentMilestonesFile);
                    CSVUtils.performAction(developmentMilestonesFile, line ->{
                        List<String> lines = CSVUtils.parseLine(line);
                        AircraftType.DevelopmentMilestones developmentMilestones = new AircraftType.DevelopmentMilestones(
                                CSVUtils.parseDate(lines.get(milestoneHeaders.get("rolled_out"))),
                                CSVUtils.parseDate(lines.get(milestoneHeaders.get("first_flight"))),
                                CSVUtils.parseDate(lines.get(milestoneHeaders.get("certification"))),
                                CSVUtils.parseDate(lines.get(milestoneHeaders.get("entered_service")))
                        );
                        if (aircraftTypeMap.containsKey(lines.get(milestoneHeaders.get("icao")))){
                            aircraftTypeMap.get(lines.get(milestoneHeaders.get("icao"))).setDevelopmentMilestones(developmentMilestones);
                        }
                    });

                    repository.saveAll(aircraftTypeMap.values());
                } catch (JacksonException e) {
                    throw new RuntimeException(e);
                }
            }
        };
    }
}
