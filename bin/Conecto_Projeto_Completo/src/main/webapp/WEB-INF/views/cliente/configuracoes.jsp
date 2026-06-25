<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<a href="javascript:history.back()" class="back-button">
    <i class="fas fa-arrow-left"></i> Voltar
</a>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h2 class="mb-1">Configurações do Perfil</h2>
        <p class="text-muted mb-0">Atualize suas informações pessoais</p>
    </div>
</div>

<c:if test="${not empty sucesso}">
    <div class="alert alert-success alert-dismissible fade show" role="alert">
        <i class="fas fa-check-circle"></i> ${sucesso}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
</c:if>

<c:if test="${not empty erro}">
    <div class="alert alert-danger alert-dismissible fade show" role="alert">
        <i class="fas fa-exclamation-circle"></i> ${erro}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
</c:if>

<div class="row">
    <div class="col-lg-8">
        <div class="card p-4">
            <form method="POST" action="${pageContext.request.contextPath}/cliente/configuracoes">
                <div class="mb-3">
                    <label class="form-label fw-semibold">Nome Completo <span class="text-danger">*</span></label>
                    <input type="text" name="nome" class="form-control form-control-lg" 
                           value="${cliente.nome}" required>
                </div>

                <div class="mb-3">
                    <label class="form-label fw-semibold">E-mail <span class="text-danger">*</span></label>
                    <input type="email" name="email" class="form-control form-control-lg" 
                           value="${cliente.email}" required>
                    <small class="text-muted">Seu e-mail é usado para login</small>
                </div>

                <div class="mb-3">
                    <label class="form-label fw-semibold">Telefone</label>
                    <input type="tel" name="telefone" class="form-control form-control-lg" 
                           placeholder="(00) 00000-0000" value="${cliente.telefone}">
                </div>

                <div class="mb-3">
                    <label class="form-label fw-semibold">Cidade <span class="text-danger">*</span></label>
                    <input type="text" name="cidade" class="form-control form-control-lg" 
                           placeholder="Ex: Mossoró" value="${cliente.cidade}" required>
                </div>

                <div class="row">
                    <div class="col-md-6">
                        <p class="text-muted small mb-3">
                            <i class="fas fa-shield-alt"></i> Seu CPF é: <strong>${cliente.cpf}</strong>
                        </p>
                    </div>
                    <div class="col-md-6">
                        <p class="text-muted small mb-3">
                            <i class="fas fa-calendar-alt"></i> Membro desde: <strong>
                                <c:choose>
                                    <c:when test="${cliente.createdAt != null}">
                                        ${cliente.createdAt.dayOfMonth}/${cliente.createdAt.monthValue}/${cliente.createdAt.year}
                                    </c:when>
                                    <c:otherwise>-</c:otherwise>
                                </c:choose>
                            </strong>
                        </p>
                    </div>
                </div>

                <div class="d-flex gap-3 mt-4">
                    <button type="submit" class="btn btn-primary btn-lg">
                        <i class="fas fa-save"></i> Salvar Alterações
                    </button>
                    <a href="${pageContext.request.contextPath}/cliente/dashboard" class="btn btn-outline-secondary btn-lg">
                        <i class="fas fa-times"></i> Cancelar
                    </a>
                </div>
            </form>
        </div>

        <div class="card p-4 mt-4 border-danger">
            <h5 class="mb-3 text-danger">
                <i class="fas fa-exclamation-triangle"></i> Zona de Perigo
            </h5>
            <p class="text-muted mb-3">
                Ações irreversíveis para sua conta. Proceda com cuidado.
            </p>
            <button class="btn btn-outline-danger" data-bs-toggle="modal" data-bs-target="#deleteAccountModal">
                <i class="fas fa-trash-alt"></i> Deletar Conta
            </button>
        </div>
    </div>

    <div class="col-lg-4">
        <div class="card p-4 bg-light">
            <div class="text-center mb-4">
                <div style="width: 100px; height: 100px; margin: 0 auto 20px; 
                           background: linear-gradient(135deg, #1f4e79, #2e75b6); 
                           border-radius: 50%; display: flex; align-items: center; 
                           justify-content: center; color: white; font-size: 48px; font-weight: 600;">
                    ${cliente.nome.charAt(0)}
                </div>
                <h5>${cliente.nome}</h5>
                <p class="text-muted mb-0">
                    <i class="fas fa-user-circle"></i> Cliente
                </p>
            </div>

            <hr>

            <div class="mb-3">
                <div class="small text-muted">Documento</div>
                <div class="fw-semibold">${cliente.cpf}</div>
            </div>

            <div class="mb-3">
                <div class="small text-muted">Cidade</div>
                <div class="fw-semibold">
                    <i class="fas fa-map-marker-alt"></i> ${cliente.cidade}
                </div>
            </div>

            <div>
                <div class="small text-muted">Contato</div>
                <div class="fw-semibold">
                    <a href="mailto:${cliente.email}" style="text-decoration: none; color: inherit;">
                        ${cliente.email}
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Modal de Deletar Conta -->
<div class="modal fade" id="deleteAccountModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header border-danger">
                <h5 class="modal-title text-danger">
                    <i class="fas fa-exclamation-circle"></i> Deletar Conta
                </h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body">
                <p class="mb-3">
                    <strong>Tem certeza que deseja deletar sua conta?</strong>
                </p>
                <p class="text-muted mb-3">
                    Esta ação é <strong>irreversível</strong>. Todos os seus dados, histórico de serviços e informações serão permanentemente deletados.
                </p>
                <div class="alert alert-warning">
                    <i class="fas fa-info-circle"></i> 
                    Após deletar sua conta, você não poderá mais acessar a plataforma com este e-mail.
                </div>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                <button type="button" class="btn btn-danger">Confirmar Deletar</button>
            </div>
        </div>
    </div>
</div>

</div>
<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
