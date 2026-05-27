package com.scmflusao.service;

import com.scmflusao.dto.ProductComponentRequest;
import com.scmflusao.dto.ProductComponentResponse;
import com.scmflusao.dto.ProductRequest;
import com.scmflusao.dto.ProductResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.Product;
import com.scmflusao.model.ProductComponent;
import com.scmflusao.repository.CityRepository;
import com.scmflusao.repository.ItemRepository;
import com.scmflusao.repository.ProductRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CityRepository cityRepository;
    private final ItemRepository itemRepository;

    public ProductService(ProductRepository productRepository,
                          CityRepository cityRepository,
                          ItemRepository itemRepository) {
        this.productRepository = productRepository;
        this.cityRepository = cityRepository;
        this.itemRepository = itemRepository;
    }

    public ProductResponse create(ProductRequest request) {
        String cityId = request.manufacturingCityId().trim();
        if (cityRepository.findById(cityId).isEmpty()) {
            throw new ResourceNotFoundException("Manufacturing city not found: " + cityId);
        }

        List<ProductComponent> components = request.components().stream()
                .map(this::validateAndMapComponent)
                .toList();

        Product product = new Product();
        product.setName(request.name().trim());
        product.setDescription(request.description().trim());
        product.setManufacturingCityId(cityId);
        product.setStatus(request.status());
        product.setComponents(components);

        Product saved = productRepository.save(product);
        return toResponse(saved);
    }

    public List<ProductResponse> list() {
        return productRepository.findAll().stream().map(this::toResponse).toList();
    }

    private ProductComponent validateAndMapComponent(ProductComponentRequest request) {
        String itemId = request.itemId().trim();
        if (itemRepository.findById(itemId).isEmpty()) {
            throw new ResourceNotFoundException("Item not found in product composition: " + itemId);
        }

        return new ProductComponent(itemId, request.quantity());
    }

    private ProductResponse toResponse(Product product) {
        List<ProductComponentResponse> components = product.getComponents().stream()
                .map(c -> new ProductComponentResponse(c.getItemId(), c.getQuantity()))
                .toList();

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getManufacturingCityId(),
                product.getStatus(),
                components
        );
    }
}
