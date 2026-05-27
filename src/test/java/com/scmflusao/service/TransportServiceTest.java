package com.scmflusao.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.scmflusao.dto.TransportRequest;
import com.scmflusao.dto.TransportResponse;
import com.scmflusao.exception.BusinessRuleException;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.Agent;
import com.scmflusao.model.Item;
import com.scmflusao.model.PartnerCompany;
import com.scmflusao.model.Transport;
import com.scmflusao.model.TransportStatus;
import com.scmflusao.model.TransportType;
import com.scmflusao.model.Warehouse;
import com.scmflusao.repository.AgentRepository;
import com.scmflusao.repository.ItemRepository;
import com.scmflusao.repository.PartnerCompanyRepository;
import com.scmflusao.repository.ProductRepository;
import com.scmflusao.repository.TransportRepository;
import com.scmflusao.repository.WarehouseRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TransportServiceTest {

    @Mock
    private TransportRepository transportRepository;

    @Mock
    private WarehouseRepository warehouseRepository;

    @Mock
    private PartnerCompanyRepository partnerCompanyRepository;

    @Mock
    private AgentRepository agentRepository;

    @Mock
    private ItemRepository itemRepository;

    @Mock
    private ProductRepository productRepository;

    private TransportService transportService;

    @BeforeEach
    void setUp() {
        transportService = new TransportService(
                transportRepository,
                warehouseRepository,
                partnerCompanyRepository,
                agentRepository,
                itemRepository,
                productRepository
        );
    }

    @Test
    void shouldCreateItemTransportWhenAllReferencesAreValid() {
        TransportRequest request = new TransportRequest(
                TransportType.ITEM,
                "it-1",
                null,
                "wh-1",
                "wh-2",
                "pc-1",
                "ag-1",
                TransportStatus.PLANNED
        );

        mockCommonReferences();
        when(itemRepository.findById("it-1")).thenReturn(Optional.of(new Item()));
        when(transportRepository.save(any(Transport.class))).thenAnswer(invocation -> {
            Transport transport = invocation.getArgument(0);
            transport.setId("tr-1");
            return transport;
        });

        TransportResponse response = transportService.create(request);

        assertEquals("tr-1", response.id());
        assertEquals(TransportType.ITEM, response.type());
        assertEquals("it-1", response.itemId());
    }

    @Test
    void shouldRejectWhenSourceEqualsDestination() {
        TransportRequest request = new TransportRequest(
                TransportType.ITEM,
                "it-1",
                null,
                "wh-1",
                "wh-1",
                "pc-1",
                "ag-1",
                TransportStatus.PLANNED
        );

        assertThrows(BusinessRuleException.class, () -> transportService.create(request));
    }

    @Test
    void shouldRejectWhenAgentBelongsToAnotherCompany() {
        TransportRequest request = new TransportRequest(
                TransportType.ITEM,
                "it-1",
                null,
                "wh-1",
                "wh-2",
                "pc-1",
                "ag-2",
                TransportStatus.PLANNED
        );

        when(warehouseRepository.findById("wh-1")).thenReturn(Optional.of(new Warehouse()));
        when(warehouseRepository.findById("wh-2")).thenReturn(Optional.of(new Warehouse()));
        when(partnerCompanyRepository.findById("pc-1")).thenReturn(Optional.of(new PartnerCompany()));
        when(agentRepository.findById("ag-2")).thenReturn(Optional.of(new Agent("ag-2", "A", "a@a.com", "pc-2", true)));

        assertThrows(BusinessRuleException.class, () -> transportService.create(request));
    }

    @Test
    void shouldRejectProductTransportWhenProductDoesNotExist() {
        TransportRequest request = new TransportRequest(
                TransportType.PRODUCT,
                null,
                "pr-x",
                "wh-1",
                "wh-2",
                "pc-1",
                "ag-1",
                TransportStatus.PLANNED
        );

        mockCommonReferences();
        when(productRepository.findById("pr-x")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> transportService.create(request));
    }

    private void mockCommonReferences() {
        when(warehouseRepository.findById("wh-1")).thenReturn(Optional.of(new Warehouse("wh-1", "A", "city-1", true)));
        when(warehouseRepository.findById("wh-2")).thenReturn(Optional.of(new Warehouse("wh-2", "B", "city-2", true)));
        when(partnerCompanyRepository.findById("pc-1")).thenReturn(Optional.of(new PartnerCompany("pc-1", "Trans", "111", true)));
        when(agentRepository.findById("ag-1")).thenReturn(Optional.of(new Agent("ag-1", "Maria", "maria@t.com", "pc-1", true)));
    }
}
