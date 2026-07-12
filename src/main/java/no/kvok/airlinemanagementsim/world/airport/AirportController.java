package no.kvok.airlinemanagementsim.world.airport;


import com.mongodb.lang.NonNull;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

@RestController
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService){

        this.airportService = airportService;
    }

    @GetMapping("/api/v1/airport/{code}")
    public ResponseEntity<Airport> getAirportByIataCode(@PathVariable String code,@RequestParam @NonNull String idType){
        Airport airport;
        if (idType.equals("iata")){
             airport = airportService.findAirportByIataCode(code);
        }else {
            airport = airportService.findAirportByIcaoCode(code);
        };
        return new ResponseEntity<>(airport, HttpStatusCode.valueOf(200));
    }

    @GetMapping("/api/v1/continent/airports/{continentCode}")
    public ResponseEntity<List<Airport>> getAirportsByContinent(@PathVariable String continentCode){
        List<Airport> airports = airportService.findAirportsByContinentCode(continentCode).toList();
        return new ResponseEntity<>(airports,HttpStatusCode.valueOf(200));
    }

    @GetMapping("/api/v1/country/airports/{alpha2}")
    public ResponseEntity<List<Airport>> getAirportsByRunwayLengthAndCountry(@PathVariable String alpha2,@RequestParam Map<String,String> requestParameters){
        List<Airport> airports;
        if (!requestParameters.containsKey("runwayLength")){
            airports = airportService.findAirportsByAlpha2CountryCode(alpha2).toList();
        }
        else{
            airports = airportService.findAirportsByRunwayLength(Double.parseDouble(requestParameters.get("runwayLength"))).filter((airport) -> Objects.equals(airport.getIsoCountry(), alpha2)).toList();
        }
        return new ResponseEntity<>(airports,HttpStatusCode.valueOf(200));
    }

}
