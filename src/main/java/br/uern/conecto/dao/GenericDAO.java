package br.uern.conecto.dao;

import br.uern.conecto.util.HibernateUtil;

import javax.persistence.EntityManager;

public abstract class GenericDAO<T> {

    protected EntityManager getEM() {
        return HibernateUtil.getEMF().createEntityManager();
    }

    public void salvar(T obj) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();
            em.persist(obj);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public T atualizar(T obj) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();
            T merged = em.merge(obj);
            em.getTransaction().commit();
            return merged;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void deletar(T obj) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();
            em.remove(em.contains(obj) ? obj : em.merge(obj));
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}
