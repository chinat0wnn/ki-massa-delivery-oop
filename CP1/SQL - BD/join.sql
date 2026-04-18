SELECT p.id, c.nome AS cliente, pr.nome AS produto, ip.quantidade
FROM pedido p
JOIN cliente c ON p.id_cliente = c.id
JOIN item_pedido ip ON ip.id_pedido = p.id
JOIN produto pr ON pr.id = ip.id_produto;