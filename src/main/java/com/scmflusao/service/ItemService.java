package com.scmflusao.service;

import com.scmflusao.dto.ItemRequest;
import com.scmflusao.dto.ItemResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.Item;
import com.scmflusao.repository.CityRepository;
import com.scmflusao.repository.ItemRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final CityRepository cityRepository;

    public ItemService(ItemRepository itemRepository, CityRepository cityRepository) {
        this.itemRepository = itemRepository;
        this.cityRepository = cityRepository;
    }

    public ItemResponse create(ItemRequest request) {
        String cityId = request.originCityId().trim();
        if (cityRepository.findById(cityId).isEmpty()) {
            throw new ResourceNotFoundException("City not found: " + cityId);
        }

        Item item = new Item();
        item.setName(request.name().trim());
        item.setOriginCityId(cityId);
        item.setStatus(request.status());

        Item saved = itemRepository.save(item);
        return new ItemResponse(saved.getId(), saved.getName(), saved.getOriginCityId(), saved.getStatus());
    }

    public List<ItemResponse> listByCity(String cityId) {
        return itemRepository.findByOriginCityId(cityId)
                .stream()
                .map(i -> new ItemResponse(i.getId(), i.getName(), i.getOriginCityId(), i.getStatus()))
                .toList();
    }
}
