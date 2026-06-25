package br.uern.conecto.dao;

import br.uern.conecto.model.Especialidade;

import javax.persistence.EntityManager;
import java.util.List;

public class EspecialidadeDAO extends GenericDAO<Especialidade> {

    public Especialidade buscarPorId(Long id) {
        EntityManager em = getEM();
        try {
            return em.find(Especialidade.class, id);
        } finally {
            em.close();
        }
    }

    public List<Especialidade> listarTodas() {
        EntityManager em = getEM();
        try {
            return em.createQuery(
                    "FROM Especialidade e ORDER BY e.nome", Especialidade.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
