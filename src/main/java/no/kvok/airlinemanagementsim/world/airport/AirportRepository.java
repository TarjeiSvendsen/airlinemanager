package no.kvok.airlinemanagementsim.world.airport;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.stream.Stream;

public interface AirportRepository extends MongoRepository<Airport, String> {

    @Cacheable(cacheNames = "airportIataCodes")
    Stream<Airport> findAirportByIataCode(String iataCode);

    @Cacheable(cacheNames = "airportIcaoCodes")
    Stream<Airport> findAirportByIcaoCode(String iataCode);
}
