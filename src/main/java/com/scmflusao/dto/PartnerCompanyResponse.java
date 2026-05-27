package com.scmflusao.dto;

public record PartnerCompanyResponse(
        String id,
        String name,
        String taxId,
        boolean active
) {
}
