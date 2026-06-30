package no.kvok.airlinemanagementsim.world.airport.runways;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

// "id",
// "airport_ref",
// "airport_ident",
// "length_ft",
// "width_ft",
// "surface",
// "lighted",
// "closed",
// "le_ident",
// "le_latitude_deg",
// "le_longitude_deg",
// "le_elevation_ft",
// "le_heading_degT",
// "le_displaced_threshold_ft",
// "he_ident",
// "he_latitude_deg",
// "he_longitude_deg",
// "he_elevation_ft",
// "he_heading_degT",
// "he_displaced_threshold_ft"

/**
 * DTO used to convert from the csv file, attributes marked in feet are converted to meters.
 */
public class RunwayDTO {

    public String airport;
    public double length;
    public double width;
    public String surface;
    public boolean lighted;
    public boolean closed;

    public String leIdent;
    public double leLatitude;
    public double leLongitude;
    public double leElevation;
    public double leHeading;

    public String heIdent;
    public double heLatitude;
    public double heLongitude;
    public double heElevation;
    public double heHeading;


    public RunwayDTO(List<String> lines){
        this.airport = lines.get(2);
        if (lines.get(3).isEmpty()) this.length = 0;
        else this.length =  Math.round(Double.parseDouble(lines.get(3)) / 3.281);
        if (lines.get(4).isEmpty()) this.width = 0;
        else this.width = Math.round(Double.parseDouble(lines.get(4)) / 3.281);
        this.surface = lines.get(5);
        if (lines.get(6).isEmpty()) this.lighted = false;
        else this.lighted = Integer.parseInt(lines.get(6)) != 0;
        if (lines.get(7).isEmpty()) this.closed = true; // Under the assumption that an airport with no info on this is probably closed.
        else this.closed = Integer.parseInt(lines.get(7)) != 0;
        this.leIdent = lines.get(8);
        if (lines.get(9).isEmpty()) this.leLatitude = 0;
        else this.leLatitude = Double.parseDouble(lines.get(9));
        if (lines.get(10).isEmpty()) this.leLongitude = 0;
        else this.leLongitude = Double.parseDouble(lines.get(10));
        if (lines.get(11).isEmpty()) this.leElevation = 0;
        else this.leElevation = Math.round(Double.parseDouble(lines.get(11)) / 3.281);
        if (lines.get(12).isEmpty()) this.leHeading = 0;
        else this.leHeading = Double.parseDouble(lines.get(12));
        this.heIdent = lines.get(14);
        if (lines.get(15).isEmpty()) this.heLatitude = 0;
        else this.heLatitude = Double.parseDouble(lines.get(15));
        if (lines.get(16).isEmpty()) this.heLongitude = 0;
        else this.heLongitude = Double.parseDouble(lines.get(16));
        if (lines.get(17).isEmpty()) this.heElevation = 0;
        else this.heElevation = Math.round(Double.parseDouble(lines.get(17)) / 3.281);
        if (lines.get(18).isEmpty()) this.heHeading = 0;
        else this.heHeading = Double.parseDouble(lines.get(18));
    }

}
