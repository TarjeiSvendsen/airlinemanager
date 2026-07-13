package no.kvok.airlinemanagementsim.aircraft.type;

import java.util.List;
import java.util.Map;

public class AircraftTypeDTO {
    private String icaoCode;
    private String iataCode;
    private String manufacturer;
    private String bodyType;
    private String wtc;
    private double length;
    private double wingspan;
    private String model;
    private String variant;
    private String family;


    public AircraftTypeDTO(Map<String,Integer> headers,List<String> lines){
        this.icaoCode = lines.get(headers.get("aircraft_icao"));
        this.iataCode = lines.get(headers.get("aircraft_iata"));
        this.manufacturer = lines.get(headers.get("aircraft_manufacturer"));
        this.bodyType = lines.get(headers.get("aircraft_body_type"));
        this.wtc = lines.get(headers.get("aircraft_wtc"));
        this.length = Double.parseDouble(lines.get(headers.get("aircraft_length_m")));
        this.wingspan = Double.parseDouble(lines.get(headers.get("aircraft_wingspan_m")));
        this.model = lines.get(headers.get("aircraft_model"));
        this.variant = lines.get(headers.get("aircraft_variant"));
        this.family = lines.get(headers.get("aircraft_family"));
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

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getBodyType() {
        return bodyType;
    }

    public void setBodyType(String bodyType) {
        this.bodyType = bodyType;
    }

    public String getWtc() {
        return wtc;
    }

    public void setWtc(String wtc) {
        this.wtc = wtc;
    }


    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWingspan() {
        return wingspan;
    }

    public void setWingspan(double wingspan) {
        this.wingspan = wingspan;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVariant() {
        return variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }
}
