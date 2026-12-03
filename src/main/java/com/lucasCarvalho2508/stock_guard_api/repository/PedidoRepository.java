package com.lucasCarvalho2508.stock_guard_api.repository;

import com.lucasCarvalho2508.stock_guard_api.model.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PedidoRepository extends JpaRepository<Pedido, UUID> {
}
