CREATE TABLE item_pedido (
    id SERIAL PRIMARY KEY,
    id_pedido INT,
    id_produto INT,
    quantidade INT,

    FOREIGN KEY (id_pedido) REFERENCES pedido(id),
    FOREIGN KEY (id_produto) REFERENCES produto(id)
);