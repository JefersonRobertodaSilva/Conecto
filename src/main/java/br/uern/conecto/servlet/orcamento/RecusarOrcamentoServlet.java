package br.uern.conecto.servlet.orcamento;

import br.uern.conecto.dao.OrcamentoDAO;
import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.model.Orcamento;
import br.uern.conecto.model.Servico;
import br.uern.conecto.util.StatusServico;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class RecusarOrcamentoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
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

            String acao = req.getParameter("acao");

            
            new OrcamentoDAO().atualizarStatus(servicoId, Orcamento.StatusOrcamento.RECUSADO);

            ServicoDAO dao = new ServicoDAO();
            Servico servico = dao.buscarPorId(servicoId);

            if (servico != null) {
                if ("novo".equals(acao)) {
                    
                    
                    servico.setStatus(StatusServico.ACEITO);
                    dao.atualizar(servico);
                } else {
                    
                    servico.setStatus(StatusServico.CANCELADO);
                    dao.atualizar(servico);
                }
            }

            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
        } catch (Exception e) {
            System.err.println("Erro ao recusar orçamento: " + e.getMessage());
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
        }
    }
}
