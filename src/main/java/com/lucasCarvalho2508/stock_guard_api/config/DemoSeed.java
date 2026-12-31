package com.lucasCarvalho2508.stock_guard_api.config;

import com.lucasCarvalho2508.stock_guard_api.model.entity.Produto;
import com.lucasCarvalho2508.stock_guard_api.repository.ProdutoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

// Seed de DEMONSTRAÇÃO do portfólio: produtos 100% fictícios, só roda
// com DEMO_SEED=true. Idempotente: busca por SKU antes de criar, nunca
// duplica nem sobrescreve. Nunca ligar com dado real.
@Component
@ConditionalOnProperty(name = "demo.seed", havingValue = "true")
public class DemoSeed implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(DemoSeed.class);

    private final ProdutoRepository repository;

    public DemoSeed(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(ApplicationArguments args) {
        List<Produto> ficticios = List.of(
                produto("DEMO-001", "Teclado mecânico (fictício)", "349.90", 25),
                produto("DEMO-002", "Mouse sem fio (fictício)", "129.90", 40),
                produto("DEMO-003", "Monitor 24 polegadas (fictício)", "899.00", 12),
                produto("DEMO-004", "Cadeira ergonômica (fictícia)", "1199.00", 5),
                produto("DEMO-005", "Hub USB-C (fictício)", "89.90", 0)
        );
        int criados = 0;
        for (Produto produto : ficticios) {
            if (!repository.existsBySku(produto.getSku())) {
                repository.save(produto);
                criados++;
            }
        }
        logger.info("DemoSeed: {} produto(s) fictício(s) criado(s), {} já existia(m).",
                criados, ficticios.size() - criados);
    }

    private Produto produto(String sku, String nome, String preco, int estoque) {
        Produto produto = new Produto();
        produto.setSku(sku);
        produto.setNome(nome);
        produto.setPreco(new BigDecimal(preco));
        produto.setQuantidadeEstoque(estoque);
        return produto;
    }
}
