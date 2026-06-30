package no.kvok.airlinemanagementsim.world.airport;

import no.kvok.airlinemanagementsim.world.airport.runways.Runway;
import no.kvok.airlinemanagementsim.world.weather.Weather;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class Airport {

    @Id
    private String identification;
    private String type;
    private String name;
    private double elevation;
    private String continent;
    private String iso_country;
    private String iso_region;
    private String municipality;
    private String scheduledService;
    private String icaoCode;
    private String iataCode;
    private String homeLink;
    private String wikipediaLink;
    GeoJsonPoint location;
    private List<Runway> runways;
    private Map<LocalDateTime,Weather> weatherInfo;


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
        this.weatherInfo = new HashMap<>();
    }

    public Airport(){

    }

    public Airport(String identification, String type, String name, double elevation, String continent, String iso_country, String iso_region, String municipality, String scheduledService, String icaoCode, String iataCode, String homeLink, String wikipediaLink, GeoJsonPoint location, List<Runway> runways, Map<LocalDateTime, Weather> weatherInfo) {
        this.identification = identification;
        this.type = type;
        this.name = name;
        this.elevation = elevation;
        this.continent = continent;
        this.iso_country = iso_country;
        this.iso_region = iso_region;
        this.municipality = municipality;
        this.scheduledService = scheduledService;
        this.icaoCode = icaoCode;
        this.iataCode = iataCode;
        this.homeLink = homeLink;
        this.wikipediaLink = wikipediaLink;
        this.location = location;
        this.runways = runways;
        this.weatherInfo = weatherInfo;
    }

    public String getIdentification() {
        return identification;
    }

    public void setIdentification(String identification) {
        this.identification = identification;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getElevation() {
        return elevation;
    }

    public void setElevation(double elevation) {
        this.elevation = elevation;
    }

    public String getContinent() {
        return continent;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

    public String getIso_country() {
        return iso_country;
    }

    public void setIso_country(String iso_country) {
        this.iso_country = iso_country;
    }

    public String getIso_region() {
        return iso_region;
    }

    public void setIso_region(String iso_region) {
        this.iso_region = iso_region;
    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    public String getScheduledService() {
        return scheduledService;
    }

    public void setScheduledService(String scheduledService) {
        this.scheduledService = scheduledService;
    }

    public String getIcaoCode() {
        return icaoCode;
    }

    public void setIcaoCode(String icaoCode) {
        this.icaoCode = icaoCode;
    }

    public String getIataCode() {
        return iataCode;
    }

    public void setIataCode(String iataCode) {
        this.iataCode = iataCode;
    }

    public String getHomeLink() {
        return homeLink;
    }

    public void setHomeLink(String homeLink) {
        this.homeLink = homeLink;
    }

    public String getWikipediaLink() {
        return wikipediaLink;
    }

    public void setWikipediaLink(String wikipediaLink) {
        this.wikipediaLink = wikipediaLink;
    }

    public GeoJsonPoint getLocation() {
        return location;
    }

    public void setLocation(GeoJsonPoint location) {
        this.location = location;
    }

    public List<Runway> getRunways() {
        return runways;
    }

    public void addRunway(Runway runway){
        runways.add(runway);
    }

    public void setRunways(List<Runway> runways) {
        this.runways = runways;
    }

    public void addWeatherInfo(LocalDateTime date, Weather weather){
        this.weatherInfo.put(date,weather);
    }

    public Map<LocalDateTime, Weather> getWeatherInfo() {
        return weatherInfo;
    }

    public void setWeatherInfo(Map<LocalDateTime, Weather> weatherInfo) {
        this.weatherInfo = weatherInfo;
    }
}
