package br.uern.conecto.dao;

import br.uern.conecto.model.Pagamento;
import br.uern.conecto.model.Servico;
import br.uern.conecto.util.StatusPagamento;
import br.uern.conecto.util.StatusServico;

import javax.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PagamentoDAO extends GenericDAO<Pagamento> {

    public Pagamento buscarPorServico(Long servicoId) {
        EntityManager em = getEM();
        try {
            List<Pagamento> lista = em.createQuery(
                    "FROM Pagamento p WHERE p.servico.id = :sid", Pagamento.class)
                    .setParameter("sid", servicoId)
                    .getResultList();
            return lista.isEmpty() ? null : lista.get(0);
        } finally {
            em.close();
        }
    }

    public void confirmarPagamento(Long servicoId, BigDecimal valor) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();

            Servico servico = em.find(Servico.class, servicoId);
            if (servico == null) throw new IllegalArgumentException("Serviço não encontrado.");

            Pagamento pagamento = buscarPorServico(servicoId);
            if (pagamento == null) {
                pagamento = new Pagamento();
                pagamento.setServico(servico);
                pagamento.setValor(valor);
                pagamento.setStatus(StatusPagamento.LIBERADO);
                pagamento.setDataPagamento(LocalDateTime.now());
                pagamento.setDataLiberacao(LocalDateTime.now());
                em.persist(pagamento);
            } else {
                pagamento.setValor(valor);
                pagamento.setStatus(StatusPagamento.LIBERADO);
                pagamento.setDataLiberacao(LocalDateTime.now());
            }

            servico.setStatus(StatusServico.PAGAMENTO_LIBERADO);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    
    public BigDecimal calcularSaldoRetido(Long profissionalId) {
        EntityManager em = getEM();
        try {
            BigDecimal result = (BigDecimal) em.createQuery(
                    "SELECT COALESCE(SUM(o.valorTotal), 0) FROM Orcamento o " +
                    "WHERE o.servico.profissional.id = :pid " +
                    "AND o.servico.status = :st")
                    .setParameter("pid", profissionalId)
                    .setParameter("st", StatusServico.CONCLUIDO)
                    .getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        } finally {
            em.close();
        }
    }

    
    public BigDecimal calcularSaldoLiberado(Long profissionalId) {
        EntityManager em = getEM();
        try {
            BigDecimal result = (BigDecimal) em.createQuery(
                    "SELECT COALESCE(SUM(p.valor), 0) FROM Pagamento p " +
                    "WHERE p.servico.profissional.id = :pid " +
                    "AND p.status = :st")
                    .setParameter("pid", profissionalId)
                    .setParameter("st", StatusPagamento.LIBERADO)
                    .getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        } finally {
            em.close();
        }
    }
}
