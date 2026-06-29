package no.kvok.airlinemanagementsim.world.weather;

import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

import java.util.Date;

public class Weather {

    private double temperature;
    private int  windSpeed;
    private int windDirection;
    private Date timestamp;
}
