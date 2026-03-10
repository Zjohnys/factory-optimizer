package com.gupy.factory.product.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponse(
    Long id,
    String code,
    String name,
    BigDecimal value,
    List<ProductCompositionResponse> composition
) {
}
