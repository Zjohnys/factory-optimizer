package com.gupy.factory.rawmaterial.dto;

import java.math.BigDecimal;

public record RawMaterialResponse(
    Long id,
    String code,
    String name,
    BigDecimal stockQuantity,
    String unit
) {
}
