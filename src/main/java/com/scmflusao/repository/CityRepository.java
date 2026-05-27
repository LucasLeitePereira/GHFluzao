package com.scmflusao.repository;

import com.scmflusao.model.City;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CityRepository extends MongoRepository<City, String> {
    List<City> findByCountryId(String countryId);
}
