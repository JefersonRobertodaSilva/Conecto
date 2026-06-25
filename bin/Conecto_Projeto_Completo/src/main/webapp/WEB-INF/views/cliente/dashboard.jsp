<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h2 class="mb-1">Painel do Cliente</h2>
        <p class="text-muted mb-0">Acompanhe seus serviços e orçamentos.</p>
    </div>
    <a href="${pageContext.request.contextPath}/cliente/solicitar" class="btn btn-primary">
        <i class="fas fa-plus-circle me-2"></i>Solicitar novo serviço
    </a>
</div>

<%-- Alertas --%>
<c:if test="${not empty sucesso}">
    <div class="alert alert-success alert-dismissible fade show" role="alert">
        <i class="fas fa-check-circle me-2"></i>${sucesso}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
</c:if>
<c:if test="${not empty erro}">
    <div class="alert alert-danger alert-dismissible fade show" role="alert">
        <i class="fas fa-exclamation-circle me-2"></i>${erro}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
</c:if>

<%-- Contadores --%>
<c:set var="emAndamento" value="0" />
<c:set var="concluidos" value="0" />
<c:set var="cancelados" value="0" />
<c:forEach var="s" items="${servicosRecentes}">
    <c:if test="${s.status == 'CANCELADO'}">
        <c:set var="cancelados" value="${cancelados + 1}" />
    </c:if>
    <c:if test="${s.status == 'CONCLUIDO' || s.status == 'PAGAMENTO_LIBERADO'}">
        <c:set var="concluidos" value="${concluidos + 1}" />
    </c:if>
    <c:if test="${s.status != 'CONCLUIDO' && s.status != 'CANCELADO' && s.status != 'PAGAMENTO_LIBERADO'}">
        <c:set var="emAndamento" value="${emAndamento + 1}" />
    </c:if>
</c:forEach>

<%-- Cards de métricas --%>
<div class="row mb-4">
    <div class="col-md-3 mb-3 mb-md-0">
        <div class="card p-3 border-primary">
            <div class="text-muted small mb-1">📋 Total de serviços</div>
            <div class="fw-bold fs-5 text-primary">${servicosRecentes.size()}</div>
            <div class="text-muted" style="font-size:0.75rem">Todos os pedidos realizados</div>
        </div>
    </div>
    <div class="col-md-3 mb-3 mb-md-0">
        <div class="card p-3 border-warning">
            <div class="text-muted small mb-1">⏳ Em andamento</div>
            <div class="fw-bold fs-5 text-warning">${emAndamento}</div>
            <div class="text-muted" style="font-size:0.75rem">Aguardando conclusão</div>
        </div>
    </div>
    <div class="col-md-3 mb-3 mb-md-0">
        <div class="card p-3 border-success">
            <div class="text-muted small mb-1">✅ Concluídos</div>
            <div class="fw-bold fs-5 text-success">${concluidos}</div>
            <div class="text-muted" style="font-size:0.75rem">Serviços finalizados</div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card p-3 border-danger">
            <div class="text-muted small mb-1">❌ Cancelados</div>
            <div class="fw-bold fs-5 text-danger">${cancelados}</div>
            <div class="text-muted" style="font-size:0.75rem">Pedidos encerrados</div>
        </div>
    </div>
</div>

