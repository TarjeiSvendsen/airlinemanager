package no.kvok.airlinemanagementsim.aircraft.type;

import no.kvok.airlinemanagementsim.aircraft.options.AircraftOption;
import no.kvok.airlinemanagementsim.utils.AircraftUtils;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;

public class AircraftTypeDTO {
    private String icaoCode;
    private String iataCode;
    private String model;
    private String variant;
    private String family;
    private String manufacturer;
    private String wtc;
    private String wtg;
    private AircraftType.WeightInfo weight;
    private int standardFuelCapacity;
    private List<AircraftOption> options;
    private AircraftType.PriceInfo pricing;
    private AircraftType.CrewInfo crew;
    private int maxCertifiedPassengers;
    // TODO, Sub-variants

    private double length;
    private double height;
    private double wingspan;
    private int engineAmount;
    private List<AircraftType.EngineOption> engineOptions;
    private AircraftType.DevelopmentMilestones developmentMilestones;
    private AircraftType.ProductionStats productionStats;
    private AircraftType.LiveryInformation liveryInfo;


    public AircraftTypeDTO(JsonNode node){
        this.icaoCode = node.get("icaoCode").asString();
        this.iataCode = node.get("iataCode").asString();
        this.model = node.get("model").asString();
        this.variant = node.get("variant").asString();
        this.family = node.get("family").asString();
        this.manufacturer = node.get("manufacturer").asString();
        this.wtc = node.get("wtc").asString();
        this.wtg = node.get("wtg").asString();
        this.weight = AircraftUtils.parseWeightInfo(node.get("weight"));
        this.standardFuelCapacity = node.get("fuel").get("standardCapacityL").asInt();

        this.options = new ArrayList<>();
        for (JsonNode optionNode: node.get("options")){
            this.options.add(AircraftUtils.determineAndConstructOption(optionNode));
        }

        this.pricing = AircraftUtils.parsePriceInfo(node.get("pricing"));

        this.crew = new AircraftType.CrewInfo(node.get("crew").get("pilots").asInt(),node.get("crew").get("cabin").asInt());

        this.maxCertifiedPassengers = node.get("passengers").get("maxCertified").asInt();

        this.length = node.get("dimensions").get("length").asDouble();
        this.height = node.get("dimensions").get("height").asDouble();
        this.wingspan = node.get("wingspan").asDouble();
        this.engineAmount = node.get("engineAmount").asInt();

        this.engineOptions = new ArrayList<>();
        for (JsonNode engineNode: node.get("engineOptions")){
            this.engineOptions.add(AircraftUtils.parseEngineOption(engineNode));
        }
        this.developmentMilestones = AircraftUtils.parseDevelopmentMilestones(node.get("developmentMilestones"));

        this.productionStats = null; // TODO, implement and collect data later.

        this.liveryInfo = AircraftUtils.parseLiveryInfo(node.get("liveryInfo"));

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

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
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

    public AircraftType.WeightInfo getWeight() {
        return weight;
    }

    public void setWeight(AircraftType.WeightInfo weight) {
        this.weight = weight;
    }

    public int getStandardFuelCapacity() {
        return standardFuelCapacity;
    }

    public void setStandardFuelCapacity(int standardFuelCapacity) {
        this.standardFuelCapacity = standardFuelCapacity;
    }

    public List<AircraftOption> getOptions() {
        return options;
    }

    public void setOptions(List<AircraftOption> options) {
        this.options = options;
    }

    public AircraftType.PriceInfo getPricing() {
        return pricing;
    }

    public void setPricing(AircraftType.PriceInfo pricing) {
        this.pricing = pricing;
    }

    public AircraftType.CrewInfo getCrew() {
        return crew;
    }

    public void setCrew(AircraftType.CrewInfo crew) {
        this.crew = crew;
    }

    public int getMaxCertifiedPassengers() {
        return maxCertifiedPassengers;
    }

    public void setMaxCertifiedPassengers(int maxCertifiedPassengers) {
        this.maxCertifiedPassengers = maxCertifiedPassengers;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWingspan() {
        return wingspan;
    }

    public void setWingspan(double wingspan) {
        this.wingspan = wingspan;
    }

    public int getEngineAmount() {
        return engineAmount;
    }

    public void setEngineAmount(int engineAmount) {
        this.engineAmount = engineAmount;
    }

    public List<AircraftType.EngineOption> getEngineOptions() {
        return engineOptions;
    }

    public void setEngineOptions(List<AircraftType.EngineOption> engineOptions) {
        this.engineOptions = engineOptions;
    }

    public AircraftType.DevelopmentMilestones getDevelopmentMilestones() {
        return developmentMilestones;
    }

    public void setDevelopmentMilestones(AircraftType.DevelopmentMilestones developmentMilestones) {
        this.developmentMilestones = developmentMilestones;
    }

    public AircraftType.ProductionStats getProductionStats() {
        return productionStats;
    }

    public void setProductionStats(AircraftType.ProductionStats productionStats) {
        this.productionStats = productionStats;
    }

    public AircraftType.LiveryInformation getLiveryInfo() {
        return liveryInfo;
    }

    public void setLiveryInfo(AircraftType.LiveryInformation liveryInfo) {
        this.liveryInfo = liveryInfo;
    }
}
