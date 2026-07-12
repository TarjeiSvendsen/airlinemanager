package no.kvok.airlinemanagementsim.world.airport;


import org.springframework.data.domain.Limit;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.stream.Stream;

public interface AirportRepository extends MongoRepository<Airport, String> {

    Airport findAirportByIataCode(String iataCode);

    Airport findAirportByIcaoCode(String iataCode);

    Stream<Airport> findAirportsByIsoCountry(String isoCountry);

    Stream<Airport> findAirportsByContinent(String continent);

    Stream<Airport> findAirportsByRunways_LengthGreaterThan(double runways_length);
}
