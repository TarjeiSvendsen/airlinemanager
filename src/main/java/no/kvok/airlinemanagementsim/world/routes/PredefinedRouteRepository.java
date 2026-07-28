package no.kvok.airlinemanagementsim.world.routes;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.stream.Stream;


/**
 *
 */
@Repository
public interface PredefinedRouteRepository extends MongoRepository<PredefinedRoute,String> {

    Stream<PredefinedRoute> findPredefinedRoutesByDestinationAirport(String destinationAirport);

    Stream<PredefinedRoute> findPredefinedRoutesByOriginAirport(String originAirport);
}
