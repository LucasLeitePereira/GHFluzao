package com.scmflusao.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.scmflusao.dto.WarehouseRequest;
import com.scmflusao.dto.WarehouseResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.City;
import com.scmflusao.model.Warehouse;
import com.scmflusao.repository.CityRepository;
import com.scmflusao.repository.WarehouseRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class WarehouseServiceTest {

    @Mock
    private WarehouseRepository warehouseRepository;

    @Mock
    private CityRepository cityRepository;

    private WarehouseService warehouseService;

    @BeforeEach
    void setUp() {
        warehouseService = new WarehouseService(warehouseRepository, cityRepository);
    }

    @Test
    void shouldCreateWarehouseWhenCityExists() {
        WarehouseRequest request = new WarehouseRequest("CD-SP", "city-1", true);
        when(cityRepository.findById("city-1")).thenReturn(Optional.of(new City("city-1", "Sao Paulo", "country-1")));
        when(warehouseRepository.save(any(Warehouse.class))).thenAnswer(invocation -> {
            Warehouse warehouse = invocation.getArgument(0);
            return new Warehouse("wh-1", warehouse.getName(), warehouse.getCityId(), warehouse.isActive());
        });

        WarehouseResponse response = warehouseService.create(request);

        assertEquals("wh-1", response.id());
        assertEquals("CD-SP", response.name());
        assertEquals("city-1", response.cityId());
    }

    @Test
    void shouldFailWhenCityDoesNotExist() {
        when(cityRepository.findById("missing")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> warehouseService.create(new WarehouseRequest("CD", "missing", true)));
    }

    @Test
    void shouldListByCity() {
        when(warehouseRepository.findByCityId("city-1")).thenReturn(List.of(
                new Warehouse("wh-1", "CD-1", "city-1", true),
                new Warehouse("wh-2", "CD-2", "city-1", false)
        ));

        List<WarehouseResponse> result = warehouseService.listByCity("city-1");

        assertEquals(2, result.size());
        assertEquals("CD-1", result.get(0).name());
    }
}
