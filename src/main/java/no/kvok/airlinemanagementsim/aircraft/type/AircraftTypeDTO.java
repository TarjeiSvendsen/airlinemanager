package no.kvok.airlinemanagementsim.aircraft.type;

import tools.jackson.databind.JsonNode;

public class AircraftTypeDTO {
    private String icaoCode;
    private String manufacturer;
    private int engineCount;
    private String engineType;
    private String wtc;
    private String wtg;
    private String model;


    public AircraftTypeDTO(JsonNode node){
        this.icaoCode = node.get("Designator").asString();
        this.manufacturer = node.get("ManufacturerCode").asString();
        this.engineCount = node.get("EngineCount").asInt();
        this.engineType = node.get("EngineType").asString();
        this.wtc = node.get("WTC").asString();
        this.wtg = node.get("WTG").asString();
        this.model = node.get("ModelFullName").asString();
    }


    public String getIcaoCode() {
        return icaoCode;
    }

    public void setIcaoCode(String icaoCode) {
        this.icaoCode = icaoCode;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getEngineCount() {
        return engineCount;
    }

    public void setEngineCount(int engineCount) {
        this.engineCount = engineCount;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public String getWtc() {
        return wtc;
    }

    public void setWtc(String wtc) {
        this.wtc = wtc;
    }

    public String getWtg() {
        return wtg;
    }

    public void setWtg(String wtg) {
        this.wtg = wtg;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
