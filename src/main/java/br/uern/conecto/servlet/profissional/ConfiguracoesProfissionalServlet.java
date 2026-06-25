package br.uern.conecto.servlet.profissional;

import br.uern.conecto.dao.EspecialidadeDAO;
import br.uern.conecto.dao.ProfissionalDAO;
import br.uern.conecto.model.Profissional;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;

public class ConfiguracoesProfissionalServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setHeader("Cache-Control", "no-store");

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("profissionalLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        
        String sucesso = req.getParameter("sucesso");
        String erro    = req.getParameter("erro");
        if ("1".equals(sucesso)) {
            req.setAttribute("sucesso", "Configurações atualizadas com sucesso!");
        }
        if ("1".equals(erro)) {
            req.setAttribute("erro", "Erro ao atualizar configurações. Tente novamente.");
        }
        if ("campos".equals(erro)) {
            req.setAttribute("erro", "Preencha todos os campos obrigatórios (nome, e-mail e cidade).");
        }

        try {
            Profissional profissional = (Profissional) session.getAttribute("profissionalLogado");
            req.setAttribute("profissional", profissional);
            req.setAttribute("especialidades", new EspecialidadeDAO().listarTodas());
        } catch (Exception e) {
            req.setAttribute("especialidades", new ArrayList<>());
        }
        req.getRequestDispatcher("/WEB-INF/views/profissional/configuracoes.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("profissionalLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        try {
            Profissional profissional = (Profissional) session.getAttribute("profissionalLogado");

            String nome         = req.getParameter("nome");
            String email        = req.getParameter("email");
            String telefone     = req.getParameter("telefone");
            String cidade       = req.getParameter("cidade");
            String descricao    = req.getParameter("descricao");
            String certificados = req.getParameter("certificados");
            String ferramentas  = req.getParameter("ferramentas");

            if (nome == null || nome.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                cidade == null || cidade.trim().isEmpty()) {
                
                resp.sendRedirect(req.getContextPath() + "/profissional/configuracoes?erro=campos");
                return;
            }

            profissional.setNome(nome.trim());
            profissional.setEmail(email.trim());
            profissional.setTelefone(telefone != null ? telefone.trim() : "");
            profissional.setCidade(cidade.trim());
            profissional.setDescricao(descricao != null ? descricao.trim() : "");
            profissional.setCertificados(certificados != null ? certificados.trim() : "");
            profissional.setFerramentas(ferramentas != null ? ferramentas.trim() : "");

            new ProfissionalDAO().atualizar(profissional);
            session.setAttribute("profissionalLogado", profissional);

            
            resp.sendRedirect(req.getContextPath() + "/profissional/configuracoes?sucesso=1");

        } catch (Exception e) {
            System.err.println("Erro ao atualizar configurações: " + e.getMessage());
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/profissional/configuracoes?erro=1");
        }
    }
}
