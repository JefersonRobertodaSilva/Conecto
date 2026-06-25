package br.uern.conecto.servlet.auth;

import br.uern.conecto.dao.ClienteDAO;
import br.uern.conecto.model.Cliente;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class CadastroClienteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-cliente.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String nome     = req.getParameter("nome");
            String email    = req.getParameter("email");
            String senha    = req.getParameter("senha");
            String cpf      = req.getParameter("cpf");
            String telefone = req.getParameter("telefone");
            String cidade   = req.getParameter("cidade");

            if (nome == null || nome.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                senha == null || senha.trim().isEmpty() ||
                cpf == null || cpf.trim().isEmpty() ||
                cidade == null || cidade.trim().isEmpty()) {
                req.setAttribute("erro", "Preencha todos os campos obrigatórios.");
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-cliente.jsp").forward(req, resp);
                return;
            }

            nome   = nome.trim();
            email  = email.trim();
            senha  = senha.trim();
            cpf    = cpf.trim();
            cidade = cidade.trim();
            telefone = telefone != null ? telefone.trim() : "";

            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                req.setAttribute("erro", "E-mail inválido.");
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-cliente.jsp").forward(req, resp);
                return;
            }
            if (cpf.length() < 11) {
                req.setAttribute("erro", "CPF inválido.");
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-cliente.jsp").forward(req, resp);
                return;
            }

            ClienteDAO dao = new ClienteDAO();
            if (dao.buscarPorEmail(email) != null) {
                req.setAttribute("erro", "E-mail já cadastrado.");
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-cliente.jsp").forward(req, resp);
                return;
            }

            Cliente c = new Cliente();
            c.setNome(nome);
            c.setEmail(email);
            c.setSenha(senha);
            c.setCpf(cpf);
            c.setTelefone(telefone);
            c.setCidade(cidade);
            dao.salvar(c);

            req.setAttribute("sucesso", "Cadastro realizado com sucesso! Faça login para continuar.");
            req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-cliente.jsp").forward(req, resp);
        } catch (Exception e) {
            System.err.println("Erro ao cadastrar cliente: " + e.getMessage());
            e.printStackTrace();
            req.setAttribute("erro", "Erro ao cadastrar. Tente novamente.");
            req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-cliente.jsp").forward(req, resp);
        }
    }
}
