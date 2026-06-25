package br.uern.conecto.servlet.orcamento;

import br.uern.conecto.dao.OrcamentoDAO;
import br.uern.conecto.model.Orcamento;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class AprovarOrcamentoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("clienteLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String servicoIdTxt = req.getParameter("servicoId");
        if (servicoIdTxt == null || servicoIdTxt.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
            return;
        }

        Long servicoId;
        try {
            servicoId = Long.parseLong(servicoIdTxt.trim());
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
            return;
        }

        new OrcamentoDAO().atualizarStatus(servicoId, Orcamento.StatusOrcamento.APROVADO);

        resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
    }
}
