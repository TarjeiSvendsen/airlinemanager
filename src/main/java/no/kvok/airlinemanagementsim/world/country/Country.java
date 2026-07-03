package no.kvok.airlinemanagementsim.world.country;

import org.springframework.data.annotation.Id;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Country {

    private String name;
    @Id
    private String alpha2;
    private String alpha3;
    private int countryCode;
    private String region;
    private String subRegion;
    private int regionCode;
    private int subRegionCode;
    private TravelRisk travelRisk;
    private Map<Integer,Double> travelStats = new HashMap<>();

    public Country(){}

    public Country(String name, String alpha2, String alpha3, int countryCode, String region, String subRegion, int regionCode, int subRegionCode, Map<Integer, Double> travelStats) {
        this.name = name;
        this.alpha2 = alpha2;
        this.alpha3 = alpha3;
        this.countryCode = countryCode;
        this.region = region;
        this.subRegion = subRegion;
        this.regionCode = regionCode;
        this.subRegionCode = subRegionCode;
        this.travelStats = travelStats;
    }


    public Country(CountryDTO dto) {
        this.name = dto.name;
        this.alpha2 = dto.alpha2;
        this.alpha3 = dto.alpha3;
        this.countryCode = dto.countryCode;
        this.region = dto.region;
        this.subRegion = dto.subRegion;
        this.regionCode = dto.regionCode;
        this.subRegionCode = dto.subRegionCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAlpha2() {
        return alpha2;
    }

    public void setAlpha2(String alpha2) {
        this.alpha2 = alpha2;
    }

    public String getAlpha3() {
        return alpha3;
    }

    public void setAlpha3(String alpha3) {
        this.alpha3 = alpha3;
    }

    public int getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(int countryCode) {
        this.countryCode = countryCode;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getSubRegion() {
        return subRegion;
    }

    public void setSubRegion(String subRegion) {
        this.subRegion = subRegion;
    }

    public int getRegionCode() {
        return regionCode;
    }

    public void setRegionCode(int regionCode) {
        this.regionCode = regionCode;
    }

    public int getSubRegionCode() {
        return subRegionCode;
    }

    public void setSubRegionCode(int subRegionCode) {
        this.subRegionCode = subRegionCode;
    }


    public Map<Integer, Double> getTravelStats() {
        return travelStats;
    }

    public void addTravelStat(int year,double travelStat){
        this.travelStats.put(year,travelStat);
    }

    public void setTravelStats(Map<Integer, Double> travelStats) {
        this.travelStats = travelStats;
    }

    public TravelRisk getTravelRisk() {
        return travelRisk;
    }

    public void setTravelRisk(TravelRisk travelRisk) {
        this.travelRisk = travelRisk;
    }

    public record TravelRisk(int riskScore,String riskTier){}
    public record TravelRisk(int riskScore, String riskTier){
    }
}
