<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h2 class="mb-1">Painel do Profissional</h2>
        <p class="text-muted mb-0">Veja os serviços atribuídos e os pedidos disponíveis.</p>
    </div>
</div>

<%-- Saldo --%>
<div class="row mb-4">
    <div class="col-md-6 mb-3 mb-md-0">
        <div class="card p-3 border-success">
            <div class="text-muted small mb-1">💰 Saldo disponível</div>
            <div class="fw-bold fs-5 text-success">
                <fmt:formatNumber value="${saldoLiberado}" type="currency" currencySymbol="R$ " maxFractionDigits="2" minFractionDigits="2"/>
            </div>
            <div class="text-muted" style="font-size:0.75rem">Pagamentos confirmados pelos clientes</div>
        </div>
    </div>
    <div class="col-md-6">
        <div class="card p-3 border-warning">
            <div class="text-muted small mb-1">⏳ Aguardando confirmação</div>
            <div class="fw-bold fs-5 text-warning">
                <fmt:formatNumber value="${saldoRetido}" type="currency" currencySymbol="R$ " maxFractionDigits="2" minFractionDigits="2"/>
            </div>
            <div class="text-muted" style="font-size:0.75rem">Serviços concluídos — cliente ainda não confirmou</div>
        </div>
    </div>
    <div class="col-md-6 mt-3">
        <div class="card p-3 border-info">
            <div class="text-muted small mb-1">⭐ Avaliação média</div>
            <div class="fw-bold fs-5 text-info">
                <fmt:formatNumber value="${mediaAvaliacoes}" type="number" minFractionDigits="1" maxFractionDigits="1"/> / 5.0
            </div>
            <div class="text-muted" style="font-size:0.75rem">${countAvaliacoes} avaliação(ões)</div>
        </div>
    </div>
</div>

<div class="row">
    <%-- Meus serviços --%>
    <div class="col-lg-6 mb-4">
        <div class="card p-4 h-100">
            <h5 class="mb-3">Meus serviços</h5>

            <c:if test="${empty meusServicos}">
                <p class="text-muted mb-0">Nenhum serviço atribuído.</p>
            </c:if>

            <c:forEach var="servico" items="${meusServicos}">
                <div class="border rounded p-3 mb-3 bg-white">
                    <div class="d-flex justify-content-between gap-3">
                        <div class="flex-grow-1">
                            <div class="fw-semibold">${servico.especialidade.nome}</div>
                            <div class="text-muted small">${servico.descricao}</div>

                            <%-- Cidade do cliente --%>
                            <c:if test="${not empty servico.cliente.cidade}">
                                <div class="small text-secondary mt-1">📍 ${servico.cliente.cidade}</div>
                            </c:if>

                            <%-- Detalhes do orçamento enviado --%>
                            <c:if test="${not empty servico.orcamento}">
                                <div class="mt-2 p-2 bg-light rounded border-start border-3 border-primary">
                                    <div class="small fw-semibold text-dark">Orçamento enviado</div>
                                    <c:if test="${not empty servico.orcamento.descricaoDefeito}">
                                        <div class="small"><strong>Defeito:</strong> ${servico.orcamento.descricaoDefeito}</div>
                                    </c:if>
                                    <c:if test="${not empty servico.orcamento.servicosNecessarios}">
                                        <div class="small"><strong>Serviços:</strong> ${servico.orcamento.servicosNecessarios}</div>
                                    </c:if>
                                    <div class="small">
                                        <strong>Valor:</strong>
                                        <fmt:formatNumber value="${servico.orcamento.valorTotal}" type="currency" currencySymbol="R$ " maxFractionDigits="2" minFractionDigits="2"/>
                                        &nbsp;·&nbsp;
                                        <strong>Prazo:</strong> ${servico.orcamento.prazoDias} dia(s)
                                    </div>
                                </div>
                            </c:if>

                            <div class="mt-2">
                                <span class="status-badge status-${servico.status}">${servico.status}</span>
                            </div>
                        </div>
                        <div class="text-end">
                            <c:if test="${servico.status == 'ACEITO' || servico.status == 'EM_ANALISE'}">
                                <a class="btn btn-outline-primary btn-sm"
                                   href="<c:url value='/orcamento/gerar'><c:param name='servicoId' value='${servico.id}'/></c:url>">
                                    Gerar orçamento
                                </a>
                            </c:if>
                            <c:if test="${servico.status == 'ORCAMENTO_APROVADO'}">
                                <form method="post" action="${pageContext.request.contextPath}/servico/concluir" class="mt-2">
                                    <input type="hidden" name="servicoId" value="${servico.id}">
                                    <button class="btn btn-success btn-sm">Marcar como concluído</button>
                                </form>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

    <%-- Serviços disponíveis --%>
    <div class="col-lg-6 mb-4">
        <div class="card p-4 h-100">
            <h5 class="mb-3">Serviços disponíveis</h5>

            <c:if test="${empty servicosDisponiveis}">
                <p class="text-muted mb-0">Nenhum serviço disponível agora.</p>
            </c:if>

            <c:forEach var="servico" items="${servicosDisponiveis}">
                <div class="border rounded p-3 mb-3 bg-white">
                    <div class="fw-semibold">${servico.especialidade.nome}</div>
                    <div class="text-muted small">${servico.descricao}</div>
                    <c:if test="${not empty servico.cliente.cidade}">
                        <div class="small text-secondary mt-1">📍 ${servico.cliente.cidade}</div>
                    </c:if>
                    <div class="mt-2 d-flex gap-2">
                        <form method="post" action="${pageContext.request.contextPath}/servico/aceitar">
                            <input type="hidden" name="servicoId" value="${servico.id}">
                            <button class="btn btn-primary btn-sm">Aceitar</button>
                        </form>
                        <form method="post" action="${pageContext.request.contextPath}/servico/recusar">
                            <input type="hidden" name="servicoId" value="${servico.id}">
                            <button class="btn btn-outline-danger btn-sm">Recusar</button>
                        </form>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</div>

<!-- Seção de Avaliações -->
<div class="card mt-4 p-4">
    <h5 class="mb-3">
        <i class="fas fa-star text-warning me-2"></i>Minhas Avaliações
    </h5>
    
    <c:if test="${empty avaliacoesProfissional}">
        <p class="text-muted mb-0">Nenhuma avaliação ainda. Continue oferecendo um bom atendimento!</p>
    </c:if>

    <c:forEach var="avaliacao" items="${avaliacoesProfissional}">
        <div class="border rounded p-3 mb-3 bg-light">
            <div class="d-flex justify-content-between align-items-start">
                <div class="flex-grow-1">
                    <!-- Nome do cliente -->
                    <div class="fw-semibold">${avaliacao.cliente.nome}</div>
                    
                    <!-- Estrelas -->
                    <div class="text-warning mb-2">
                        <c:forEach var="i" begin="1" end="${avaliacao.estrelas}">
                            <i class="fas fa-star"></i>
                        </c:forEach>
                        <c:forEach var="i" begin="${avaliacao.estrelas + 1}" end="5">
                            <i class="far fa-star"></i>
                        </c:forEach>
                        <small class="text-muted ms-2">${avaliacao.estrelas}/5</small>
                    </div>
                    
                    <!-- Comentário -->
                    <c:if test="${not empty avaliacao.comentario}">
                        <p class="mb-2 text-break">"${avaliacao.comentario}"</p>
                    </c:if>
                    
                    <!-- Data -->
                    <small class="text-muted">
                        <fmt:formatDate value="${avaliacao.dataAvaliacao}" pattern="dd/MM/yyyy 'às' HH:mm" />
                    </small>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
