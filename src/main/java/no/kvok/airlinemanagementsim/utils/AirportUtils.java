package no.kvok.airlinemanagementsim.utils;

import no.kvok.airlinemanagementsim.world.airport.Airport;

import java.util.Map;
import java.util.stream.Stream;

public class AirportUtils {

    static final String[] availableFilters = {"includeInactive","filterBySize"};

    public static Stream<Airport> filterStreamBasedOnRequestParams(Stream<Airport> stream, Map<String,String> params){

        for (String key: availableFilters){
            switch (key){
                case "includeInactive":
                    if (params.getOrDefault(key,"none").equals("false"))
                        stream = stream.filter((airport) -> airport.getScheduledService().equals("true"));
                case "filterBySize":
                    if (params.getOrDefault(key,"none").equals("large")){
                        stream = stream.filter(airport -> airport.getType().equals("large_airport"));
                    }
                case null, default:
            }

        }
        return stream;
    }
}
