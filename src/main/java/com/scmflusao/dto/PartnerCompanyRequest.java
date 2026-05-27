package com.scmflusao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PartnerCompanyRequest(
        @NotBlank @Size(max = 140) String name,
        @NotBlank @Size(max = 20) String taxId,
        boolean active
) {
}
