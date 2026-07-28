package no.kvok.airlinemanagementsim.world.routes;


import com.mapbox.geojson.LineString;
import org.springframework.data.annotation.Id;

public class Route {
    @Id
    private String routeNumber;
    private String originAirport;
    private String destinationAirport;
    private LineString routeLine;



    public Route(RouteDTO dto){
        this.originAirport = dto.origin();
        this.destinationAirport = dto.destination();
    }

    public record RouteDTO(String origin,String destination){}

}
