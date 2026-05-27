package com.scmflusao.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ProductComponentRequest(
        @NotBlank String itemId,
        @Min(1) int quantity
) {
}
