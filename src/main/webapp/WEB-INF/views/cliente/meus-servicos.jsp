<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<a href="javascript:history.back()" class="back-button">
    <i class="fas fa-arrow-left"></i> Voltar
</a>

<h2 class="mb-4">Meus Serviços</h2>

<c:if test="${empty servicos}">
    <div class="card p-4">
        <p class="text-muted mb-0">Nenhum serviço encontrado.</p>
    </div>
</c:if>

<c:forEach var="servico" items="${servicos}">
    <div class="card p-4 mb-3">
        <div class="d-flex justify-content-between align-items-start gap-3">
            <div>
                <h5 class="mb-1">${servico.especialidade.nome}</h5>
                <p class="mb-2">${servico.descricao}</p>
                <span class="status-badge status-${servico.status}">${servico.status}</span>
            </div>

            <div class="text-end">
                <c:if test="${not empty servico.orcamento}">
                    <div class="fw-semibold mb-1">Orçamento: R$ ${servico.orcamento.valorTotal}</div>
                    <div class="text-muted">Prazo: ${servico.orcamento.prazoDias} dias</div>
                </c:if>
                <c:if test="${servico.status == 'CONCLUIDO'}">
                    <form method="post" action="${pageContext.request.contextPath}/pagamento/confirmar" class="mt-2">
                        <input type="hidden" name="servicoId" value="${servico.id}">
                        <button class="btn btn-primary btn-sm">Confirmar pagamento</button>
                    </form>
                </c:if>
            </div>
        </div>
    </div>
</c:forEach>
<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
