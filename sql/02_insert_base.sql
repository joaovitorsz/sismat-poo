INSERT INTO usuario
(nome, setor, email, senha, perfil, status_registro, deletado, dt_criacao, dt_atualizacao)
VALUES
('Ana Administradora', 'Administração', 'ana@empresa.com', '123456', 'ADMINISTRADOR', 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
('João Sérgio Crepalli', 'TI', 'joao@empresa.com', '123456', 'USUARIO', 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
('Lucas Langaro', 'Compras', 'lucas@empresa.com', '123456', 'USUARIO', 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
('Carlos Estoquista', 'Almoxarifado', 'carlos@empresa.com', '123456', 'ESTOQUISTA', 'ATIVO', false, CURRENT_DATE, CURRENT_DATE);

INSERT INTO produto
(codigo, descricao, unidade_medida, saldo_estoque, status_registro, deletado, dt_criacao, dt_atualizacao)
VALUES
('MAT-001', 'Caderno universitário', 'UN', 50, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
('MAT-002', 'Caneta azul', 'UN', 200, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
('MAT-003', 'Papel sulfite A4', 'PACOTE', 80, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
('MAT-004', 'Grampeador', 'UN', 20, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
('MAT-005', 'Clips metálico', 'CAIXA', 60, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE);

INSERT INTO requisicao
(id_usuario, data_requisicao, status, motivo_rejeicao, status_registro, deletado, dt_criacao, dt_atualizacao)
VALUES
(2, CURRENT_DATE, 'PENDENTE', NULL, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
(3, CURRENT_DATE, 'APROVADA', NULL, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE);

INSERT INTO item_requisicao
(id_requisicao, id_produto, quantidade, status_registro, deletado, dt_criacao, dt_atualizacao)
VALUES
(1, 1, 5, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
(1, 2, 10, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE),
(2, 3, 2, 'ATIVO', false, CURRENT_DATE, CURRENT_DATE);
