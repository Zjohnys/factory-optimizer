package com.gupy.factory.product.dto;

import java.math.BigDecimal;

public record ProductCompositionResponse(
    String rawMaterialCode,
    String rawMaterialName,
    BigDecimal quantity,
    String unit
) {
}
