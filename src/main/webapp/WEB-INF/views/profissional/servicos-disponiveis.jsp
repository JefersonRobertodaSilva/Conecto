<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<a href="javascript:history.back()" class="back-button">
    <i class="fas fa-arrow-left"></i> Voltar
</a>

<h2 class="mb-4">Serviços Disponíveis</h2>

<c:if test="${empty servicosDisponiveis}">
    <div class="alert alert-info">
        <strong>Nenhum serviço disponível</strong> na sua especialidade no momento.
    </div>
</c:if>

<c:forEach var="servico" items="${servicosDisponiveis}">
    <div class="card p-4 mb-3">
        <div class="d-flex justify-content-between gap-3">
            <div class="flex-grow-1">
                <h5 class="mb-1">${servico.especialidade.nome}</h5>
                <p class="mb-2">${servico.descricao}</p>
                
                <c:if test="${servico.contadorRecusas > 0}">
                    <div class="mb-2">
                        <small class="badge bg-warning text-dark">
                            Recusado ${servico.contadorRecusas} vez(es)
                        </small>
                    </div>
                </c:if>
                
                <span class="status-badge status-${servico.status}">${servico.status}</span>
            </div>
            <div class="d-flex gap-2 align-items-start">
                <form method="post" action="${pageContext.request.contextPath}/servico/aceitar">
                    <input type="hidden" name="servicoId" value="${servico.id}">
                    <button type="submit" class="btn btn-primary btn-sm">Aceitar</button>
                </form>
                <form method="post" action="${pageContext.request.contextPath}/servico/recusar">
                    <input type="hidden" name="servicoId" value="${servico.id}">
                    <button type="submit" class="btn btn-outline-danger btn-sm">Recusar</button>
                </form>
            </div>
        </div>
    </div>
</c:forEach>
<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
