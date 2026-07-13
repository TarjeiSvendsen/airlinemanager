package no.kvok.airlinemanagementsim.aircraft.type;

import org.springframework.data.annotation.Id;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class AircraftType implements Serializable {

    @Id
    private String icaoCode;
    private String iataCode;
    private String manufacturer;
    private double length;
    private double wingspan;
    private String model;
    private String variant;
    private String family;
    private List<EngineType> possibleEngineConfigurations;
    private DevelopmentMilestones developmentMilestones;
    private ProductionStats productionStats;
    private List<LiveryInformation> liveryInformation;

    public AircraftType() {}

    public AircraftType(String icaoCode, String iataCode, String manufacturer, double length, double wingspan, String model, String variant, String family, List<EngineType> possibleEngineConfigurations, DevelopmentMilestones developmentMilestones, ProductionStats productionStats, List<LiveryInformation> liveryInformation) {
        this.icaoCode = icaoCode;
        this.iataCode = iataCode;
        this.manufacturer = manufacturer;
        this.length = length;
        this.wingspan = wingspan;
        this.model = model;
        this.variant = variant;
        this.family = family;
        this.possibleEngineConfigurations = possibleEngineConfigurations;
        this.developmentMilestones = developmentMilestones;
        this.productionStats = productionStats;
        this.liveryInformation = liveryInformation;
    }
    public AircraftType(AircraftTypeDTO dto) {
        this.icaoCode = dto.getIcaoCode();
        this.iataCode = dto.getIataCode();
        this.manufacturer = dto.getManufacturer();
        this.length = dto.getLength();
        this.wingspan = dto.getWingspan();
        this.model = dto.getModel();
        this.variant = dto.getVariant();
        this.family = dto.getFamily();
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

    public List<EngineType> getPossibleEngineConfigurations() {
        return possibleEngineConfigurations;
    }

    public void setPossibleEngineConfigurations(List<EngineType> possibleEngineConfigurations) {
        this.possibleEngineConfigurations = possibleEngineConfigurations;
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

    public List<LiveryInformation> getLiveryInformation() {
        return liveryInformation;
    }

    public void setLiveryInformation(List<LiveryInformation> liveryInformation) {
        this.liveryInformation = liveryInformation;
    }

    public record DevelopmentMilestones(LocalDate launchDate, LocalDate firstFlight, LocalDate certificationDate, LocalDate enteredService) implements Serializable{}
    public record ProductionStats(int productionNumber,int backlog,int ordersTotal) implements Serializable {}
    public record LiveryInformation(String engineType,String wingType,String liveryName,String liveryLandedUrl,String liveryFlightUrl) implements Serializable{}
}
