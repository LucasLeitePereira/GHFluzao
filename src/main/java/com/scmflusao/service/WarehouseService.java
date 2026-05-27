package com.scmflusao.service;

import com.scmflusao.dto.WarehouseRequest;
import com.scmflusao.dto.WarehouseResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.Warehouse;
import com.scmflusao.repository.CityRepository;
import com.scmflusao.repository.WarehouseRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final CityRepository cityRepository;

    public WarehouseService(WarehouseRepository warehouseRepository, CityRepository cityRepository) {
        this.warehouseRepository = warehouseRepository;
        this.cityRepository = cityRepository;
    }

    public WarehouseResponse create(WarehouseRequest request) {
        String cityId = request.cityId().trim();
        if (cityRepository.findById(cityId).isEmpty()) {
            throw new ResourceNotFoundException("City not found: " + cityId);
        }

        Warehouse warehouse = new Warehouse();
        warehouse.setName(request.name().trim());
        warehouse.setCityId(cityId);
        warehouse.setActive(request.active());

        Warehouse saved = warehouseRepository.save(warehouse);
        return new WarehouseResponse(saved.getId(), saved.getName(), saved.getCityId(), saved.isActive());
    }

    public List<WarehouseResponse> listByCity(String cityId) {
        return warehouseRepository.findByCityId(cityId)
                .stream()
                .map(w -> new WarehouseResponse(w.getId(), w.getName(), w.getCityId(), w.isActive()))
                .toList();
    }
}
