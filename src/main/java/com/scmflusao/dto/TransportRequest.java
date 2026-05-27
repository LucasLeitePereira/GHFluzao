package com.scmflusao.dto;

import com.scmflusao.model.TransportStatus;
import com.scmflusao.model.TransportType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TransportRequest(
        @NotNull TransportType type,
        String itemId,
        String productId,
        @NotBlank String sourceWarehouseId,
        @NotBlank String destinationWarehouseId,
        @NotBlank String partnerCompanyId,
        @NotBlank String agentId,
        @NotNull TransportStatus status
) {
}
