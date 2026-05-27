package com.scmflusao.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.scmflusao.dto.CityRequest;
import com.scmflusao.dto.CityResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.City;
import com.scmflusao.model.Country;
import com.scmflusao.repository.CityRepository;
import com.scmflusao.repository.CountryRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CityServiceTest {

    @Mock
    private CityRepository cityRepository;

    @Mock
    private CountryRepository countryRepository;

    private CityService cityService;

    @BeforeEach
    void setUp() {
        cityService = new CityService(cityRepository, countryRepository);
    }

    @Test
    void shouldCreateCityWhenCountryExists() {
        CityRequest request = new CityRequest("Sao Paulo", "country-1");
        when(countryRepository.findById("country-1")).thenReturn(Optional.of(new Country("country-1", "BR", "Brasil")));
        when(cityRepository.save(any(City.class))).thenAnswer(invocation -> {
            City city = invocation.getArgument(0);
            return new City("city-1", city.getName(), city.getCountryId());
        });

        CityResponse response = cityService.create(request);

        assertEquals("city-1", response.id());
        assertEquals("Sao Paulo", response.name());
        assertEquals("country-1", response.countryId());
    }

    @Test
    void shouldRejectCreateWhenCountryDoesNotExist() {
        CityRequest request = new CityRequest("Manaus", "missing-country");
        when(countryRepository.findById("missing-country")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> cityService.create(request));
    }

    @Test
    void shouldListCitiesByCountry() {
        when(cityRepository.findByCountryId("country-1")).thenReturn(List.of(
                new City("city-1", "Sao Paulo", "country-1"),
                new City("city-2", "Campinas", "country-1")
        ));

        List<CityResponse> cities = cityService.listByCountry("country-1");

        assertEquals(2, cities.size());
        assertEquals("Sao Paulo", cities.get(0).name());
    }
}
