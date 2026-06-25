<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<a href="javascript:history.back()" class="back-button">
    <i class="fas fa-arrow-left"></i> Voltar
</a>

<div class="row justify-content-center">
    <div class="col-lg-8">
        <div class="card p-4">
            <h3 class="mb-3">Solicitar Serviço</h3>

            <form method="post" action="${pageContext.request.contextPath}/cliente/solicitar">
                <div class="mb-3">
                    <label class="form-label">Área / Especialidade</label>
                    <select name="especialidadeId" class="form-select" required>
                        <c:forEach var="esp" items="${especialidades}">
                            <option value="${esp.id}">${esp.nome}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="mb-3">
                    <label class="form-label">Descreva o problema</label>
                    <textarea name="descricao" class="form-control" rows="5" required></textarea>
                </div>

                <button type="submit" class="btn btn-primary">Enviar solicitação</button>
            </form>
        </div>
    </div>
</div>
<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
