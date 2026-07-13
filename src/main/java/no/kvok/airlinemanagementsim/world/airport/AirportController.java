package no.kvok.airlinemanagementsim.world.airport;


import org.springframework.data.geo.Box;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@RestController
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService){

        this.airportService = airportService;
    }

    @GetMapping("/api/v1/airport/icao/{icaoCode}")
    public ResponseEntity<Airport> getAirportByIcaoCode(@PathVariable String icaoCode){
        return new ResponseEntity<>(airportService.findAirportByIcaoCode(icaoCode), HttpStatusCode.valueOf(200));
    }

    @GetMapping("/api/v1/airport/iata/{iataCode}")
    public ResponseEntity<Airport> getAirportByIataCode(@PathVariable String iataCode){
        return new ResponseEntity<>(airportService.findAirportByIataCode(iataCode), HttpStatusCode.valueOf(200));
    }

    @PostMapping("/api/v1/airports")
    public ResponseEntity<List<MinimalAirportDTO>> getAllAirportsWithinBoundary(@RequestBody List<Point> points,@RequestParam Map<String,String> requestParameters){

        Box boundingBox = new Box(points.getFirst(),points.getLast());

        List<MinimalAirportDTO> airports = airportService.findAllMinimalWithinArea(boundingBox,requestParameters);

        return new ResponseEntity<>(airports,HttpStatusCode.valueOf(200));
    }


    @GetMapping("/api/v1/airports/continent/{continentCode}")
    public ResponseEntity<List<Airport>> getAirportsByContinent(@PathVariable String continentCode,@RequestParam Map<String,String> requestParameters){
        List<Airport> airports = airportService.findAirportsByContinentCode(continentCode,requestParameters);
        return new ResponseEntity<>(airports,HttpStatusCode.valueOf(200));
    }

    @GetMapping("/api/v1/airports/country/{alpha2}")
    public ResponseEntity<List<Airport>> getAirportsByCountry(@PathVariable String alpha2,@RequestParam Map<String,String> requestParameters){
        List<Airport> airports = airportService.findAirportsByAlpha2CountryCode(alpha2,requestParameters);
        return new ResponseEntity<>(airports,HttpStatusCode.valueOf(200));
    }


    public record MinimalAirportDTO (String icaoCode, GeoJsonPoint location) implements Serializable{}

}
