package com.gupy.factory.product.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record ProductCompositionRequest(
    @NotBlank String rawMaterialCode,
    @NotNull @DecimalMin(value = "0.0001", inclusive = true) BigDecimal quantity
) {
}