<div class="row">

    <%-- Coluna: Pendentes --%>
    <div class="col-lg-6 mb-4">
        <div class="card p-4 h-100">
            <h5 class="mb-3">Pendentes</h5>

            <c:set var="temPendentes" value="false" />
            <c:forEach var="servico" items="${servicosRecentes}">
                <c:if test="${servico.status != 'CANCELADO' && servico.status != 'PAGAMENTO_LIBERADO'}">
                    <c:set var="temPendentes" value="true" />
                </c:if>
            </c:forEach>

            <c:if test="${!temPendentes}">
                <p class="text-muted mb-0">Nenhum serviço pendente.</p>
            </c:if>

            <c:forEach var="servico" items="${servicosRecentes}">
                <c:if test="${servico.status != 'CANCELADO' && servico.status != 'PAGAMENTO_LIBERADO'}">
                    <div class="border rounded p-3 mb-3 bg-white">
                        <div class="d-flex justify-content-between align-items-start gap-3">
                            <div class="flex-grow-1">

                                <%-- Título e status --%>
                                <div class="d-flex align-items-center gap-2 mb-1">
                                    <div class="fw-semibold">${servico.especialidade.nome}</div>
                                    <span class="status-badge status-${servico.status}">${servico.status}</span>
                                </div>

                                <%-- Descrição --%>
                                <div class="text-muted small">${servico.descricao}</div>

                                <%-- Profissional atribuído --%>
                                <c:if test="${not empty servico.profissional}">
                                    <div class="small text-success mt-1">
                                        <i class="fas fa-user-check me-1"></i><strong>${servico.profissional.nome}</strong>
                                        <c:if test="${not empty servico.profissional.cidade}">
                                            &nbsp;·&nbsp;<i class="fas fa-map-marker-alt"></i> ${servico.profissional.cidade}
                                        </c:if>
                                    </div>
                                    <div class="small mt-1">
                                        <c:choose>
                                            <c:when test="${not empty quantidadeAvaliacoesPorProfissional[servico.profissional.id] && quantidadeAvaliacoesPorProfissional[servico.profissional.id] > 0}">
                                                <span class="text-warning">
                                                    <i class="fas fa-star me-1"></i>
                                                    <fmt:formatNumber value="${mediaAvaliacoesPorProfissional[servico.profissional.id]}" minFractionDigits="1" maxFractionDigits="1" />
                                                    /5
                                                </span>
                                                · ${quantidadeAvaliacoesPorProfissional[servico.profissional.id]} avaliação<c:if test="${quantidadeAvaliacoesPorProfissional[servico.profissional.id] > 1}">ões</c:if>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">Técnico sem avaliações ainda.</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </c:if>

                                <%-- Orçamento --%>
                                <c:if test="${not empty servico.orcamento}">
                                    <div class="mt-2 p-2 bg-light rounded border-start border-3 border-primary">
                                        <div class="small fw-semibold text-dark">Orçamento recebido</div>
                                        <c:if test="${not empty servico.orcamento.descricaoDefeito}">
                                            <div class="small"><strong>Problema:</strong> ${servico.orcamento.descricaoDefeito}</div>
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

                                <%-- Aviso de recusas --%>
                                <c:if test="${servico.contadorRecusas > 0}">
                                    <div class="mt-2">
                                        <small class="badge bg-warning text-dark">
                                            <i class="fas fa-exclamation-triangle me-1"></i>Recusas: ${servico.contadorRecusas}
                                        </small>
                                    </div>
                                </c:if>
                            </div>

                            <%-- Ações --%>
                            <div class="text-end" style="min-width: 150px;">

                                <c:if test="${servico.status == 'AGUARDANDO_PROFISSIONAL'}">
                                    <form method="post" action="${pageContext.request.contextPath}/servico/excluir">
                                        <input type="hidden" name="servicoId" value="${servico.id}">
                                        <button type="submit" class="btn btn-outline-danger btn-sm"
                                                onclick="return confirm('Excluir este pedido?')">
                                            <i class="fas fa-trash-alt me-1"></i>Excluir
                                        </button>
                                    </form>
                                </c:if>

                                <c:if test="${servico.status == 'ORCAMENTO_ENVIADO'}">
                                    <div class="d-grid gap-2">
                                        <form method="post" action="${pageContext.request.contextPath}/orcamento/aprovar">
                                            <input type="hidden" name="servicoId" value="${servico.id}">
                                            <button type="submit" class="btn btn-success btn-sm w-100">
                                                <i class="fas fa-check-circle me-1"></i>Aprovar
                                            </button>
                                        </form>
                                        <form method="post" action="${pageContext.request.contextPath}/orcamento/recusar">
                                            <input type="hidden" name="servicoId" value="${servico.id}">
                                            <input type="hidden" name="acao" value="novo">
                                            <button type="submit" class="btn btn-warning btn-sm w-100">
                                                <i class="fas fa-file-invoice-dollar me-1"></i>Novo orçamento
                                            </button>
                                        </form>
                                        <form method="post" action="${pageContext.request.contextPath}/orcamento/recusar">
                                            <input type="hidden" name="servicoId" value="${servico.id}">
                                            <input type="hidden" name="acao" value="cancelar">
                                            <button type="submit" class="btn btn-danger btn-sm w-100">
                                                <i class="fas fa-times-circle me-1"></i>Cancelar
                                            </button>
                                        </form>
                                    </div>
                                </c:if>

                                <c:if test="${servico.status == 'CONCLUIDO'}">
                                    <form method="post" action="${pageContext.request.contextPath}/pagamento/confirmar">
                                        <input type="hidden" name="servicoId" value="${servico.id}">
                                        <button type="submit" class="btn btn-primary btn-sm w-100">
                                            <i class="fas fa-credit-card me-1"></i>Confirmar pagamento
                                        </button>
                                    </form>
                                </c:if>
                            </div>
                        </div>
                    </div>
                </c:if>
            </c:forEach>
        </div>
    </div>

    <%-- Coluna: Histórico --%>
    <div class="col-lg-6 mb-4">
        <div class="card p-4 h-100">
            <h5 class="mb-3">Histórico</h5>

            <c:set var="temHistorico" value="false" />
            <c:forEach var="servico" items="${servicosRecentes}">
                <c:if test="${servico.status == 'PAGAMENTO_LIBERADO' || servico.status == 'CANCELADO'}">
                    <c:set var="temHistorico" value="true" />
                </c:if>
            </c:forEach>

            <c:if test="${!temHistorico}">
                <p class="text-muted mb-0">Nenhum serviço concluído ou cancelado.</p>
            </c:if>

            <c:forEach var="servico" items="${servicosRecentes}">
                <c:if test="${servico.status == 'PAGAMENTO_LIBERADO' || servico.status == 'CANCELADO'}">
                    <div class="border rounded p-3 mb-3 bg-white">
                        <div class="d-flex justify-content-between align-items-start gap-3">
                            <div class="flex-grow-1">
                                <div class="fw-semibold">${servico.especialidade.nome}</div>
                                <div class="text-muted small">${servico.descricao}</div>
                                <c:if test="${not empty servico.profissional}">
                                    <div class="small text-secondary mt-1">
                                        <i class="fas fa-user me-1"></i>${servico.profissional.nome}
                                    </div>
                                    <div class="small mt-1">
                                        <c:choose>
                                            <c:when test="${not empty quantidadeAvaliacoesPorProfissional[servico.profissional.id] && quantidadeAvaliacoesPorProfissional[servico.profissional.id] > 0}">
                                                <span class="text-warning">
                                                    <i class="fas fa-star me-1"></i>
                                                    <fmt:formatNumber value="${mediaAvaliacoesPorProfissional[servico.profissional.id]}" minFractionDigits="1" maxFractionDigits="1" />
                                                    /5
                                                </span>
                                                · ${quantidadeAvaliacoesPorProfissional[servico.profissional.id]} avaliação<c:if test="${quantidadeAvaliacoesPorProfissional[servico.profissional.id] > 1}">ões</c:if>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">Técnico sem avaliações ainda.</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </c:if>
                                <c:if test="${not empty servico.orcamento}">
                                    <div class="small text-muted mt-1">
                                        <strong>Valor:</strong>
                                        <fmt:formatNumber value="${servico.orcamento.valorTotal}" type="currency" currencySymbol="R$ " maxFractionDigits="2" minFractionDigits="2"/>
                                        &nbsp;·&nbsp;
                                        <strong>Prazo:</strong> ${servico.orcamento.prazoDias} dia(s)
                                    </div>
                                </c:if>
                            </div>
                            <div class="text-end" style="min-width: 120px;">
                                <span class="status-badge status-${servico.status}">${servico.status}</span>

                                <c:if test="${servico.status == 'PAGAMENTO_LIBERADO'}">
                                    <c:set var="avaliacaoServico" value="${avaliacaoPorServico[servico.id]}" />
                                    <c:choose>
                                        <c:when test="${avaliacaoServico != null && avaliacaoServico.status == 'AVALIADO'}">
                                            <div class="mt-2">
                                                <small class="text-success fw-semibold">
                                                    <i class="fas fa-check-circle me-1"></i>Avaliado
                                                </small>
                                                <div>
                                                    <c:forEach var="i" begin="1" end="${avaliacaoServico.estrelas}">
                                                        <i class="fas fa-star" style="color:#FFC107;font-size:0.8rem;"></i>
                                                    </c:forEach>
                                                    <c:forEach var="i" begin="${avaliacaoServico.estrelas + 1}" end="5">
                                                        <i class="far fa-star" style="color:#ddd;font-size:0.8rem;"></i>
                                                    </c:forEach>
                                                </div>
                                            </div>
                                        </c:when>
                                        <c:otherwise>
                                            <div class="mt-2">
                                                <button type="button" class="btn btn-info btn-sm w-100"
                                                        data-bs-toggle="modal"
                                                        data-bs-target="#avaliacaoModal${servico.id}">
                                                    <i class="fas fa-star me-1"></i>Avaliar técnico
                                                </button>
                                            </div>
                                        </c:otherwise>
                                    </c:choose>
                                </c:if>
                            </div>
                        </div>
                    </div>
                </c:if>
            </c:forEach>
        </div>
    </div>

