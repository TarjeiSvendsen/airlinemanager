package no.kvok.airlinemanagementsim.world.country;


import org.springframework.stereotype.Service;

@Service
public class CountryService {

    private final CountryRepository countryRepository;

    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public Country findCountryByISOAlpha2(String alpha2){
        return countryRepository.findCountryByAlpha2(alpha2);
    }

    public Country findCountryByISOAlpha3(String alpha3){
        return countryRepository.findCountryByAlpha3(alpha3);
    }
}
