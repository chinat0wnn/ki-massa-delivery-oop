CREATE TABLE pedido (
    id SERIAL PRIMARY KEY,
    id_cliente INT,
    id_entregador INT,
    total NUMERIC(10,2),
    status VARCHAR(50),

    FOREIGN KEY (id_cliente) REFERENCES cliente(id),
    FOREIGN KEY (id_entregador) REFERENCES entregador(id)
);