</div>

<%-- =====================================================
     MODAIS DE AVALIAÇÃO — fora das colunas, no fim do body
     Gerado para TODOS os serviços com PAGAMENTO_LIBERADO
     sem avaliação ainda, independente de qual coluna exibe
     ===================================================== --%>
<c:forEach var="servico" items="${servicosRecentes}">
    <c:if test="${servico.status == 'PAGAMENTO_LIBERADO'}">
        <c:set var="avaliacaoServico" value="${avaliacaoPorServico[servico.id]}" />
        <c:if test="${avaliacaoServico == null || avaliacaoServico.status != 'AVALIADO'}">

            <div class="modal fade" id="avaliacaoModal${servico.id}" tabindex="-1" aria-labelledby="avaliacaoModalLabel${servico.id}" aria-hidden="true">
                <div class="modal-dialog">
                    <div class="modal-content">
                        <div class="modal-header">
                            <h5 class="modal-title" id="avaliacaoModalLabel${servico.id}">
                                <i class="fas fa-star me-2 text-warning"></i>Avaliar ${servico.profissional.nome}
                            </h5>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fechar"></button>
                        </div>
                        <form method="post" action="${pageContext.request.contextPath}/avaliacao" id="avaliacaoForm${servico.id}">
                            <div class="modal-body">

                                <div id="alertaAvaliacao${servico.id}" class="alert alert-danger mb-3" style="display:none;"></div>

                                <input type="hidden" name="servico_id" value="${servico.id}">

                                <div class="mb-4 text-center">
                                    <label class="form-label d-block fw-semibold mb-2">
                                        Avaliação (1–5 estrelas) <span class="text-danger">*</span>
                                    </label>
                                    <input type="hidden" id="rating${servico.id}" name="estrelas" value="0">
                                    <div class="rating-container-${servico.id}" style="font-size:2.5rem; display:inline-block;">
                                        <c:forEach var="i" begin="1" end="5">
                                            <span class="star-btn"
                                                  data-servico="${servico.id}"
                                                  data-value="${i}"
                                                  style="cursor:pointer; color:#ddd; transition:color 0.15s;">&#9733;</span>
                                        </c:forEach>
                                    </div>
                                    <div class="text-muted small mt-1">Clique nas estrelas para avaliar</div>
                                </div>

                                <div class="mb-3">
                                    <label for="comentario${servico.id}" class="form-label">Comentário (opcional)</label>
                                    <textarea class="form-control" id="comentario${servico.id}" name="comentario"
                                              rows="3" placeholder="Deixe seus comentários sobre o atendimento..."></textarea>
                                </div>

                                <c:if test="${not empty servicoAvaliacoesTecnico[servico.profissional.id]}">
                                    <div class="alert alert-light mt-2 p-2">
                                        <small class="fw-semibold">Avaliações anteriores de ${servico.profissional.nome}:</small>
                                        <c:forEach var="av" items="${servicoAvaliacoesTecnico[servico.profissional.id]}">
                                            <div class="mt-1 border-top pt-1">
                                                <c:forEach var="i" begin="1" end="${av.estrelas}">
                                                    <i class="fas fa-star text-warning" style="font-size:0.8rem;"></i>
                                                </c:forEach>
                                                <c:forEach var="i" begin="${av.estrelas + 1}" end="5">
                                                    <i class="far fa-star text-muted" style="font-size:0.8rem;"></i>
                                                </c:forEach>
                                                <c:if test="${not empty av.comentario}">
                                                    <div><small class="text-muted">${av.comentario}</small></div>
                                                </c:if>
                                            </div>
                                        </c:forEach>
                                    </div>
                                </c:if>

                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                <button type="submit" class="btn btn-warning fw-semibold">
                                    <i class="fas fa-paper-plane me-1"></i>Enviar Avaliação
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>

        </c:if>
    </c:if>
