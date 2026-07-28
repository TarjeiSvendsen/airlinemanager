package no.kvok.airlinemanagementsim.world.routes;


import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;


import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class RouteService {

    private final Logger logger = LoggerFactory.getLogger(RouteService.class);
    private final PredefinedRouteRepository predefinedRouteRepository;
    private final RouteRepository routeRepository;

    public RouteService(PredefinedRouteRepository predefinedRouteRepository, RouteRepository routeRepository) {
        this.predefinedRouteRepository = predefinedRouteRepository;
        this.routeRepository = routeRepository;
    }

    @Cacheable(cacheNames = {"origin"})
    public List<PredefinedRoute> findPredefinedRoutesByOriginAirport(String origin){
        return predefinedRouteRepository.findPredefinedRoutesByOriginAirport(origin).toList();
    }


    @Cacheable(cacheNames = {"destination"})
    public List<PredefinedRoute> findPredefinedRoutesByDestinationAirport(String destination){
        return predefinedRouteRepository.findPredefinedRoutesByDestinationAirport(destination).toList();
    }

    @Bean
    ApplicationRunner routePopulator(PredefinedRouteRepository repository) {
        return _ -> {

            File travelData = new File("src/main/resources/external/stats/airport_flows.csv");

            if (repository.existsById("OSL:JFK")) {
                logger.info("Skipping population of predefined routes");
            }
            List<PredefinedRoute> routes = new ArrayList<>(15000);

            Map<String,Integer> headers  = CSVUtils.getColumnIndexes(travelData);
            CSVUtils.performAction(travelData, line -> {
                List<String> stats = CSVUtils.parseLine(line);
                String routeId = stats.get(headers.get("ORIG")) + ":" + stats.get(headers.get("DEST"));
                PredefinedRoute route = new PredefinedRoute(routeId,
                        stats.get(headers.get("ORIG")),
                        stats.get(headers.get("DEST")),
                        Double.parseDouble(stats.get(headers.get("TOTALSEATS"))));

                routes.add(route);
            });


            logger.info("Finished populating {} routes",routes.size());
            repository.saveAll(routes);
        };
    }
}
