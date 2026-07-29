package no.kvok.airlinemanagementsim.world.country;


import no.kvok.airlinemanagementsim.utils.CSVUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;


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

    @Async
    @Bean
    CompletableFuture<String> countryPopulator(CountryRepository repository) {

            if (repository.existsById("NO")){
                logger.info("Skipping ingestion of countries");
                return CompletableFuture.completedFuture("Skipping ingestion of countries");
            }
            else{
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

                    logger.info("Finished ingesting {} countries", countries.size());
                    repository.saveAll(countries.values());
                    return CompletableFuture.completedFuture("Finished ingesting countries");

                } catch (JacksonException e) {
                    throw new RuntimeException(e);
                }
            }
    }
}
