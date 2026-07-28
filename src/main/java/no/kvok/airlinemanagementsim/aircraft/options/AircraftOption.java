package no.kvok.airlinemanagementsim.aircraft.options;

import java.io.Serializable;
import java.time.LocalDate;

public interface AircraftOption extends Serializable {

    boolean isAvailable(LocalDate date);
}
