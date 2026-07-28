package no.kvok.airlinemanagementsim.world.routes;


import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import no.kvok.airlinemanagementsim.world.airport.Airport;
import no.kvok.airlinemanagementsim.world.airport.AirportService;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RouteController {

    private final AirportService airportService;
    private final RouteService routeService;

    RouteController(AirportService airportService, RouteService routeService){
        this.airportService = airportService;
        this.routeService = routeService;
    }


    @GetMapping("/api/v1/airport/iata/{iata}/routes/destination")
    ResponseEntity<List<PredefinedRoute>> getAirportDestinationRoutes(@PathVariable String iata){
        return new ResponseEntity<>(routeService.findPredefinedRoutesByDestinationAirport(iata),HttpStatusCode.valueOf(200));
    }

    @GetMapping("/api/v1/airport/iata/{iata}/routes/origin")
    ResponseEntity<List<PredefinedRoute>> getAirportOriginRoutes(@PathVariable String iata){
        return new ResponseEntity<>(routeService.findPredefinedRoutesByOriginAirport(iata),HttpStatusCode.valueOf(200));
    }


    @PostMapping("/api/v1/route/new")
    ResponseEntity<Route> createNewRoute(@RequestBody Route.RouteDTO route){
        Airport originAirport = airportService.findAirportByIataCode(route.origin());
        Airport destinationAirport = airportService.findAirportByIataCode(route.destination());
        Point originPoint = Point.fromLngLat(originAirport.getLocation().getX(),originAirport.getLocation().getY());
        Point destPoint = Point.fromLngLat(destinationAirport.getLocation().getX(),destinationAirport.getLocation().getY());
        LineString lineString = LineString.fromLngLats(List.of(originPoint,destPoint));
        TurfMeasurement.along(lineString,1500, TurfConstants.UNIT_KILOMETRES);
        return new ResponseEntity<>(new Route(route), HttpStatusCode.valueOf(200));
    }
}
