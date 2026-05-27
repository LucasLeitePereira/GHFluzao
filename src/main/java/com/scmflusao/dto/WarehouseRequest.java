package com.scmflusao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WarehouseRequest(
        @NotBlank @Size(max = 120) String name,
        @NotBlank String cityId,
        boolean active
) {
}
