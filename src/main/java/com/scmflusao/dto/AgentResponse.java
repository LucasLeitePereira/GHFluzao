package com.scmflusao.dto;

public record AgentResponse(
        String id,
        String name,
        String email,
        String companyId,
        boolean active
) {
}
