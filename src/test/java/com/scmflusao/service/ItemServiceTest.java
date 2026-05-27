package com.scmflusao.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.scmflusao.dto.ItemRequest;
import com.scmflusao.dto.ItemResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.City;
import com.scmflusao.model.Item;
import com.scmflusao.model.RegistrationStatus;
import com.scmflusao.repository.CityRepository;
import com.scmflusao.repository.ItemRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @Mock
    private CityRepository cityRepository;

    private ItemService itemService;

    @BeforeEach
    void setUp() {
        itemService = new ItemService(itemRepository, cityRepository);
    }

    @Test
    void shouldCreateItemWhenCityExists() {
        when(cityRepository.findById("city-1")).thenReturn(Optional.of(new City("city-1", "Manaus", "country-1")));
        when(itemRepository.save(any(Item.class))).thenAnswer(invocation -> {
            Item item = invocation.getArgument(0);
            return new Item("it-1", item.getName(), item.getOriginCityId(), item.getStatus());
        });

        ItemResponse response = itemService.create(new ItemRequest("Tela LCD", "city-1", RegistrationStatus.ACTIVE));

        assertEquals("it-1", response.id());
        assertEquals(RegistrationStatus.ACTIVE, response.status());
    }

    @Test
    void shouldFailWhenCityMissing() {
        when(cityRepository.findById("missing")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> itemService.create(new ItemRequest("X", "missing", RegistrationStatus.DRAFT)));
    }

    @Test
    void shouldListItemsByCity() {
        when(itemRepository.findByOriginCityId("city-1")).thenReturn(List.of(
                new Item("it-1", "Placa", "city-1", RegistrationStatus.ACTIVE),
                new Item("it-2", "Bateria", "city-1", RegistrationStatus.DRAFT)
        ));

        assertEquals(2, itemService.listByCity("city-1").size());
    }
}
