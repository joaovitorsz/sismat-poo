-- 1. Listar requisições com usuário
SELECT
    r.id_requisicao,
    u.nome AS usuario,
    u.setor,
    r.data_requisicao,
    r.status
FROM requisicao r
INNER JOIN usuario u ON u.id_usuario = r.id_usuario
ORDER BY r.id_requisicao;

-- 2. Total de requisições por status
SELECT
    status,
    COUNT(*) AS total_requisicoes
FROM requisicao
GROUP BY status
ORDER BY total_requisicoes DESC;

-- 3. Produtos mais solicitados
SELECT
    p.codigo,
    p.descricao,
    SUM(ir.quantidade) AS total_solicitado
FROM item_requisicao ir
INNER JOIN produto p ON p.id_produto = ir.id_produto
GROUP BY p.codigo, p.descricao
ORDER BY total_solicitado DESC;

-- 4. Requisições rejeitadas com motivo
SELECT
    r.id_requisicao,
    u.nome AS usuario,
    r.data_requisicao,
    r.motivo_rejeicao
FROM requisicao r
INNER JOIN usuario u ON u.id_usuario = r.id_usuario
WHERE r.status = 'REJEITADA'
ORDER BY r.data_requisicao;

-- 5. Produtos com menor estoque
SELECT
    codigo,
    descricao,
    unidade_medida,
    saldo_estoque
FROM produto
ORDER BY saldo_estoque ASC;
