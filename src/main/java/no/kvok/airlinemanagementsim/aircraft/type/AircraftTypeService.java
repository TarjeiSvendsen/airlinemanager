package no.kvok.airlinemanagementsim.aircraft.type;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@Service
public class AircraftTypeService {

    private final AircraftTypeRepository repository;
    private final Logger logger = LoggerFactory.getLogger(AircraftTypeService.class);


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


    @Async
    @Bean
    CompletableFuture<String> aircraftTypePopulator(AircraftTypeRepository repository, ObjectMapper mapper) {
            if (repository.findAircraftTypeByIcaoCode("A318") != null){ // random ID, but works for confirming the existence of documents in the db.
                logger.info("Skipping ingestion of aircraft types");
                return CompletableFuture.completedFuture("Skipping ingestion of aircraft types");
            }
            else{
                // Using the ICAO code as the key.
                Map<String, AircraftType> aircraftTypeMap = new HashMap<>();
                String folderPrefix = "src/main/resources/external/aircraft";

                try(Stream<Path> files = Files.walk(new File(folderPrefix).toPath())){
                    Stream<Path> aircraftFiles = files.filter(path -> path.getFileName().toString().endsWith(".json"));
                    for (Path path: aircraftFiles.toList()){
                        JsonNode typeNode = mapper.readTree(path);
                        AircraftTypeDTO dto = new AircraftTypeDTO(typeNode);
                        aircraftTypeMap.put(dto.getIcaoCode(),new AircraftType(dto));
                    }
                    logger.info("Finished ingesting {} aircraft",aircraftTypeMap.size());
                    repository.saveAll(aircraftTypeMap.values());
                    return CompletableFuture.completedFuture("Completed ingestion of aircraft types");
                } catch (JacksonException | IOException e) {
                    throw new RuntimeException(e);
                }
            }

    }
}
