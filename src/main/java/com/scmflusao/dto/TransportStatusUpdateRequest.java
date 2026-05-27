package com.scmflusao.dto;

import com.scmflusao.model.TransportStatus;
import jakarta.validation.constraints.NotNull;

public record TransportStatusUpdateRequest(
        @NotNull TransportStatus status
) {
}
