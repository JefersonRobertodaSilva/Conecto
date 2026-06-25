package br.uern.conecto.servlet.servico;

import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.model.Profissional;
import br.uern.conecto.model.Servico;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class RecusarServicoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("profissionalLogado") == null) {
                resp.sendRedirect(req.getContextPath() + "/login");
                return;
            }

            Profissional profissional = (Profissional) session.getAttribute("profissionalLogado");
            Long servicoId = Long.parseLong(req.getParameter("servicoId"));

            ServicoDAO dao = new ServicoDAO();
            Servico servico = dao.buscarPorId(servicoId);

            if (servico != null) {
                
                
                servico.adicionarProfissionalRecusado(profissional.getId());
                servico.incrementarRecusas();
                dao.atualizar(servico);
            }

            resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
        } catch (Exception e) {
            System.err.println("Erro ao recusar serviço: " + e.getMessage());
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
        }
    }
}
