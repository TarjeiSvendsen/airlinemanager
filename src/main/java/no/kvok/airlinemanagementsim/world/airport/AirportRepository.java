package no.kvok.airlinemanagementsim.world.airport;


import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.stream.Stream;

public interface AirportRepository extends MongoRepository<Airport, String> {

    Airport findAirportByIataCode(String iataCode);

    Airport findAirportByIcaoCode(String iataCode);
}
