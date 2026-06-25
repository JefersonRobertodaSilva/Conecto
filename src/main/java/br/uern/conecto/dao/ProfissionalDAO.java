package br.uern.conecto.dao;

import br.uern.conecto.model.Especialidade;
import br.uern.conecto.model.Profissional;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

public class ProfissionalDAO extends GenericDAO<Profissional> {

    public Profissional buscarPorId(Long id) {
        EntityManager em = getEM();
        try {
            return em.find(Profissional.class, id);
        } finally {
            em.close();
        }
    }

    public Profissional buscarPorEmail(String email) {
        EntityManager em = getEM();
        try {
            if (email == null || email.trim().isEmpty()) {
                return null;
            }
            
            List<Profissional> lista = em.createQuery(
                    "SELECT p FROM Profissional p WHERE LOWER(p.email) = LOWER(:email)", Profissional.class)
                    .setParameter("email", email.trim())
                    .getResultList();
            return lista.isEmpty() ? null : lista.get(0);
        } catch (Exception e) {
            System.err.println("Erro ao buscar profissional por email: " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

    public void salvarComEspecialidades(Profissional profissional, List<Long> especialidadeIds) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();

            List<Especialidade> especialidades = new ArrayList<>();
            if (especialidadeIds != null) {
                for (Long id : especialidadeIds) {
                    especialidades.add(em.getReference(Especialidade.class, id));
                }
            }
            profissional.setEspecialidades(especialidades);
            em.persist(profissional);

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

    public List<Profissional> listarPorEspecialidade(Long especialidadeId) {
        EntityManager em = getEM();
        try {
            return em.createQuery(
                    "SELECT p FROM Profissional p JOIN p.especialidades e WHERE e.id = :eid ORDER BY p.nome",
                    Profissional.class)
                    .setParameter("eid", especialidadeId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
