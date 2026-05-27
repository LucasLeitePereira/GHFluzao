package com.scmflusao.dto;

import com.scmflusao.model.TransportStatus;
import com.scmflusao.model.TransportType;
import java.time.Instant;

public record TransportResponse(
        String id,
        TransportType type,
        String itemId,
        String productId,
        String sourceWarehouseId,
        String destinationWarehouseId,
        String partnerCompanyId,
        String agentId,
        TransportStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}
