package no.kvok.airlinemanagementsim.aircraft.options;

import java.time.LocalDate;

public class ExtraFuelTankOption implements AircraftOption{

    private String description;
    private double fuelCapacityIncreaseL;
    private double weightIncreaseKg;
    private LocalDate availableFrom;
    private double installCost;

    @Override
    public boolean isAvailable(LocalDate date) {
        return false;
    }
}
