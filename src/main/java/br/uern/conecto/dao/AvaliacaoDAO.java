package br.uern.conecto.dao;

import br.uern.conecto.model.Avaliacao;
import br.uern.conecto.model.Profissional;
import br.uern.conecto.util.StatusAvaliacao;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.List;

public class AvaliacaoDAO extends GenericDAO<Avaliacao> {

    
    public Avaliacao findByServicoId(Long servicoId) {
        EntityManager em = getEM();
        try {
            
            TypedQuery<Avaliacao> queryPendente = em.createQuery(
                    "FROM Avaliacao a WHERE a.servico.id = :servicoId AND a.status = :status", Avaliacao.class
            );
            queryPendente.setParameter("servicoId", servicoId);
            queryPendente.setParameter("status", StatusAvaliacao.PENDENTE);
            List<Avaliacao> resultPendente = queryPendente.getResultList();
            
            if (!resultPendente.isEmpty()) {
                return resultPendente.get(0);
            }
            
            
            TypedQuery<Avaliacao> queryAvaliada = em.createQuery(
                    "FROM Avaliacao a WHERE a.servico.id = :servicoId AND a.status = :status", Avaliacao.class
            );
            queryAvaliada.setParameter("servicoId", servicoId);
            queryAvaliada.setParameter("status", StatusAvaliacao.AVALIADO);
            List<Avaliacao> resultAvaliada = queryAvaliada.getResultList();
            
            return resultAvaliada.isEmpty() ? null : resultAvaliada.get(0);
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    
    public List<Avaliacao> findByProfissionalId(Long profissionalId) {
        EntityManager em = getEM();
        try {
            TypedQuery<Avaliacao> query = em.createQuery(
                    "FROM Avaliacao a WHERE a.profissional.id = :profissionalId ORDER BY a.dataAvaliacao DESC",
                    Avaliacao.class
            );
            query.setParameter("profissionalId", profissionalId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    
    public List<Avaliacao> findPendentesCliente(Long clienteId) {
        EntityManager em = getEM();
        try {
            TypedQuery<Avaliacao> query = em.createQuery(
                    "FROM Avaliacao a WHERE a.cliente.id = :clienteId AND a.status = :status ORDER BY a.dataCriacao DESC",
                    Avaliacao.class
            );
            query.setParameter("clienteId", clienteId);
            query.setParameter("status", StatusAvaliacao.PENDENTE);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    
    public Double calcularMediaAvaliacoes(Long profissionalId) {
        EntityManager em = getEM();
        try {
            TypedQuery<Double> query = em.createQuery(
                    "SELECT AVG(a.estrelas) FROM Avaliacao a WHERE a.profissional.id = :profissionalId AND a.status = :status",
                    Double.class
            );
            query.setParameter("profissionalId", profissionalId);
            query.setParameter("status", StatusAvaliacao.AVALIADO);
            Double result = query.getSingleResult();
            return result != null ? result : 0.0;
        } catch (NoResultException e) {
            return 0.0;
        } finally {
            em.close();
        }
    }

    
    public Long countAvaliacoes(Long profissionalId) {
        EntityManager em = getEM();
        try {
            TypedQuery<Long> query = em.createQuery(
                    "SELECT COUNT(a) FROM Avaliacao a WHERE a.profissional.id = :profissionalId AND a.status = :status",
                    Long.class
            );
            query.setParameter("profissionalId", profissionalId);
            query.setParameter("status", StatusAvaliacao.AVALIADO);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}
