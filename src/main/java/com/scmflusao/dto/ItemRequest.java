package com.scmflusao.dto;

import com.scmflusao.model.RegistrationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ItemRequest(
        @NotBlank @Size(max = 140) String name,
        @NotBlank String originCityId,
        @NotNull RegistrationStatus status
) {
}
