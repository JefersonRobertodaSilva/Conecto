package br.uern.conecto.servlet.servico;

import br.uern.conecto.dao.EspecialidadeDAO;
import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.model.Cliente;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class SolicitarServicoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("clienteLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
        req.getRequestDispatcher("/WEB-INF/views/cliente/solicitar-servico.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("clienteLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Cliente cliente = (Cliente) session.getAttribute("clienteLogado");
        String descricao = req.getParameter("descricao");
        Long especialidadeId = Long.parseLong(req.getParameter("especialidadeId"));

        new ServicoDAO().criarServico(cliente.getId(), especialidadeId, descricao);
        resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
    }
}
