INSERT INTO restaurante (nome) VALUES ('KI MASSA Burgers');

INSERT INTO produto (nome, preco, id_restaurante)
VALUES ('Hamburguer', 25.00, 1),
       ('Pizza', 50.00, 1);

INSERT INTO cliente (nome, telefone)
VALUES ('Beatriz', '119999999');

INSERT INTO entregador (nome, disponivel)
VALUES ('Carlos', true);

INSERT INTO pedido (id_cliente, id_entregador, total, status)
VALUES (1, 1, 0, 'CRIADO');

INSERT INTO item_pedido (id_pedido, id_produto, quantidade)
VALUES (1, 1, 2),
       (1, 2, 1);