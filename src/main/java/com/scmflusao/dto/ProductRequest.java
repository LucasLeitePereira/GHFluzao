package com.scmflusao.dto;

import com.scmflusao.model.RegistrationStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record ProductRequest(
        @NotBlank @Size(max = 140) String name,
        @NotBlank @Size(max = 400) String description,
        @NotBlank String manufacturingCityId,
        @NotNull RegistrationStatus status,
        @NotEmpty List<@Valid ProductComponentRequest> components
) {
}
