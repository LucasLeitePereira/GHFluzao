package com.scmflusao.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.scmflusao.dto.CountryRequest;
import com.scmflusao.dto.CountryResponse;
import com.scmflusao.exception.DuplicateResourceException;
import com.scmflusao.model.Country;
import com.scmflusao.repository.CountryRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CountryServiceTest {

    @Mock
    private CountryRepository countryRepository;

    private CountryService countryService;

    @BeforeEach
    void setUp() {
        countryService = new CountryService(countryRepository);
    }

    @Test
    void shouldCreateCountryWhenCodeIsUnique() {
        CountryRequest request = new CountryRequest("br", "Brasil");

        when(countryRepository.findByCode("BR")).thenReturn(Optional.empty());
        when(countryRepository.save(any(Country.class))).thenAnswer(invocation -> {
            Country toSave = invocation.getArgument(0);
            return new Country("1", toSave.getCode(), toSave.getName());
        });

        CountryResponse response = countryService.create(request);

        assertEquals("1", response.id());
        assertEquals("BR", response.code());
        assertEquals("Brasil", response.name());
    }

    @Test
    void shouldRejectDuplicateCountryCode() {
        CountryRequest request = new CountryRequest("BR", "Brasil");
        when(countryRepository.findByCode("BR")).thenReturn(Optional.of(new Country("10", "BR", "Brasil")));

        assertThrows(DuplicateResourceException.class, () -> countryService.create(request));
    }

    @Test
    void shouldListCountries() {
        when(countryRepository.findAll()).thenReturn(List.of(
                new Country("1", "BR", "Brasil"),
                new Country("2", "US", "United States")
        ));

        List<CountryResponse> countries = countryService.list();

        assertEquals(2, countries.size());
        assertEquals("BR", countries.get(0).code());
        assertEquals("US", countries.get(1).code());
    }
}
