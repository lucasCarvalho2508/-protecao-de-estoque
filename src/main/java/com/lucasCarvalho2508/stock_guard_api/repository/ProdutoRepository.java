package com.lucasCarvalho2508.stock_guard_api.repository;

import com.lucasCarvalho2508.stock_guard_api.model.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProdutoRepository extends JpaRepository<Produto, UUID> {

    boolean existsBySku(String sku);

    Optional<Produto> findBySku(String sku);
}
