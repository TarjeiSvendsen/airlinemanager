package no.kvok.airlinemanagementsim.aircraft.type;

import no.kvok.airlinemanagementsim.aircraft.options.AircraftOption;
import org.springframework.data.annotation.Id;

import java.awt.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class AircraftType implements Serializable {

    @Id
    private String _id;
    private String icaoCode;
    private String iataCode;
    private String model;
    private String variant;
    private String family;
    private String manufacturer;
    private String wtc;
    private String wtg;
    private WeightInfo weight;
    private int standardFuelCapacity;
    private List<AircraftOption> options;
    private PriceInfo pricing;
    private CrewInfo crew;
    private int maxCertifiedPassengers;
    // TODO, Sub-variants

    private double length;
    private double height;
    private double wingspan;
    private int engineAmount;
    private List<EngineOption> engineOptions;
    private DevelopmentMilestones developmentMilestones;
    private ProductionStats productionStats;
    private LiveryInformation liveryInfo;


    public AircraftType(){

    }

    public AircraftType(AircraftTypeDTO dto){
        this.icaoCode = dto.getIcaoCode();
        this.iataCode = dto.getIataCode();
        this.model = dto.getModel();
        this.variant = dto.getVariant();
        this.family = dto.getFamily();
        this.manufacturer = dto.getManufacturer();
        this.wtc = dto.getWtc();
        this.wtg = dto.getWtg();
        this.weight = dto.getWeight();
        this.standardFuelCapacity = dto.getStandardFuelCapacity();
        this.options = dto.getOptions();
        this.pricing = dto.getPricing();
        this.crew = dto.getCrew();
        this.maxCertifiedPassengers = dto.getMaxCertifiedPassengers();
        this.length = dto.getLength();
        this.height = dto.getHeight();
        this.wingspan = dto.getWingspan();
        this.engineAmount = dto.getEngineAmount();
        this.engineOptions = dto.getEngineOptions();
        this.developmentMilestones = dto.getDevelopmentMilestones();
        this.productionStats = dto.getProductionStats();
        this.liveryInfo = dto.getLiveryInfo();
    }


    public AircraftType(String _id, String icaoCode, String iataCode, String model, String variant, String family, String manufacturer, String wtc, String wtg, WeightInfo weight, int standardFuelCapacity, List<AircraftOption> options, PriceInfo pricing, CrewInfo crew, int maxCertifiedPassengers, double length, double height, double wingspan, int engineAmount, List<EngineOption> engineOptions, DevelopmentMilestones developmentMilestones, ProductionStats productionStats, LiveryInformation liveryInfo) {
        this._id = _id;
        this.icaoCode = icaoCode;
        this.iataCode = iataCode;
        this.model = model;
        this.variant = variant;
        this.family = family;
        this.manufacturer = manufacturer;
        this.wtc = wtc;
        this.wtg = wtg;
        this.weight = weight;
        this.standardFuelCapacity = standardFuelCapacity;
        this.options = options;
        this.pricing = pricing;
        this.crew = crew;
        this.maxCertifiedPassengers = maxCertifiedPassengers;
        this.length = length;
        this.height = height;
        this.wingspan = wingspan;
        this.engineAmount = engineAmount;
        this.engineOptions = engineOptions;
        this.developmentMilestones = developmentMilestones;
        this.productionStats = productionStats;
        this.liveryInfo = liveryInfo;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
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

    public WeightInfo getWeight() {
        return weight;
    }

    public void setWeight(WeightInfo weight) {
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

    public PriceInfo getPricing() {
        return pricing;
    }

    public void setPricing(PriceInfo pricing) {
        this.pricing = pricing;
    }

    public CrewInfo getCrew() {
        return crew;
    }

    public void setCrew(CrewInfo crew) {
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

    public List<EngineOption> getEngineOptions() {
        return engineOptions;
    }

    public void setEngineOptions(List<EngineOption> engineOptions) {
        this.engineOptions = engineOptions;
    }

    public DevelopmentMilestones getDevelopmentMilestones() {
        return developmentMilestones;
    }

    public void setDevelopmentMilestones(DevelopmentMilestones developmentMilestones) {
        this.developmentMilestones = developmentMilestones;
    }

    public ProductionStats getProductionStats() {
        return productionStats;
    }

    public void setProductionStats(ProductionStats productionStats) {
        this.productionStats = productionStats;
    }

    public LiveryInformation getLiveryInfo() {
        return liveryInfo;
    }

    public void setLiveryInfo(LiveryInformation liveryInfo) {
        this.liveryInfo = liveryInfo;
    }

    public record CrewInfo(int pilots, int cabin) implements Serializable{};
    public record PriceInfo(int newPricing,int usedBasePrice,int usedYearOffset) implements Serializable {}
    public record WeightInfo(int mtow,int empty,int maxFuelWeight,int maxPayload) implements Serializable{};
    public record EngineOption(String manufacturer,String name,double fuelPerKm,double thrust,double range,int landingDistance,int takeOffDistance, int priceIncrease) implements Serializable{}
    public record DevelopmentMilestones(LocalDate launchDate, LocalDate firstFlight, LocalDate certificationDate, LocalDate enteredService) implements Serializable{}
    public record ProductionStats(int productionNumber,int backlog,int ordersTotal) implements Serializable {}
    public record LiveryInformation(Map<String,String> engineTypes, String urlPrefix, Point flagPlacement, Point flagSize, Point tailNumberPlacement, int fontSize) implements Serializable{}
}
