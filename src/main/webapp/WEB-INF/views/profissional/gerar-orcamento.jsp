<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<a href="javascript:history.back()" class="back-button">
    <i class="fas fa-arrow-left"></i> Voltar
</a>

<div class="row justify-content-center">
    <div class="col-lg-8">
        <div class="card p-4">
            <h3 class="mb-3">Gerar Orçamento — Serviço #${servico.id}</h3>
            <p class="text-muted">${servico.descricao}</p>

            <form method="post" action="<c:url value='/orcamento/gerar'/>">
                <input type="hidden" name="servicoId" value="${servico.id}">

                <div class="mb-3">
                    <label class="form-label">Defeito Encontrado</label>
                    <textarea name="descricaoDefeito" class="form-control" rows="3"></textarea>
                </div>

                <div class="mb-3">
                    <label class="form-label">Serviços Necessários</label>
                    <textarea name="servicosNecessarios" class="form-control" rows="3"></textarea>
                </div>

                <div class="row">
                    <div class="col-md-4 mb-3">
                        <label class="form-label">Valor Total (R$)</label>
                        <input id="valorTotal" type="number" name="valorTotal" step="0.01" class="form-control" required>
                    </div>
                    <div class="col-md-4 mb-3">
                        <label class="form-label">Prazo (dias)</label>
                        <input type="number" name="prazoDias" class="form-control" required>
                    </div>
                </div>

                <div class="d-flex justify-content-between gap-2 flex-wrap">
                    <a href="javascript:history.back()" class="btn btn-outline-secondary">Voltar</a>
                    <button id="btn-confirmar-orcamento" type="submit" class="btn btn-success btn-lg px-4">
                        Confirmar orçamento
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
