package no.kvok.airlinemanagementsim.aircraft.type;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.stream.Stream;

public interface AircraftTypeRepository extends MongoRepository<AircraftType,String> {

    Stream<AircraftType> findAircraftTypesByManufacturer(String manufacturer);

    Stream<AircraftType> findAircraftTypesByModel(String model);
    
    Stream<AircraftType> findAircraftTypesByDevelopmentMilestones_LaunchDate_Year(int developmentMilestonesLaunchDateYear);

    AircraftType findAircraftTypeByIcaoCode(String icaoCode);

}
