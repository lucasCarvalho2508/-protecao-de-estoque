package com.lucasCarvalho2508.stock_guard_api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ReposicaoEstoqueRequest(
        @NotNull
        @Positive
        Integer quantity
) {
}
