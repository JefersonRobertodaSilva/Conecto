package br.uern.conecto.servlet.cliente;

import br.uern.conecto.dao.AvaliacaoDAO;
import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.model.Avaliacao;
import br.uern.conecto.model.Cliente;
import br.uern.conecto.model.Servico;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClienteDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("clienteLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Cliente cliente = (Cliente) session.getAttribute("clienteLogado");
        
        try {
            List<Servico> servicosRecentes = new ServicoDAO().listarPorCliente(cliente.getId());
            
            
            Map<Long, List<Avaliacao>> avaliacoesPorTecnico = new HashMap<>();
            
            Map<Long, Avaliacao> avaliacaoPorServico = new HashMap<>();
            Map<Long, Double> mediaAvaliacoesPorProfissional = new HashMap<>();
            Map<Long, Long> quantidadeAvaliacoesPorProfissional = new HashMap<>();
            
            AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();
            
            for (Servico servico : servicosRecentes) {
                if (servico.getProfissional() != null) {
                    Long profissionalId = servico.getProfissional().getId();
                    if (!avaliacoesPorTecnico.containsKey(profissionalId)) {
                        avaliacoesPorTecnico.put(profissionalId, avaliacaoDAO.findByProfissionalId(profissionalId));
                        mediaAvaliacoesPorProfissional.put(profissionalId, avaliacaoDAO.calcularMediaAvaliacoes(profissionalId));
                        quantidadeAvaliacoesPorProfissional.put(profissionalId, avaliacaoDAO.countAvaliacoes(profissionalId));
                    }
                }
                
                
                Avaliacao avaliacao = avaliacaoDAO.findByServicoId(servico.getId());
                if (avaliacao != null) {
                    avaliacaoPorServico.put(servico.getId(), avaliacao);
                }
            }
            
            req.setAttribute("servicosRecentes", servicosRecentes);
            req.setAttribute("servicoAvaliacoesTecnico", avaliacoesPorTecnico);
            req.setAttribute("avaliacaoPorServico", avaliacaoPorServico);
            req.setAttribute("mediaAvaliacoesPorProfissional", mediaAvaliacoesPorProfissional);
            req.setAttribute("quantidadeAvaliacoesPorProfissional", quantidadeAvaliacoesPorProfissional);
            req.getRequestDispatcher("/WEB-INF/views/cliente/dashboard.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("erro", "Erro ao carregar dashboard: " + e.getMessage());
            try {
                req.getRequestDispatcher("/WEB-INF/views/cliente/dashboard.jsp").forward(req, resp);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
