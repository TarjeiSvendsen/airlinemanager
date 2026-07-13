package no.kvok.airlinemanagementsim.world.airport;


import org.springframework.data.geo.Shape;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.stream.Stream;

public interface AirportRepository extends MongoRepository<Airport, String> {

    Airport findAirportByIataCode(String iataCode);

    Airport findAirportByIcaoCode(String iataCode);

    Stream<Airport> findAirportsByIsoCountry(String isoCountry);

    Stream<Airport> findAirportsByContinent(String continent);

    Stream<Airport> findAllByType(String type);

    Stream<Airport> findAllByLocationWithin(Shape location);

    Stream<Airport> findAirportsByRunways_LengthGreaterThan(double runways_length);
}
