<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<a href="${pageContext.request.contextPath}/" class="back-button">
    <i class="fas fa-arrow-left"></i> Voltar para Home
</a>

<div class="row justify-content-center">
    <div class="col-lg-7">
        <div class="card p-4">
            <h3 class="mb-3">Cadastro de Cliente</h3>

            <c:if test="${not empty erro}">
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    ${erro}
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>
            <c:if test="${not empty sucesso}">
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    ${sucesso}
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/cadastro/cliente">
                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Nome <span class="text-danger">*</span></label>
                        <input type="text" name="nome" class="form-control" required>
                    </div>
                    <div class="col-md-6 mb-3">
                        <label class="form-label">CPF <span class="text-danger">*</span></label>
                        <input type="text" name="cpf" class="form-control" placeholder="00000000000" required>
                    </div>
                </div>
                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">E-mail <span class="text-danger">*</span></label>
                        <input type="email" name="email" class="form-control" required>
                    </div>
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Telefone</label>
                        <input type="text" name="telefone" class="form-control">
                    </div>
                </div>
                <div class="mb-3">
                    <label class="form-label">Cidade <span class="text-danger">*</span></label>
                    <input type="text" name="cidade" class="form-control" placeholder="Ex: Mossoró" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Senha <span class="text-danger">*</span></label>
                    <input type="password" name="senha" class="form-control" required>
                </div>
                <button type="submit" class="btn btn-primary">Cadastrar</button>
                <a href="${pageContext.request.contextPath}/login" class="btn btn-outline-secondary">Já tem conta? Entrar</a>
            </form>
        </div>
    </div>
</div>
<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
