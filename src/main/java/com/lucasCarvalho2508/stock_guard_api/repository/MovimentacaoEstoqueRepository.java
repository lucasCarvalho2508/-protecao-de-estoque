package com.lucasCarvalho2508.stock_guard_api.repository;

import com.lucasCarvalho2508.stock_guard_api.model.entity.MovimentacaoEstoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, UUID> {

    @Query("""
            SELECT movimentacao
            FROM MovimentacaoEstoque movimentacao
            WHERE movimentacao.produto.id = :productId
            ORDER BY movimentacao.criadoEm DESC
            """)
    List<MovimentacaoEstoque> findByProductIdOrderByCreatedAtDesc(@Param("productId") UUID productId);
}
