DROP TABLE IF EXISTS movimentacao_estoque;
DROP TABLE IF EXISTS item_requisicao;
DROP TABLE IF EXISTS requisicao;
DROP TABLE IF EXISTS produto;
DROP TABLE IF EXISTS usuario;

CREATE TABLE usuario (
    id_usuario SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    setor VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    perfil VARCHAR(30) NOT NULL,
    status_registro VARCHAR(20) NOT NULL,
    deletado BOOLEAN NOT NULL DEFAULT FALSE,
    dt_criacao DATE NOT NULL,
    dt_atualizacao DATE NOT NULL
);

CREATE TABLE produto (
    id_produto SERIAL PRIMARY KEY,
    codigo VARCHAR(30) NOT NULL UNIQUE,
    descricao VARCHAR(150) NOT NULL,
    unidade_medida VARCHAR(30) NOT NULL,
    saldo_estoque INTEGER NOT NULL CHECK (saldo_estoque >= 0),
    status_registro VARCHAR(20) NOT NULL,
    deletado BOOLEAN NOT NULL DEFAULT FALSE,
    dt_criacao DATE NOT NULL,
    dt_atualizacao DATE NOT NULL
);

CREATE TABLE requisicao (
    id_requisicao SERIAL PRIMARY KEY,
    id_usuario INTEGER NOT NULL,
    data_requisicao DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    motivo_rejeicao VARCHAR(255),
    status_registro VARCHAR(20) NOT NULL,
    deletado BOOLEAN NOT NULL DEFAULT FALSE,
    dt_criacao DATE NOT NULL,
    dt_atualizacao DATE NOT NULL,
    CONSTRAINT fk_requisicao_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario)
);

CREATE TABLE item_requisicao (
    id_item SERIAL PRIMARY KEY,
    id_requisicao INTEGER NOT NULL,
    id_produto INTEGER NOT NULL,
    quantidade INTEGER NOT NULL CHECK (quantidade > 0),
    status_registro VARCHAR(20) NOT NULL,
    deletado BOOLEAN NOT NULL DEFAULT FALSE,
    dt_criacao DATE NOT NULL,
    dt_atualizacao DATE NOT NULL,
    CONSTRAINT fk_item_requisicao
        FOREIGN KEY (id_requisicao)
        REFERENCES requisicao(id_requisicao),
    CONSTRAINT fk_item_produto
        FOREIGN KEY (id_produto)
        REFERENCES produto(id_produto)
);

CREATE TABLE movimentacao_estoque (
    id_movimentacao SERIAL PRIMARY KEY,
    id_produto INTEGER NOT NULL,
    tipo_movimentacao VARCHAR(30) NOT NULL,
    quantidade INTEGER NOT NULL CHECK (quantidade > 0),
    data_movimentacao DATE NOT NULL,
    status_registro VARCHAR(20) NOT NULL,
    deletado BOOLEAN NOT NULL DEFAULT FALSE,
    dt_criacao DATE NOT NULL,
    dt_atualizacao DATE NOT NULL,
    CONSTRAINT fk_movimentacao_produto
        FOREIGN KEY (id_produto)
        REFERENCES produto(id_produto)
);
