package br.uern.conecto.servlet.servico;

import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.util.StatusServico;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class ConcluirServicoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("profissionalLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Long servicoId = Long.parseLong(req.getParameter("servicoId"));
        new ServicoDAO().atualizarStatus(servicoId, StatusServico.CONCLUIDO);

        resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
    }
}
