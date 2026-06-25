CREATE DATABASE IF NOT EXISTS conecto_db
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE conecto_db;

CREATE TABLE clientes (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE profissionais (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    descricao TEXT,
    certificados TEXT,
    ferramentas TEXT,
    status_validacao ENUM('PENDENTE','APROVADO','REPROVADO') DEFAULT 'PENDENTE',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE especialidades (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE prof_especialidades (
    profissional_id BIGINT NOT NULL,
    especialidade_id BIGINT NOT NULL,
    PRIMARY KEY (profissional_id, especialidade_id),
    FOREIGN KEY (profissional_id) REFERENCES profissionais(id),
    FOREIGN KEY (especialidade_id) REFERENCES especialidades(id)
);

CREATE TABLE servicos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    cliente_id BIGINT NOT NULL,
    profissional_id BIGINT,
    especialidade_id BIGINT,
    descricao TEXT NOT NULL,
    status ENUM(
        'SOLICITADO','AGUARDANDO_PROFISSIONAL','ACEITO',
        'EM_ANALISE','ORCAMENTO_ENVIADO','ORCAMENTO_APROVADO',
        'EM_EXECUCAO','CONCLUIDO','PAGAMENTO_LIBERADO','CANCELADO'
    ) DEFAULT 'SOLICITADO',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    FOREIGN KEY (profissional_id) REFERENCES profissionais(id),
    FOREIGN KEY (especialidade_id) REFERENCES especialidades(id)
);

CREATE TABLE orcamentos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    servico_id BIGINT NOT NULL UNIQUE,
    descricao_def TEXT,
    servicos_nec TEXT,
    valor_total DECIMAL(10,2) NOT NULL,
    prazo_dias INT,
    status ENUM('PENDENTE','APROVADO','RECUSADO') DEFAULT 'PENDENTE',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (servico_id) REFERENCES servicos(id)
);

CREATE TABLE pagamentos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    servico_id BIGINT NOT NULL UNIQUE,
    valor DECIMAL(10,2) NOT NULL,
    status ENUM('RETIDO','LIBERADO','ESTORNADO') DEFAULT 'RETIDO',
    data_pagamento DATETIME DEFAULT CURRENT_TIMESTAMP,
    data_liberacao DATETIME,
    FOREIGN KEY (servico_id) REFERENCES servicos(id)
);

INSERT INTO especialidades (nome) VALUES
('Técnico de Informática'),
('Técnico de Celulares'),
('Eletricista'),
('Encanador'),
('Pedreiro'),
('Designer Gráfico'),
('Programador Web');
