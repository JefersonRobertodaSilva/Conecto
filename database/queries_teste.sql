-- =============================================================
-- Conecto - Script SQL para Testes
-- =============================================================

-- 1. LISTAR TODOS OS CLIENTES CADASTRADOS
SELECT * FROM clientes;

-- 2. LISTAR TODOS OS PROFISSIONAIS CADASTRADOS
SELECT * FROM profissionais;

-- 3. LISTAR TODAS AS ESPECIALIDADES
SELECT * FROM especialidades;

-- 4. BUSCAR CLIENTE POR EMAIL
SELECT * FROM clientes WHERE email = 'cliente@example.com';

-- 5. BUSCAR PROFISSIONAL POR EMAIL
SELECT * FROM profissionais WHERE email = 'profissional@example.com';

-- 6. LISTAR ESPECIALIDADES DE UM PROFISSIONAL
SELECT e.* FROM especialidades e
JOIN prof_especialidades pe ON e.id = pe.especialidade_id
WHERE pe.profissional_id = 1; -- Ajuste o ID do profissional

-- 7. CONTAR REGISTROS
SELECT 
    (SELECT COUNT(*) FROM clientes) as total_clientes,
    (SELECT COUNT(*) FROM profissionais) as total_profissionais,
    (SELECT COUNT(*) FROM especialidades) as total_especialidades;

-- 8. DELETAR DADOS PARA TESTE LIMPO (USE COM CUIDADO!)
-- DELETE FROM clientes;
-- DELETE FROM profissionais;
-- DELETE FROM especialidades;

-- 9. LISTAR ESTRUTURA DA TABELA
DESCRIBE clientes;
DESCRIBE profissionais;
DESCRIBE especialidades;
DESCRIBE prof_especialidades;

-- 10. VERIFICAR INTEGRIDADE DAS CHAVES ESTRANGEIRAS
SELECT * FROM prof_especialidades;
