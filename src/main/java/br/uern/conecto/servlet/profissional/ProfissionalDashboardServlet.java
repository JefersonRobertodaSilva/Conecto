package br.uern.conecto.servlet.profissional;

import br.uern.conecto.dao.AvaliacaoDAO;
import br.uern.conecto.dao.PagamentoDAO;
import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.model.Especialidade;
import br.uern.conecto.model.Profissional;
import br.uern.conecto.model.Servico;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class ProfissionalDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        resp.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("profissionalLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Profissional profissional = (Profissional) session.getAttribute("profissionalLogado");
        ServicoDAO dao = new ServicoDAO();
        PagamentoDAO pagamentoDAO = new PagamentoDAO();
        AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();

        req.setAttribute("meusServicos", dao.listarPorProfissional(profissional.getId()));

        
        Map<Long, Servico> disponiveis = new LinkedHashMap<>();
        if (profissional.getEspecialidades() != null) {
            for (Especialidade esp : profissional.getEspecialidades()) {
                for (Servico s : dao.listarDisponiveis(esp.getId(), profissional.getId(), profissional.getCidade())) {
                    disponiveis.putIfAbsent(s.getId(), s);
                }
            }
        }
        req.setAttribute("servicosDisponiveis", new ArrayList<>(disponiveis.values()));

        
        req.setAttribute("saldoRetido",   pagamentoDAO.calcularSaldoRetido(profissional.getId()));
        req.setAttribute("saldoLiberado", pagamentoDAO.calcularSaldoLiberado(profissional.getId()));

        
        req.setAttribute("avaliacoesProfissional", avaliacaoDAO.findByProfissionalId(profissional.getId()));
        req.setAttribute("mediaAvaliacoes",        avaliacaoDAO.calcularMediaAvaliacoes(profissional.getId()));
        req.setAttribute("countAvaliacoes",        avaliacaoDAO.countAvaliacoes(profissional.getId()));

        req.getRequestDispatcher("/WEB-INF/views/profissional/dashboard.jsp").forward(req, resp);
    }
}
