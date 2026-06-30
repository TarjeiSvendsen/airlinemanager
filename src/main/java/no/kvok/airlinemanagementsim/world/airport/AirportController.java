package no.kvok.airlinemanagementsim.world.airport;


import com.mongodb.lang.NonNull;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService){

        this.airportService = airportService;
    }

    @GetMapping("/api/v1/airports/{code}")
    public ResponseEntity<Airport> getAirportByIataCode(@PathVariable String code,@RequestParam @NonNull String idType){
        System.out.println(idType);
        Airport airport;
        if (idType.equals("iata")){
             airport = airportService.findAirportByIataCode(code);
        }else {
            airport = airportService.findAirportByIcaoCode(code);
        };
        return new ResponseEntity<>(airport, HttpStatusCode.valueOf(200));
    }

    @GetMapping("/api/v1/airports/weather/update/{code}")
    public ResponseEntity<Airport> updateWeatherInfoForAirport(@PathVariable String code){
        Airport airport = airportService.updateWeatherforAirport(code);
        return new ResponseEntity<>(airport, HttpStatusCode.valueOf(200));

    }
}
