package no.kvok.airlinemanagementsim.world.airport;

import java.util.Arrays;
import java.util.List;

// "id",
// "ident",
// "type",
// "name",
// "latitude_deg",
// "longitude_deg",
// "elevation_ft",
// "continent",
// "iso_country",
// "iso_region",
// "municipality",
// "scheduled_service",
// "icao_code",
// "iata_code",
// "gps_code",
// "local_code",
// "home_link",
// "wikipedia_link",
// "keywords"
public class AirportDTO {

    public String identification;
    public String type;
    public String name;
    public double latitude;
    public double longitude;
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


    public AirportDTO(List<String> lines){
        this.identification = lines.get(1);
        this.type = lines.get(2);
        this.name = lines.get(3);

        this.latitude = Double.parseDouble(lines.get(4));
        this.longitude = Double.parseDouble(lines.get(5));

        if (lines.get(6).isEmpty()) this.elevation = 0;
        else this.elevation = Double.parseDouble(lines.get(6));

        this.continent = lines.get(7);
        this.iso_country = lines.get(8);
        this.iso_region = lines.get(9);
        this.municipality = lines.get(10);
        this.scheduledService = lines.get(11);
        this.icaoCode = lines.get(12);
        this.iataCode = lines.get(13);
        this.homeLink = lines.get(16);
        this.wikipediaLink = lines.get(17);
    }
}
