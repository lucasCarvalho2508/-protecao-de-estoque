package com.lucasCarvalho2508.stock_guard_api.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CriarProdutoRequest(
        @NotBlank
        @Size(max = 50)
        String sku,

        @NotBlank
        @Size(max = 150)
        String name,

        @NotNull
        @PositiveOrZero
        @DecimalMax("99999999.99")
        BigDecimal price,

        @NotNull
        @PositiveOrZero
        Integer initialStock
) {
}
