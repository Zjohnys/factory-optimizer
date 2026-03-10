package com.gupy.factory.optimization.dto;

import java.math.BigDecimal;

public record ProductionSuggestionItemResponse(
    String productCode,
    String productName,
    int quantity,
    BigDecimal unitValue,
    BigDecimal totalValue
) {
}
