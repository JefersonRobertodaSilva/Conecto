<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<a href="${pageContext.request.contextPath}/" class="back-button">
    <i class="fas fa-arrow-left"></i> Voltar para Home
</a>

<div class="row justify-content-center">
    <div class="col-lg-5">
        <div class="card p-4">
            <h3 class="mb-3">Entrar</h3>

            <c:if test="${not empty erro}">
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    ${erro}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/login">
                <div class="mb-3">
                    <label class="form-label">Tipo de Usuário</label>
                    <select name="tipo" class="form-select" required>
                        <option value="">Selecione...</option>
                        <option value="cliente">Cliente</option>
                        <option value="profissional">Profissional</option>
                    </select>
                </div>

                <div class="mb-3">
                    <label class="form-label">E-mail</label>
                    <input type="email" name="email" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Senha</label>
                    <input type="password" name="senha" class="form-control" required>
                </div>

                <button type="submit" class="btn btn-primary w-100">Entrar</button>
            </form>

            <hr>

            <p class="text-center text-muted mb-3">Não tem conta?</p>
            <div class="d-flex gap-2">
                <a href="${pageContext.request.contextPath}/cadastro/cliente" class="btn btn-outline-primary btn-sm flex-grow-1">Cadastro Cliente</a>
                <a href="${pageContext.request.contextPath}/cadastro/profissional" class="btn btn-outline-primary btn-sm flex-grow-1">Cadastro Profissional</a>
            </div>
        </div>
    </div>
</div>
<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
