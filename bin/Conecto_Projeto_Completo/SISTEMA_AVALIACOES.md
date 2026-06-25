# 🌟 Sistema de Avaliação de Técnicos - Documentação Completa

## 📋 Resumo das Alterações

Um novo sistema de avaliação de técnicos foi implementado permitindo clientes avaliarem o trabalho dos técnicos com até 5 estrelas após confirmar o pagamento. As avaliações são exibidas para futuros clientes e na dashboard do técnico.

---

## 📁 Arquivos Criados

### 1. Model (Entidade)
**Arquivo:** `src/main/java/br/uern/conecto/model/Avaliacao.java`
- Entidade JPA com relacionamento OneToOne com Servico
- Campos: cliente, profissional, servico, estrelas (1-5), comentario, status, dataCriacao, dataAvaliacao
- Validação de estrelas (1-5)

### 2. DAO (Acesso a Dados)
**Arquivo:** `src/main/java/br/uern/conecto/dao/AvaliacaoDAO.java`
- Métodos CRUD e buscas especializadas:
  - `findByServicoId(Long)` - Busca avaliação por ID do serviço
  - `findByProfissionalId(Long)` - Lista todas avaliações de um técnico
  - `findPendentesCliente(Long)` - Avaliações pendentes do cliente
  - `calcularMediaAvaliacoes(Long)` - Média de estrelas do técnico
  - `countAvaliacoes(Long)` - Contagem de avaliações

### 3. Servlet
**Arquivo:** `src/main/java/br/uern/conecto/servlet/pagamento/AvaliarServlet.java`
- Endpoint: POST `/avaliacao`
- Processa formulário de avaliação
- Valida se cliente é proprietário do serviço
- Cria ou atualiza avaliação com status AVALIADO

### 4. Enumeração
**Arquivo:** `src/main/java/br/uern/conecto/util/StatusAvaliacao.java`
- `PENDENTE` - Avaliação ainda não realizada
- `AVALIADO` - Avaliação já foi realizada

---

## 🗄️ Alterações no Banco de Dados

### Script SQL
**Arquivo:** `database/create_avaliacoes.sql`

Execute este script para criar a tabela:

```sql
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
```

**Passos para executar:**
1. Abra seu cliente MySQL (phpMyAdmin, MySQL Workbench, etc.)
2. Selecione o banco de dados `conecto2`
3. Execute o SQL acima

---

## 🔄 Alterações em Arquivos Existentes

### 1. Configuration
**Arquivo:** `src/main/resources/META-INF/persistence.xml`
- Adicionada linha: `<class>br.uern.conecto.model.Avaliacao</class>`

### 2. Servlet: Confirmar Pagamento
**Arquivo:** `src/main/java/br/uern/conecto/servlet/pagamento/ConfirmarPagamentoServlet.java`
- Agora cria uma avaliação PENDENTE quando cliente confirma o pagamento
- Inicia transação Hibernate para integridade dos dados

### 3. Servlet: Dashboard Cliente
**Arquivo:** `src/main/java/br/uern/conecto/servlet/cliente/ClienteDashboardServlet.java`
- Carrega avaliações de todos os técnicos
- Prepara mapa `servicoAvaliacoesTecnico` com histórico de avaliações por profissional

### 4. Servlet: Dashboard Profissional
**Arquivo:** `src/main/java/br/uern/conecto/servlet/profissional/ProfissionalDashboardServlet.java`
- Carrega suas avaliações recebidas
- Calcula média de avaliações
- Conta total de avaliações

### 5. View: Dashboard Cliente
**Arquivo:** `src/main/webapp/WEB-INF/views/cliente/dashboard.jsp`
- Novo botão "Avaliar técnico" quando status é PAGAMENTO_LIBERADO
- Modal Bootstrap com:
  - Seletor de estrelas interativo (1-5)
  - Campo de comentário opcional
  - Exibição de avaliações anteriores do técnico
  - JavaScript para interatividade das estrelas

### 6. View: Dashboard Profissional
**Arquivo:** `src/main/webapp/WEB-INF/views/profissional/dashboard.jsp`
- Nova métrica de avaliação (média e contagem)
- Nova seção "Minhas Avaliações" mostrando:
  - Nome do cliente
  - Estrelas (1-5)
  - Comentário (se houver)
  - Data da avaliação

---

## 🔁 Fluxo de Funcionamento

### Fluxo do Cliente

```
1. Cliente vê serviço concluído com status CONCLUIDO
   ↓
2. Clica em "Confirmar pagamento"
   ↓
3. Sistema cria avaliação PENDENTE automaticamente
   ↓
4. Dashboard exibe botão "Avaliar técnico" (status PAGAMENTO_LIBERADO)
   ↓
5. Cliente clica no botão → Abre modal
   ↓
6. Seleciona 1-5 estrelas e pode adicionar comentário
   ↓
7. Envia formulário
   ↓
8. AvaliarServlet processa (valida, atualiza status para AVALIADO)
   ↓
9. Redirect para dashboard com mensagem de sucesso
```

### Fluxo do Técnico

```
1. Técnico vê sua dashboard
   ↓
2. Nova métrica mostra: "Avaliação média: X/5.0 (Y avaliações)"
   ↓
3. Seção "Minhas Avaliações" mostra todas as avaliações recebidas:
   - Nome do cliente que avaliou
   - Estrelas visualmente (⭐⭐⭐⭐⭐)
   - Comentário da avaliação
   - Data da avaliação
```

