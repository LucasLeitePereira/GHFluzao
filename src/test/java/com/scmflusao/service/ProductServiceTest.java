package com.scmflusao.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.scmflusao.dto.ProductComponentRequest;
import com.scmflusao.dto.ProductRequest;
import com.scmflusao.dto.ProductResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.City;
import com.scmflusao.model.Product;
import com.scmflusao.model.ProductComponent;
import com.scmflusao.model.RegistrationStatus;
import com.scmflusao.repository.CityRepository;
import com.scmflusao.repository.ItemRepository;
import com.scmflusao.repository.ProductRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CityRepository cityRepository;

    @Mock
    private ItemRepository itemRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productRepository, cityRepository, itemRepository);
    }

    @Test
    void shouldCreateProductWithValidComponents() {
        ProductRequest request = new ProductRequest(
                "Notebook",
                "Modelo A",
                "city-1",
                RegistrationStatus.ACTIVE,
                List.of(new ProductComponentRequest("it-1", 2), new ProductComponentRequest("it-2", 1))
        );

        when(cityRepository.findById("city-1")).thenReturn(Optional.of(new City("city-1", "Sao Paulo", "country-1")));
        when(itemRepository.findById("it-1")).thenReturn(Optional.of(new com.scmflusao.model.Item()));
        when(itemRepository.findById("it-2")).thenReturn(Optional.of(new com.scmflusao.model.Item()));
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> {
            Product product = invocation.getArgument(0);
            return new Product("pr-1", product.getName(), product.getDescription(), product.getManufacturingCityId(),
                    product.getStatus(), product.getComponents());
        });

        ProductResponse response = productService.create(request);

        assertEquals("pr-1", response.id());
        assertEquals(2, response.components().size());
    }

    @Test
    void shouldFailWhenManufacturingCityMissing() {
        when(cityRepository.findById("missing")).thenReturn(Optional.empty());

        ProductRequest request = new ProductRequest(
                "Notebook",
                "Modelo A",
                "missing",
                RegistrationStatus.DRAFT,
                List.of(new ProductComponentRequest("it-1", 1))
        );

        assertThrows(ResourceNotFoundException.class, () -> productService.create(request));
    }

    @Test
    void shouldFailWhenComponentItemMissing() {
        when(cityRepository.findById("city-1")).thenReturn(Optional.of(new City("city-1", "Sao Paulo", "country-1")));
        when(itemRepository.findById("it-missing")).thenReturn(Optional.empty());

        ProductRequest request = new ProductRequest(
                "Notebook",
                "Modelo A",
                "city-1",
                RegistrationStatus.DRAFT,
                List.of(new ProductComponentRequest("it-missing", 1))
        );

        assertThrows(ResourceNotFoundException.class, () -> productService.create(request));
    }
}
