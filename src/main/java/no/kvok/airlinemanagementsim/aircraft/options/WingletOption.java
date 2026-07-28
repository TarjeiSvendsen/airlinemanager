package no.kvok.airlinemanagementsim.aircraft.options;

import java.time.LocalDate;

public class WingletOption implements AircraftOption{

    @Override
    public boolean isAvailable(LocalDate date) {
        return false;
    }
}
