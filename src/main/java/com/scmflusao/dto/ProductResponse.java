package com.scmflusao.dto;

import com.scmflusao.model.RegistrationStatus;
import java.util.List;

public record ProductResponse(
        String id,
        String name,
        String description,
        String manufacturingCityId,
        RegistrationStatus status,
        List<ProductComponentResponse> components
) {
}
