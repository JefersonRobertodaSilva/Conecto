package br.uern.conecto.dao;

import br.uern.conecto.model.Cliente;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.List;

public class ClienteDAO extends GenericDAO<Cliente> {

    public Cliente buscarPorId(Long id) {
        EntityManager em = getEM();
        try {
            return em.find(Cliente.class, id);
        } finally {
            em.close();
        }
    }

    public Cliente buscarPorEmail(String email) {
        EntityManager em = getEM();
        try {
            if (email == null || email.trim().isEmpty()) {
                return null;
            }
            
            TypedQuery<Cliente> query = em.createQuery(
                    "SELECT c FROM Cliente c WHERE LOWER(c.email) = LOWER(:email)", Cliente.class);
            query.setParameter("email", email.trim());
            
            List<Cliente> resultado = query.getResultList();
            return resultado.isEmpty() ? null : resultado.get(0);
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            System.err.println("Erro ao buscar cliente por email: " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
}
