package br.uern.conecto.servlet.cliente;

import br.uern.conecto.dao.ClienteDAO;
import br.uern.conecto.model.Cliente;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class ConfiguracoesClienteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("clienteLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Cliente cliente = (Cliente) session.getAttribute("clienteLogado");
        req.setAttribute("cliente", cliente);
        req.getRequestDispatcher("/WEB-INF/views/cliente/configuracoes.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("clienteLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        try {
            Cliente cliente = (Cliente) session.getAttribute("clienteLogado");
            
            String nome = req.getParameter("nome");
            String email = req.getParameter("email");
            String telefone = req.getParameter("telefone");
            String cidade = req.getParameter("cidade");

            if (nome == null || nome.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                cidade == null || cidade.trim().isEmpty()) {
                req.setAttribute("erro", "Preencha todos os campos obrigatórios.");
                req.setAttribute("cliente", cliente);
                req.getRequestDispatcher("/WEB-INF/views/cliente/configuracoes.jsp").forward(req, resp);
                return;
            }

            cliente.setNome(nome.trim());
            cliente.setEmail(email.trim());
            cliente.setTelefone(telefone != null ? telefone.trim() : "");
            cliente.setCidade(cidade.trim());

            new ClienteDAO().atualizar(cliente);
            session.setAttribute("clienteLogado", cliente);

            req.setAttribute("sucesso", "Configurações atualizadas com sucesso!");
            req.setAttribute("cliente", cliente);
            req.getRequestDispatcher("/WEB-INF/views/cliente/configuracoes.jsp").forward(req, resp);
        } catch (Exception e) {
            System.err.println("Erro ao atualizar configurações: " + e.getMessage());
            e.printStackTrace();
            req.setAttribute("erro", "Erro ao atualizar configurações. Tente novamente.");
            req.getRequestDispatcher("/WEB-INF/views/cliente/configuracoes.jsp").forward(req, resp);
        }
    }
}
