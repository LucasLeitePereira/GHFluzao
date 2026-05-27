package com.scmflusao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CountryRequest(
        @NotBlank @Size(max = 3) String code,
        @NotBlank @Size(max = 100) String name
) {
}