</c:forEach>

<%-- Script único para todas as estrelas — delegação de eventos no document --%>
<script>
(function () {
    // Mapa: servicoId -> valor selecionado
    var ratings = {};

    // Delega clique e hover nas estrelas de todos os modais
    document.addEventListener('click', function (e) {
        var star = e.target.closest('.star-btn');
        if (!star) return;
        var sid  = star.getAttribute('data-servico');
        var val  = parseInt(star.getAttribute('data-value'));
        ratings[sid] = val;
        document.getElementById('rating' + sid).value = val;
        paintStars(sid, val);
        document.getElementById('alertaAvaliacao' + sid).style.display = 'none';
    });

    document.addEventListener('mouseover', function (e) {
        var star = e.target.closest('.star-btn');
        if (!star) return;
        var sid = star.getAttribute('data-servico');
        paintStars(sid, parseInt(star.getAttribute('data-value')));
    });

    document.addEventListener('mouseout', function (e) {
        var star = e.target.closest('.star-btn');
        if (!star) return;
        var sid = star.getAttribute('data-servico');
        paintStars(sid, ratings[sid] || 0);
    });

    function paintStars(sid, value) {
        var container = document.querySelector('.rating-container-' + sid);
        if (!container) return;
        container.querySelectorAll('.star-btn').forEach(function (s, i) {
            s.style.color = (i + 1) <= value ? '#FFC107' : '#ddd';
        });
    }

    // Validação antes do submit + reset ao abrir o modal
    document.querySelectorAll('[id^="avaliacaoForm"]').forEach(function (form) {
        var sid = form.id.replace('avaliacaoForm', '');

        form.addEventListener('submit', function (e) {
            var val = parseInt(document.getElementById('rating' + sid).value);
            if (!val || val < 1 || val > 5) {
                e.preventDefault();
                var alerta = document.getElementById('alertaAvaliacao' + sid);
                alerta.innerHTML = '<i class="fas fa-exclamation-circle me-2"></i>Por favor, selecione uma avaliação de 1 a 5 estrelas.';
                alerta.style.display = 'block';
            }
        });

        var modal = document.getElementById('avaliacaoModal' + sid);
        if (modal) {
            modal.addEventListener('show.bs.modal', function () {
                ratings[sid] = 0;
                document.getElementById('rating' + sid).value = '0';
                document.getElementById('comentario' + sid).value = '';
                document.getElementById('alertaAvaliacao' + sid).style.display = 'none';
                paintStars(sid, 0);
            });
        }
    });
})();
</script>

<jsp:include page="/WEB-INF/views/shared/footer.jsp" />
