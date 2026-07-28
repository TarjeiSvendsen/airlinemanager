package no.kvok.airlinemanagementsim.world.country;


import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.logging.logback.LogbackLoggingSystem;
import org.springframework.context.annotation.Bean;
import org.springframework.data.geo.Box;
import org.springframework.data.geo.Point;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class CountryService {

    private final CountryRepository countryRepository;

    private final Logger logger = LoggerFactory.getLogger(CountryService.class);

    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public Country findCountryByISOAlpha2(String alpha2){
        return countryRepository.findCountryByAlpha2(alpha2);
    }

    public Country findCountryByISOAlpha3(String alpha3){
        return countryRepository.findCountryByAlpha3(alpha3);
    }

    private final String folderPrefix = "src/main/resources/external/countries";

    @Bean
    ApplicationRunner countryPopulator(CountryRepository repository) {
        return _ -> {
            if (repository.existsById("NO")){
                System.out.println("Skipping population of countries");
            }
            else{
                Instant timeBefore = Instant.now();
                Map<String,Country> countries = new HashMap<>(300);
                try {
                    // Acquired from: https://github.com/lukes/ISO-3166-Countries-with-Regional-Codes/blob/master/all/all.csv
                    File countryFile = new File(folderPrefix + "/iso_countries.csv");
                    Map<String, Integer> columnHeaders = CSVUtils.getColumnIndexes(countryFile);
                    CSVUtils.performAction(countryFile, (line) -> {
                        CountryDTO dto = new CountryDTO(columnHeaders, CSVUtils.parseLine(line));
                        countries.put(dto.alpha3, new Country(dto));
                    });

                    // Acquired from: https://ourworldindata.org/grapher/number-airline-passengers
                    File travelFile = new File(folderPrefix + "/travel_numbers_by_year.csv");
                    CSVUtils.performAction(travelFile, (line) -> {
                        List<String> params = CSVUtils.parseLine(line);
                        if (countries.containsKey(params.get(1))) {
                            countries.get(params.get(1)).addTravelStat(Integer.parseInt(params.get(2)), Double.parseDouble(params.get(3)));
                        }
                    });

                    // Acquired from: https://www.kaggle.com/datasets/warnely/warnely-country-risk-dataset
                    File travelRiskFile = new File(folderPrefix + "/travel_risk.csv");
                    CSVUtils.performAction(travelRiskFile, (line) -> {
                        List<String> params = CSVUtils.parseLine(line);
                        if (countries.containsKey(params.get(1))) {
                            countries.get(params.get(1)).setTravelRisk(new Country.TravelRisk(Integer.parseInt(params.get(4)), params.get(5)));
                        }
                    });
                    Instant timeAfter = Instant.now();

                    logger.info("Populated {} countries in {} ms", countries.size(),timeAfter.getEpochSecond() - timeBefore.getEpochSecond());
                    repository.saveAll(countries.values());
                } catch (JacksonException e) {
                    throw new RuntimeException(e);
                }
            }
        };
    }
}
