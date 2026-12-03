package com.lucasCarvalho2508.stock_guard_api.service;

import com.lucasCarvalho2508.stock_guard_api.dto.CriarProdutoRequest;
import com.lucasCarvalho2508.stock_guard_api.dto.ProdutoResponse;
import com.lucasCarvalho2508.stock_guard_api.dto.ReposicaoEstoqueRequest;
import com.lucasCarvalho2508.stock_guard_api.exception.SkuDuplicadoException;
import com.lucasCarvalho2508.stock_guard_api.exception.RecursoNaoEncontradoException;
import com.lucasCarvalho2508.stock_guard_api.model.entity.MovimentacaoEstoque;
import com.lucasCarvalho2508.stock_guard_api.model.entity.Produto;
import com.lucasCarvalho2508.stock_guard_api.model.enums.TipoMovimentacao;
import com.lucasCarvalho2508.stock_guard_api.repository.MovimentacaoEstoqueRepository;
import com.lucasCarvalho2508.stock_guard_api.repository.ProdutoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;

    public ProdutoService(
            ProdutoRepository produtoRepository,
            MovimentacaoEstoqueRepository movimentacaoEstoqueRepository
    ) {
        this.produtoRepository = produtoRepository;
        this.movimentacaoEstoqueRepository = movimentacaoEstoqueRepository;
    }

    @Transactional
    public ProdutoResponse createProduct(CriarProdutoRequest request) {
        String sku = request.sku().trim().toUpperCase(Locale.ROOT);
        if (produtoRepository.existsBySku(sku)) {
            throw new SkuDuplicadoException("Já existe um produto cadastrado com o SKU " + sku + ".");
        }

        Produto produto = new Produto();
        produto.setSku(sku);
        produto.setNome(request.name());
        produto.setPreco(request.price());
        produto.setQuantidadeEstoque(request.initialStock());

        Produto produtoSalvo = produtoRepository.save(produto);

        if (request.initialStock() > 0) {
            registrarEntrada(produtoSalvo, request.initialStock());
        }

        return ProdutoResponse.fromEntity(produtoSalvo);
    }

    @Transactional(readOnly = true)
    public Page<ProdutoResponse> listProducts(Pageable pageable) {
        return produtoRepository.findAll(pageable).map(ProdutoResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public ProdutoResponse getProductById(UUID id) {
        Produto produto = buscarProduto(id);
        return ProdutoResponse.fromEntity(produto);
    }

    @Transactional
    public ProdutoResponse restockProduct(UUID id, ReposicaoEstoqueRequest request) {
        Produto produto = buscarProduto(id);
        produto.setQuantidadeEstoque(Math.addExact(produto.getQuantidadeEstoque(), request.quantity()));
        Produto produtoSalvo = produtoRepository.save(produto);

        registrarEntrada(produtoSalvo, request.quantity());

        return ProdutoResponse.fromEntity(produtoSalvo);
    }

    private Produto buscarProduto(UUID id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + id));
    }

    private void registrarEntrada(Produto produto, int quantidade) {
        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();
        movimentacao.setProduto(produto);
        movimentacao.setTipoMovimentacao(TipoMovimentacao.INBOUND);
        movimentacao.setQuantidade(quantidade);
        movimentacaoEstoqueRepository.save(movimentacao);
    }
}
