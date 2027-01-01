package com.lucasCarvalho2508.stock_guard_api.controller;

import org.springdoc.core.annotations.ParameterObject;
import com.lucasCarvalho2508.stock_guard_api.dto.CriarProdutoRequest;
import com.lucasCarvalho2508.stock_guard_api.dto.ProdutoResponse;
import com.lucasCarvalho2508.stock_guard_api.dto.ReposicaoEstoqueRequest;
import com.lucasCarvalho2508.stock_guard_api.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<ProdutoResponse> createProduct(
            @Valid @RequestBody CriarProdutoRequest request
    ) {
        ProdutoResponse response = produtoService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<ProdutoResponse>> listProducts(
            @ParameterObject @PageableDefault(size = 10, sort = "nome") Pageable pageable
    ) {
        return ResponseEntity.ok(produtoService.listProducts(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> getProductById(@PathVariable UUID id) {
        return ResponseEntity.ok(produtoService.getProductById(id));
    }

    @PatchMapping("/{id}/restock")
    public ResponseEntity<ProdutoResponse> restockProduct(
            @PathVariable UUID id,
            @Valid @RequestBody ReposicaoEstoqueRequest request
    ) {
        return ResponseEntity.ok(produtoService.restockProduct(id, request));
    }
}
