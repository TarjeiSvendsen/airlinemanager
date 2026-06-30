package no.kvok.airlinemanagementsim.world.country;

import java.util.List;

public class CountryDTO {

    public String name;
    public String alpha2;
    public String alpha3;
    public int countryCode;
    public String region;
    public String subRegion;
    public int regionCode;
    public int subRegionCode;



    /**
     * Constructor to streamline the initial population of the db, using the iso_countries.csv file acquired from <a href="https://github.com/lukes/ISO-3166-Countries-with-Regional-Codes/blob/master/all/all.csv">here</a>.
     * With these as the parameters;
     * name,
     * alpha-2,
     * alpha-3,
     * country-code,
     * iso_3166-2,
     * region,
     * sub-region,
     * intermediate-region,
     * region-code,
     * sub-region-code,
     * intermediate-region-code
     * @param lines the list of lines provided by {@link no.kvok.airlinemanagementsim.utils.CSVUtils#parseLine(String)}
     */
    public CountryDTO(List<String> lines) {
        this.name = lines.getFirst();
        this.alpha2 = lines.get(1);
        this.alpha3 = lines.get(2);
        this.countryCode = Integer.parseInt(lines.get(3));
        this.region = lines.get(5);
        this.subRegion = lines.get(6);
        if (lines.get(8).isEmpty()) this.regionCode = 0;
        else this.regionCode = Integer.parseInt(lines.get(8));
        if (lines.get(9).isEmpty()) this.subRegionCode = 0;
        else this.subRegionCode = Integer.parseInt(lines.get(9));
    }

}
