package br.uern.conecto.servlet.auth;

import br.uern.conecto.dao.ClienteDAO;
import br.uern.conecto.dao.ProfissionalDAO;
import br.uern.conecto.model.Cliente;
import br.uern.conecto.model.Profissional;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null && (session.getAttribute("clienteLogado") != null || session.getAttribute("profissionalLogado") != null)) {
            if (session.getAttribute("clienteLogado") != null) {
                resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
            } else {
                resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
            }
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String email = req.getParameter("email");
            String senha = req.getParameter("senha");
            String tipo = req.getParameter("tipo");

            if (email == null || email.trim().isEmpty() || senha == null || senha.trim().isEmpty() || tipo == null) {
                req.setAttribute("erro", "Preencha todos os campos.");
                req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);
                return;
            }

            HttpSession session = req.getSession();

            if ("cliente".equals(tipo)) {
                ClienteDAO dao = new ClienteDAO();
                Cliente c = dao.buscarPorEmail(email.trim());
                if (c != null && c.getSenha().equals(senha)) {
                    session.setAttribute("clienteLogado", c);
                    resp.sendRedirect(req.getContextPath() + "/cliente/dashboard");
                    return;
                }
            } else if ("profissional".equals(tipo)) {
                ProfissionalDAO dao = new ProfissionalDAO();
                Profissional p = dao.buscarPorEmail(email.trim());
                if (p != null && p.getSenha().equals(senha)) {
                    session.setAttribute("profissionalLogado", p);
                    resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
                    return;
                }
            }

            req.setAttribute("erro", "E-mail ou senha incorretos.");
            req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);
        } catch (Exception e) {
            System.err.println("Erro no login: " + e.getMessage());
            e.printStackTrace();
            req.setAttribute("erro", "Erro ao fazer login. Tente novamente.");
            try {
                req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req, resp);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
