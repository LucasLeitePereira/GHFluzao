package com.scmflusao.dto;

import com.scmflusao.model.RegistrationStatus;

public record ItemResponse(
        String id,
        String name,
        String originCityId,
        RegistrationStatus status
) {
}
