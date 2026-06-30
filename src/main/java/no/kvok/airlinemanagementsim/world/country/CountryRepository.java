package no.kvok.airlinemanagementsim.world.country;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface CountryRepository extends MongoRepository<Country,String> {

    Country findCountryByAlpha2(String alpha2);

    Country findCountryByAlpha3(String alpha3);

}
