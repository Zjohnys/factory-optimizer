package com.gupy.factory.product.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

public record ProductRequest(
    @NotBlank String code,
    @NotBlank String name,
    @NotNull @DecimalMin(value = "0.01", inclusive = true) BigDecimal value,
    @NotEmpty List<@Valid ProductCompositionRequest> composition
) {
}
