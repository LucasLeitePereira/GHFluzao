package com.scmflusao.dto;

public record WarehouseResponse(
        String id,
        String name,
        String cityId,
        boolean active
) {
}
