package com.scmflusao.service;

import com.scmflusao.dto.CountryRequest;
import com.scmflusao.dto.CountryResponse;
import com.scmflusao.exception.DuplicateResourceException;
import com.scmflusao.model.Country;
import com.scmflusao.repository.CountryRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CountryService {

    private final CountryRepository countryRepository;

    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public CountryResponse create(CountryRequest request) {
        String normalizedCode = request.code().trim().toUpperCase();
        if (countryRepository.findByCode(normalizedCode).isPresent()) {
            throw new DuplicateResourceException("Country code already exists: " + normalizedCode);
        }

        Country country = new Country();
        country.setCode(normalizedCode);
        country.setName(request.name().trim());

        Country saved = countryRepository.save(country);
        return new CountryResponse(saved.getId(), saved.getCode(), saved.getName());
    }

    public List<CountryResponse> list() {
        return countryRepository.findAll()
                .stream()
                .map(country -> new CountryResponse(country.getId(), country.getCode(), country.getName()))
                .toList();
    }
}
