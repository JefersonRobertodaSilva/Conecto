package br.uern.conecto.servlet.orcamento;

import br.uern.conecto.dao.OrcamentoDAO;
import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.model.Servico;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

public class GerarOrcamentoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("profissionalLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String servicoIdTxt = req.getParameter("servicoId");
        if (servicoIdTxt == null || servicoIdTxt.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
            return;
        }

        Long servicoId;
        try {
            servicoId = Long.parseLong(servicoIdTxt.trim());
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
            return;
        }

        Servico servico = new ServicoDAO().buscarPorId(servicoId);
        if (servico == null) {
            resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
            return;
        }

        req.setAttribute("servico", servico);

        req.getRequestDispatcher("/WEB-INF/views/profissional/gerar-orcamento.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("profissionalLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        try {
            String servicoIdTxt = req.getParameter("servicoId");
            Long servicoId = null;
            if (servicoIdTxt != null && !servicoIdTxt.trim().isEmpty()) {
                try {
                    servicoId = Long.parseLong(servicoIdTxt.trim());
                } catch (NumberFormatException nfe) {
                    throw new IllegalArgumentException("servicoId inválido");
                }
            } else {
                throw new IllegalArgumentException("servicoId não informado");
            }

            String descDef = req.getParameter("descricaoDefeito");
            String servNec = req.getParameter("servicosNecessarios");

            String valorTexto = req.getParameter("valorTotal");
            if (valorTexto != null) {
                valorTexto = valorTexto.replace(',', '.').trim();
            }
            if (valorTexto == null || valorTexto.isEmpty()) {
                valorTexto = "0";
            }
            BigDecimal valor;
            try {
                valor = new BigDecimal(valorTexto);
            } catch (NumberFormatException nfe) {
                valor = BigDecimal.ZERO;
            }

            Integer prazo = 0;
            String prazoTxt = req.getParameter("prazoDias");
            if (prazoTxt != null && !prazoTxt.trim().isEmpty()) {
                try {
                    prazo = Integer.parseInt(prazoTxt.trim());
                } catch (NumberFormatException nfe) {
                    prazo = 0;
                }
            }

            new OrcamentoDAO().gerarOrcamento(servicoId, descDef, servNec, valor, prazo);
            resp.sendRedirect(req.getContextPath() + "/profissional/dashboard");
            return;
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao processar orçamento: " + e.getMessage());
            return;
        }
    }
}
