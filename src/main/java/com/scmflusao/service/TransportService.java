package com.scmflusao.service;

import com.scmflusao.dto.TransportRequest;
import com.scmflusao.dto.TransportResponse;
import com.scmflusao.exception.BusinessRuleException;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.Agent;
import com.scmflusao.model.Transport;
import com.scmflusao.model.TransportStatus;
import com.scmflusao.model.TransportType;
import com.scmflusao.repository.AgentRepository;
import com.scmflusao.repository.ItemRepository;
import com.scmflusao.repository.PartnerCompanyRepository;
import com.scmflusao.repository.ProductRepository;
import com.scmflusao.repository.TransportRepository;
import com.scmflusao.repository.WarehouseRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TransportService {

    private final TransportRepository transportRepository;
    private final WarehouseRepository warehouseRepository;
    private final PartnerCompanyRepository partnerCompanyRepository;
    private final AgentRepository agentRepository;
    private final ItemRepository itemRepository;
    private final ProductRepository productRepository;

    public TransportService(TransportRepository transportRepository,
                            WarehouseRepository warehouseRepository,
                            PartnerCompanyRepository partnerCompanyRepository,
                            AgentRepository agentRepository,
                            ItemRepository itemRepository,
                            ProductRepository productRepository) {
        this.transportRepository = transportRepository;
        this.warehouseRepository = warehouseRepository;
        this.partnerCompanyRepository = partnerCompanyRepository;
        this.agentRepository = agentRepository;
        this.itemRepository = itemRepository;
        this.productRepository = productRepository;
    }

    public TransportResponse create(TransportRequest request) {
        validateWarehouses(request.sourceWarehouseId(), request.destinationWarehouseId());
        validatePartnerAndAgent(request.partnerCompanyId(), request.agentId());
        validateLoadByType(request.type(), request.itemId(), request.productId());

        Transport transport = new Transport();
        transport.setType(request.type());
        transport.setItemId(normalizeNullable(request.itemId()));
        transport.setProductId(normalizeNullable(request.productId()));
        transport.setSourceWarehouseId(request.sourceWarehouseId().trim());
        transport.setDestinationWarehouseId(request.destinationWarehouseId().trim());
        transport.setPartnerCompanyId(request.partnerCompanyId().trim());
        transport.setAgentId(request.agentId().trim());
        transport.setStatus(request.status());
        Instant now = Instant.now();
        transport.setCreatedAt(now);
        transport.setUpdatedAt(now);

        return toResponse(transportRepository.save(transport));
    }

    public TransportResponse updateStatus(String transportId, TransportStatus status) {
        Transport transport = transportRepository.findById(transportId)
                .orElseThrow(() -> new ResourceNotFoundException("Transport not found: " + transportId));

        transport.setStatus(status);
        transport.setUpdatedAt(Instant.now());
        return toResponse(transportRepository.save(transport));
    }

    public List<TransportResponse> list() {
        return transportRepository.findAll().stream().map(this::toResponse).toList();
    }

    private void validateWarehouses(String sourceWarehouseId, String destinationWarehouseId) {
        String sourceId = sourceWarehouseId.trim();
        String destinationId = destinationWarehouseId.trim();

        if (sourceId.equals(destinationId)) {
            throw new BusinessRuleException("Source and destination warehouses must be different");
        }
        if (warehouseRepository.findById(sourceId).isEmpty()) {
            throw new ResourceNotFoundException("Source warehouse not found: " + sourceId);
        }
        if (warehouseRepository.findById(destinationId).isEmpty()) {
            throw new ResourceNotFoundException("Destination warehouse not found: " + destinationId);
        }
    }

    private void validatePartnerAndAgent(String partnerCompanyId, String agentId) {
        String companyId = partnerCompanyId.trim();
        String normalizedAgentId = agentId.trim();

        if (partnerCompanyRepository.findById(companyId).isEmpty()) {
            throw new ResourceNotFoundException("Partner company not found: " + companyId);
        }

        Agent agent = agentRepository.findById(normalizedAgentId)
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found: " + normalizedAgentId));

        if (!companyId.equals(agent.getCompanyId())) {
            throw new BusinessRuleException("Agent does not belong to informed partner company");
        }
    }

    private void validateLoadByType(TransportType type, String itemId, String productId) {
        if (type == TransportType.ITEM) {
            String normalizedItemId = normalizeRequired(itemId, "itemId is required for ITEM transport");
            if (productId != null && !productId.isBlank()) {
                throw new BusinessRuleException("productId must be empty for ITEM transport");
            }
            if (itemRepository.findById(normalizedItemId).isEmpty()) {
                throw new ResourceNotFoundException("Item not found: " + normalizedItemId);
            }
            return;
        }

        String normalizedProductId = normalizeRequired(productId, "productId is required for PRODUCT transport");
        if (itemId != null && !itemId.isBlank()) {
            throw new BusinessRuleException("itemId must be empty for PRODUCT transport");
        }
        if (productRepository.findById(normalizedProductId).isEmpty()) {
            throw new ResourceNotFoundException("Product not found: " + normalizedProductId);
        }
    }

    private String normalizeRequired(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new BusinessRuleException(message);
        }
        return value.trim();
    }

    private String normalizeNullable(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    private TransportResponse toResponse(Transport transport) {
        return new TransportResponse(
                transport.getId(),
                transport.getType(),
                transport.getItemId(),
                transport.getProductId(),
                transport.getSourceWarehouseId(),
                transport.getDestinationWarehouseId(),
                transport.getPartnerCompanyId(),
                transport.getAgentId(),
                transport.getStatus(),
                transport.getCreatedAt(),
                transport.getUpdatedAt()
        );
    }
}
