package br.uern.conecto.dao;

import br.uern.conecto.model.Orcamento;
import br.uern.conecto.model.Servico;
import br.uern.conecto.util.StatusServico;

import javax.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;

public class OrcamentoDAO extends GenericDAO<Orcamento> {

    public Orcamento buscarPorServico(Long servicoId) {
        EntityManager em = getEM();
        try {
            List<Orcamento> lista = em.createQuery(
                    "FROM Orcamento o WHERE o.servico.id = :sid", Orcamento.class)
                    .setParameter("sid", servicoId)
                    .getResultList();
            return lista.isEmpty() ? null : lista.get(0);
        } finally {
            em.close();
        }
    }

    
    public void gerarOrcamento(Long servicoId, String descricaoDefeito, String servicosNecessarios,
                               BigDecimal valorTotal, Integer prazoDias) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();

            Servico servico = em.find(Servico.class, servicoId);
            if (servico == null) throw new IllegalArgumentException("Serviço não encontrado.");

            Orcamento orcamento = servico.getOrcamento();
            if (orcamento == null) {
                orcamento = new Orcamento();
                orcamento.setServico(servico);
                servico.setOrcamento(orcamento);
            }

            
            orcamento.setDescricaoDefeito(descricaoDefeito);
            orcamento.setServicosNecessarios(servicosNecessarios);
            orcamento.setValorTotal(valorTotal);
            orcamento.setPrazoDias(prazoDias);
            orcamento.setStatus(Orcamento.StatusOrcamento.PENDENTE);

            servico.setStatus(StatusServico.ORCAMENTO_ENVIADO);

            
            if (orcamento.getId() == null) {
                em.persist(orcamento);
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void atualizarStatus(Long servicoId, Orcamento.StatusOrcamento status) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();
            List<Orcamento> lista = em.createQuery(
                    "FROM Orcamento o WHERE o.servico.id = :sid", Orcamento.class)
                    .setParameter("sid", servicoId)
                    .setMaxResults(1)
                    .getResultList();
            if (!lista.isEmpty()) {
                Orcamento orcamento = lista.get(0);
                orcamento.setStatus(status);
                if (status == Orcamento.StatusOrcamento.APROVADO) {
                    if (orcamento.getServico() != null) {
                        orcamento.getServico().setStatus(StatusServico.ORCAMENTO_APROVADO);
                    } else {
                        Servico servico = em.find(Servico.class, servicoId);
                        if (servico != null) {
                            servico.setStatus(StatusServico.ORCAMENTO_APROVADO);
                        }
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}