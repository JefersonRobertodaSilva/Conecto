package br.uern.conecto.servlet.servico;

import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.model.Cliente;
import br.uern.conecto.model.Servico;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class ExcluirServicoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("clienteLogado") == null) {
                resp.sendRedirect(req.getContextPath() + "/login");
                return;
            }

            Long servicoId = Long.parseLong(req.getParameter("servicoId"));
            Cliente cliente = (Cliente) session.getAttribute("clienteLogado");
            
            ServicoDAO dao = new ServicoDAO();
            Servico servico = dao.buscarPorId(servicoId);
            
            
            if (servico != null && servico.getCliente().getId().equals(cliente.getId())) {
                dao.deletar(servico);
                req.setAttribute("sucesso", "Serviço excluído com sucesso!");
            } else {
                req.setAttribute("erro", "Você não tem permissão para excluir este serviço.");
            }

            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
        } catch (Exception e) {
            System.err.println("Erro ao excluir serviço: " + e.getMessage());
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
        }
    }
}
