CREATE TABLE products (
    id UUID PRIMARY KEY,
    sku VARCHAR(50) NOT NULL UNIQUE,
    nome VARCHAR(150) NOT NULL,
    preco NUMERIC(10, 2) NOT NULL,
    quantidade_estoque INTEGER NOT NULL CHECK (quantidade_estoque >= 0),
    criado_em TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    atualizado_em TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);
CREATE TABLE orders (
                        id UUID PRIMARY KEY,
                        email_cliente VARCHAR(150) NOT NULL,
                        status VARCHAR(30) NOT NULL,
                        valor_total NUMERIC(10, 2) NOT NULL
                            CHECK (valor_total >= 0),
                        criado_em TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE TABLE order_items (
                             id UUID PRIMARY KEY,
                             pedido_id UUID NOT NULL REFERENCES orders(id),
                             produto_id UUID NOT NULL REFERENCES products(id),
                             quantidade INTEGER NOT NULL CHECK (quantidade > 0),
                             preco_unitario NUMERIC(10, 2) NOT NULL CHECK (preco_unitario >= 0)
);

CREATE TABLE stock_movements (
                                 id UUID PRIMARY KEY,
                                 produto_id UUID NOT NULL REFERENCES products(id),
                                 tipo_movimentacao VARCHAR(20) NOT NULL,
                                 quantidade INTEGER NOT NULL CHECK (quantidade > 0),
                                 id_referencia UUID,
                                 criado_em TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);