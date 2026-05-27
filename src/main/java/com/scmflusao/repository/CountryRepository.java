package com.scmflusao.repository;

import com.scmflusao.model.Country;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CountryRepository extends MongoRepository<Country, String> {
    Optional<Country> findByCode(String code);
}