---

## 🚀 Como Usar

### Para Compilar/Deploy

1. Abra o terminal no diretório do projeto
2. Execute: `mvn clean install`
3. Deploy no Tomcat (se necessário)
4. Execute o SQL em `database/create_avaliacoes.sql`

### Testando Manualmente

1. **Cliente confirma pagamento:**
   - Faça login como cliente
   - Vá para um serviço com status CONCLUIDO
   - Clique em "Confirmar pagamento"
   - Deve ver mensagem de sucesso

2. **Cliente avalia técnico:**
   - Mesmo cliente vê seu serviço com novo status PAGAMENTO_LIBERADO
   - Clique em "Avaliar técnico"
   - Modal abre mostrando avaliações anteriores do técnico
   - Selecione 1-5 estrelas
   - Escreva comentário opcional
   - Clique em "Enviar Avaliação"
   - Vê mensagem de sucesso

3. **Técnico vê suas avaliações:**
   - Faça login como técnico
   - Dashboard mostra:
     - Métrica de avaliação média
     - Seção "Minhas Avaliações" com todos os feedbacks

---

## 📊 Estrutura de Dados

### Tabela: avaliacoes

| Campo | Tipo | Descrição |
|-------|------|-----------|
| id | BIGINT | PK, auto-increment |
| cliente_id | BIGINT | FK para clientes |
| profissional_id | BIGINT | FK para profissionais |
| servico_id | BIGINT | FK para servicos (unique) |
| estrelas | INT | 1-5 (com check constraint) |
| comentario | LONGTEXT | Opcional |
| status | VARCHAR(50) | PENDENTE ou AVALIADO |
| data_criacao | DATETIME | Quando foi criada |
| data_avaliacao | DATETIME | Quando foi avaliada |

### Índices para Performance
- `idx_profissional` - Rápido buscar avaliações de um técnico
- `idx_cliente` - Rápido buscar avaliações pendentes de um cliente
- `idx_servico` - Rápido verificar se serviço já foi avaliado
- `idx_status` - Rápido filtrar por PENDENTE/AVALIADO

---

## 🔐 Validações de Segurança

1. **Autenticação:** Apenas clientes logados podem avaliar
2. **Autorização:** Cliente só pode avaliar seus próprios serviços
3. **Validação de Estrelas:** Deve estar entre 1 e 5
4. **Integridade:** Uma avaliação por serviço (chave única)
5. **Transações:** Operações são transacionais (rollback em caso de erro)

---

## 📝 Exemplo de Uso (JavaScript)

O modal já inclui JavaScript interativo para as estrelas:

```javascript
// Usuário clica na estrela
stars.addEventListener('click', function() {
    const value = this.getAttribute('data-value'); // 1-5
    rating.value = value;
    // Colorir estrelas em amarelo
    stars.forEach((s, index) => {
        s.style.color = index < value ? '#FFC107' : '#ddd';
    });
});
```

---

## 🐛 Troubleshooting

### Erro: "Table 'avaliacoes' doesn't exist"
- Execute o SQL em `database/create_avaliacoes.sql`

### Modal não abre
- Certifique-se de que Bootstrap está carregado no header.jsp
- Verifique if data-bs-toggle="modal" está presente

### Avaliação não salva
- Verifique se o cliente está autenticado (check session)
- Verifique console do navegador para erros JavaScript
- Verifique logs do servidor

### Média mostra 0 quando deveria mostrar valor
- Avaliações devem ter status AVALIADO (não PENDENTE)
- Verifique banco de dados

---

## 🔄 Fluxo Técnico Completo

```
Cliente confirma pagamento
     ↓
ConfirmarPagamentoServlet.doPost()
     ↓
1. Confirma pagamento (PagamentoDAO)
2. Busca servico pelo ID
3. Cria Avaliacao com status=PENDENTE
4. Salva no banco (AvaliacaoDAO.save())
5. Redireciona para /cliente/dashboard
     ↓
ClienteDashboardServlet.doGet()
     ↓
1. Busca serviços do cliente
2. Para cada serviço, busca avaliações do profissional
3. Monta mapa servicoAvaliacoesTecnico
4. Forward para JSP
     ↓
Dashboard JSP renderiza
     ↓
1. Se status=PAGAMENTO_LIBERADO → mostra botão "Avaliar técnico"
2. Clique abre modal com:
   - Seletor de estrelas
   - Campo de comentário
   - Avaliações anteriores do técnico
     ↓
Cliente avalia (POST /avaliacao)
     ↓
AvaliarServlet.doPost()
     ↓
1. Valida autenticação e autorização
2. Valida estrelas (1-5)
3. Busca ou cria Avaliacao
4. Atualiza status para AVALIADO
5. Salva no banco
6. Redireciona com mensagem de sucesso
     ↓
ProfissionalDashboardServlet.doGet()
     ↓
1. Busca avaliações do profissional
2. Calcula média
3. Conta total
4. Forward para JSP
     ↓
Dashboard Profissional renderiza
     ↓
1. Mostra métrica "⭐ X/5.0 (Y avaliações)"
2. Exibe seção "Minhas Avaliações" com feedback de clientes
```

---

## 📞 Suporte

Para dúvidas ou problemas:
1. Verifique os logs da aplicação
2. Verifique o console do navegador (F12)
3. Verifique o banco de dados com: `SELECT * FROM avaliacoes`

---

**Desenvolvido em:** 2026-06-21
**Status:** Implementação Completa ✅
