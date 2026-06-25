package br.uern.conecto.dao;

import br.uern.conecto.model.Cliente;
import br.uern.conecto.model.Especialidade;
import br.uern.conecto.model.Profissional;
import br.uern.conecto.model.Servico;
import br.uern.conecto.util.StatusServico;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ServicoDAO extends GenericDAO<Servico> {

    public Servico buscarPorId(Long id) {
        EntityManager em = getEM();
        try {
            return em.find(Servico.class, id);
        } finally {
            em.close();
        }
    }

    public List<Servico> listarPorCliente(Long clienteId) {
        EntityManager em = getEM();
        try {
            return em.createQuery(
                    "FROM Servico s WHERE s.cliente.id = :cid ORDER BY s.createdAt DESC",
                    Servico.class)
                    .setParameter("cid", clienteId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Servico> listarPorProfissional(Long profissionalId) {
        EntityManager em = getEM();
        try {
            return em.createQuery(
                    "FROM Servico s WHERE s.profissional.id = :pid ORDER BY s.createdAt DESC",
                    Servico.class)
                    .setParameter("pid", profissionalId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    
    public List<Servico> listarDisponiveis(Long especialidadeId, Long profissionalId, String cidadeProfissional) {
        EntityManager em = getEM();
        try {
            
            List<Servico> mesmasCidade = new ArrayList<>();
            
            List<Servico> outrasCidades = new ArrayList<>();

            List<Servico> todos = em.createQuery(
                    "FROM Servico s WHERE s.status = :st AND s.especialidade.id = :eid " +
                    "AND :pid NOT MEMBER OF s.profissionaisRecusados " +
                    "ORDER BY s.createdAt DESC",
                    Servico.class)
                    .setParameter("st", StatusServico.AGUARDANDO_PROFISSIONAL)
                    .setParameter("eid", especialidadeId)
                    .setParameter("pid", profissionalId)
                    .getResultList();

            if (cidadeProfissional != null && !cidadeProfissional.trim().isEmpty()) {
                for (Servico s : todos) {
                    String cidadeCliente = s.getCliente() != null ? s.getCliente().getCidade() : null;
                    if (cidadeProfissional.equalsIgnoreCase(cidadeCliente)) {
                        mesmasCidade.add(s);
                    } else {
                        outrasCidades.add(s);
                    }
                }
                mesmasCidade.addAll(outrasCidades);
                return mesmasCidade;
            }

            return todos;
        } finally {
            em.close();
        }
    }

    public void criarServico(Long clienteId, Long especialidadeId, String descricao) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();
            Cliente cliente = em.getReference(Cliente.class, clienteId);
            Especialidade especialidade = em.getReference(Especialidade.class, especialidadeId);

            Servico s = new Servico();
            s.setCliente(cliente);
            s.setEspecialidade(especialidade);
            s.setDescricao(descricao);
            s.setStatus(StatusServico.AGUARDANDO_PROFISSIONAL);

            em.persist(s);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void aceitarServico(Long servicoId, Long profissionalId) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();
            Servico s = em.find(Servico.class, servicoId);
            if (s != null) {
                s.setProfissional(em.getReference(Profissional.class, profissionalId));
                s.setStatus(StatusServico.ACEITO);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void atualizarStatus(Long servicoId, StatusServico novoStatus) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();
            Servico s = em.find(Servico.class, servicoId);
            if (s != null) s.setStatus(novoStatus);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
