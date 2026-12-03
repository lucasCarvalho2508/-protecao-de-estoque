package com.lucasCarvalho2508.stock_guard_api.dto;

import com.lucasCarvalho2508.stock_guard_api.model.entity.Produto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record ProdutoResponse(
        UUID id,
        String sku,
        String name,
        BigDecimal price,
        Integer stockQuantity,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
    public static ProdutoResponse fromEntity(Produto product) {
        return new ProdutoResponse(
                product.getId(),
                product.getSku(),
                product.getNome(),
                product.getPreco(),
                product.getQuantidadeEstoque(),
                product.getCriadoEm(),
                product.getAtualizadoEm()
        );
    }
}
