package no.kvok.airlinemanagementsim.world.airport;

import no.kvok.airlinemanagementsim.world.airport.runways.RunwayDTO;
import no.kvok.airlinemanagementsim.world.airport.runways.Runway;
import no.kvok.airlinemanagementsim.world.weather.Weather;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Airport {

    @Id
    public String identification;
    public String type;
    public String name;
    public double elevation;
    public String continent;
    public String iso_country;
    public String iso_region;
    public String municipality;
    public String scheduledService;
    public String icaoCode;
    public String iataCode;
    public String homeLink;
    public String wikipediaLink;
    GeoJsonPoint location;
    private List<Runway> runways;
    private Map<Date,Weather> weatherInfo;


    /**
     *
     * @param dto
     */
    public Airport(AirportDTO dto){
        this.identification = dto.identification;
        this.type = dto.type;
        this.name = dto.name;
        this.elevation = dto.elevation;
        this.continent = dto.continent;
        this.iso_country = dto.iso_country;
        this.iso_region = dto.iso_region;
        this.municipality = dto.municipality;
        this.scheduledService = dto.scheduledService;
        this.icaoCode = dto.icaoCode;
        this.iataCode = dto.iataCode;
        this.homeLink = dto.homeLink;
        this.wikipediaLink = dto.wikipediaLink;
        this.location = new GeoJsonPoint(dto.longitude,dto.latitude);
        this.runways = new ArrayList<>(12);
    }

    /**
     *
     * @param runway
     */
    public void addRunway(Runway runway){
        runways.add(runway);
    }

}
