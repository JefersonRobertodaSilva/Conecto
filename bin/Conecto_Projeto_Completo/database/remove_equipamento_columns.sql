-- Script para remover colunas relacionadas ao aluguel de equipamentos da tabela orcamentos
-- Faça backup antes de executar em produção.

ALTER TABLE orcamentos
  DROP COLUMN IF EXISTS equipamentos_aluguel,
  DROP COLUMN IF EXISTS desconto_equipamentos;
