package no.kvok.airlinemanagementsim.world.routes;


import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;


import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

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

    @Async
    @Bean
    CompletableFuture<String> routePopulator(PredefinedRouteRepository repository) {
            if (repository.existsById("OSL:JFK")) {
                logger.info("Skipping ingestion of predefined routes");
                return CompletableFuture.completedFuture("Skipping ingestion of predefined routes");
            }
            else {
                File travelData = new File("src/main/resources/external/stats/airport_flows.csv");
                List<PredefinedRoute> routes = new ArrayList<>(36000);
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
                logger.info("Finished ingestion {} routes",routes.size());
                repository.saveAll(routes);
                return CompletableFuture.completedFuture("Finished ingesting predefined routes");
            }
    }
}
