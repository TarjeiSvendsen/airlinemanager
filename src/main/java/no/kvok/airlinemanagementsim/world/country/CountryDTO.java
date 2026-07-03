package no.kvok.airlinemanagementsim.world.country;

import java.util.List;
import java.util.Map;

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
    public CountryDTO(Map<String,Integer> headers, List<String> lines) {
        this.name = lines.get(headers.get("name"));
        this.alpha2 = lines.get(headers.get("alpha-2"));
        this.alpha3 = lines.get(headers.get("alpha-3"));
        this.countryCode = Integer.parseInt(lines.get(headers.get("country-code")));
        this.region = lines.get(headers.get("region"));
        this.subRegion = lines.get(headers.get("sub-region"));
        if (lines.get(headers.get("region-code")).isEmpty()) this.regionCode = 0;
        else this.regionCode = Integer.parseInt(lines.get(headers.get("region-code")));
        if (lines.get(headers.get("sub-region-code")).isEmpty()) this.subRegionCode = 0;
        else this.subRegionCode = Integer.parseInt(lines.get(headers.get("sub-region-code")));
    }

}
