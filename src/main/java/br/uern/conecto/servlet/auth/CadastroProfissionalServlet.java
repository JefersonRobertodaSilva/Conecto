package br.uern.conecto.servlet.auth;

import br.uern.conecto.dao.EspecialidadeDAO;
import br.uern.conecto.dao.ProfissionalDAO;
import br.uern.conecto.model.Profissional;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CadastroProfissionalServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
        } catch (Exception e) {
            req.setAttribute("especialidades", new ArrayList<>());
        }
        req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-profissional.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String nome         = req.getParameter("nome");
            String email        = req.getParameter("email");
            String senha        = req.getParameter("senha");
            String cpf          = req.getParameter("cpf");
            String telefone     = req.getParameter("telefone");
            String cidade       = req.getParameter("cidade");
            String descricao    = req.getParameter("descricao");
            String certificados = req.getParameter("certificados");
            String ferramentas  = req.getParameter("ferramentas");

            if (nome == null || nome.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                senha == null || senha.trim().isEmpty() ||
                cpf == null || cpf.trim().isEmpty() ||
                cidade == null || cidade.trim().isEmpty()) {
                req.setAttribute("erro", "Preencha todos os campos obrigatórios.");
                req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-profissional.jsp").forward(req, resp);
                return;
            }

            nome         = nome.trim();
            email        = email.trim();
            senha        = senha.trim();
            cpf          = cpf.trim();
            cidade       = cidade.trim();
            telefone     = telefone != null ? telefone.trim() : "";
            descricao    = descricao != null ? descricao.trim() : "";
            certificados = certificados != null ? certificados.trim() : "";
            ferramentas  = ferramentas != null ? ferramentas.trim() : "";

            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                req.setAttribute("erro", "E-mail inválido.");
                req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-profissional.jsp").forward(req, resp);
                return;
            }
            if (cpf.length() < 11) {
                req.setAttribute("erro", "CPF inválido.");
                req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-profissional.jsp").forward(req, resp);
                return;
            }

            String[] selecionadas = req.getParameterValues("especialidades");
            List<Long> ids = new ArrayList<>();
            if (selecionadas != null) {
                for (String id : selecionadas) {
                    try { ids.add(Long.parseLong(id)); } catch (NumberFormatException ignored) {}
                }
            }

            ProfissionalDAO dao = new ProfissionalDAO();
            if (dao.buscarPorEmail(email) != null) {
                req.setAttribute("erro", "E-mail já cadastrado.");
                req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-profissional.jsp").forward(req, resp);
                return;
            }

            Profissional p = new Profissional();
            p.setNome(nome);
            p.setEmail(email);
            p.setSenha(senha);
            p.setCpf(cpf);
            p.setTelefone(telefone);
            p.setCidade(cidade);
            p.setDescricao(descricao);
            p.setCertificados(certificados);
            p.setFerramentas(ferramentas);
            dao.salvarComEspecialidades(p, ids);

            req.setAttribute("sucesso", "Cadastro realizado com sucesso! Aguardando aprovação.");
            req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
            req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-profissional.jsp").forward(req, resp);
        } catch (Exception e) {
            System.err.println("Erro ao cadastrar profissional: " + e.getMessage());
            e.printStackTrace();
            req.setAttribute("erro", "Erro ao cadastrar. Tente novamente.");
            try {
                req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
                req.getRequestDispatcher("/WEB-INF/views/auth/cadastro-profissional.jsp").forward(req, resp);
            } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
}
