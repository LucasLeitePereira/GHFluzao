package com.scmflusao.service;

import com.scmflusao.dto.CityRequest;
import com.scmflusao.dto.CityResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.City;
import com.scmflusao.repository.CityRepository;
import com.scmflusao.repository.CountryRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CityService {

    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;

    public CityService(CityRepository cityRepository, CountryRepository countryRepository) {
        this.cityRepository = cityRepository;
        this.countryRepository = countryRepository;
    }

    public CityResponse create(CityRequest request) {
        String countryId = request.countryId().trim();
        if (countryRepository.findById(countryId).isEmpty()) {
            throw new ResourceNotFoundException("Country not found: " + countryId);
        }

        City city = new City();
        city.setName(request.name().trim());
        city.setCountryId(countryId);

        City saved = cityRepository.save(city);
        return new CityResponse(saved.getId(), saved.getName(), saved.getCountryId());
    }

    public List<CityResponse> listByCountry(String countryId) {
        return cityRepository.findByCountryId(countryId)
                .stream()
                .map(city -> new CityResponse(city.getId(), city.getName(), city.getCountryId()))
                .toList();
    }
}
