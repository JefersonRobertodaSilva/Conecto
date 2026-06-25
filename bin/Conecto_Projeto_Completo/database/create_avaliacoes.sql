-- Script para adicionar sistema de avaliações

-- Criar tabela de avaliações
CREATE TABLE IF NOT EXISTS avaliacoes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    profissional_id BIGINT NOT NULL,
    servico_id BIGINT NOT NULL UNIQUE,
    estrelas INT NOT NULL CHECK (estrelas >= 1 AND estrelas <= 5),
    comentario LONGTEXT,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDENTE',
    data_criacao DATETIME NOT NULL,
    data_avaliacao DATETIME,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id) ON DELETE CASCADE,
    FOREIGN KEY (profissional_id) REFERENCES profissionais(id) ON DELETE CASCADE,
    FOREIGN KEY (servico_id) REFERENCES servicos(id) ON DELETE CASCADE,
    INDEX idx_profissional (profissional_id),
    INDEX idx_cliente (cliente_id),
    INDEX idx_servico (servico_id),
    INDEX idx_status (status)
);

-- Se quiser resetar e recriar do zero, descomente as linhas abaixo:
-- DROP TABLE IF EXISTS avaliacoes;
-- DROP TABLE IF EXISTS servico_profissionais_recusados;
-- DROP TABLE IF EXISTS pagamentos;
-- DROP TABLE IF EXISTS orcamentos;
-- DROP TABLE IF EXISTS servicos;
