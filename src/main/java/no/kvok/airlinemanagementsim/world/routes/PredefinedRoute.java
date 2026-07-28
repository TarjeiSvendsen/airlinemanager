package no.kvok.airlinemanagementsim.world.routes;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;

import java.io.Serializable;

/**
 * @param id the id constructed from the origin + the destination airport
 * @param originAirport the origin airport iata code
 * @param destinationAirport the destination airport iata code
 * @param totalSeats the total amount of seats transported through the year.
 */
public record PredefinedRoute(@Id @JsonIgnore String id, String originAirport, String destinationAirport, Double totalSeats) implements Serializable {}
