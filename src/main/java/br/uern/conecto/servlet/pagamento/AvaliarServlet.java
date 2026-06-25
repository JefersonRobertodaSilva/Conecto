package br.uern.conecto.servlet.pagamento;

import br.uern.conecto.dao.AvaliacaoDAO;
import br.uern.conecto.dao.ServicoDAO;
import br.uern.conecto.model.*;
import br.uern.conecto.util.StatusAvaliacao;
import br.uern.conecto.util.StatusServico;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDateTime;

public class AvaliarServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("clienteLogado") == null) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Usuário não autenticado");
                return;
            }

            Cliente clienteLogado = (Cliente) session.getAttribute("clienteLogado");
            Long clienteId = clienteLogado.getId();

            Long servicoId = Long.parseLong(request.getParameter("servico_id"));
            Integer estrelas = Integer.parseInt(request.getParameter("estrelas"));
            String comentario = request.getParameter("comentario");

            System.out.println("=== AvaliarServlet ===");
            System.out.println("Cliente: " + clienteId);
            System.out.println("Serviço: " + servicoId);
            System.out.println("Estrelas: " + estrelas);
            System.out.println("Comentário: " + (comentario != null ? comentario.substring(0, Math.min(50, comentario.length())) + "..." : "vazio"));

            
            if (estrelas < 1 || estrelas > 5) {
                System.out.println("ERRO: Estrelas fora do intervalo: " + estrelas);
                request.setAttribute("erro", "Avaliação deve ser entre 1 e 5 estrelas");
                request.getRequestDispatcher("/WEB-INF/views/cliente/dashboard.jsp").forward(request, response);
                return;
            }

            ServicoDAO servicoDAO = new ServicoDAO();
            Servico servico = servicoDAO.buscarPorId(servicoId);

            if (servico == null) {
                System.out.println("ERRO: Serviço não encontrado");
                request.setAttribute("erro", "Serviço não encontrado");
                request.getRequestDispatcher("/WEB-INF/views/cliente/dashboard.jsp").forward(request, response);
                return;
            }

            System.out.println("Status serviço: " + servico.getStatus());

            
            if (!servico.getCliente().getId().equals(clienteId)) {
                System.out.println("ERRO: Cliente não é o dono");
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso negado");
                return;
            }

            
            if (!StatusServico.PAGAMENTO_LIBERADO.equals(servico.getStatus())) {
                System.out.println("ERRO: Serviço não está em PAGAMENTO_LIBERADO");
                request.setAttribute("erro", "Serviço não está pronto para avaliação");
                request.getRequestDispatcher("/WEB-INF/views/cliente/dashboard.jsp").forward(request, response);
                return;
            }

            
            AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();
            Avaliacao avaliacaoExistente = avaliacaoDAO.findByServicoId(servicoId);

            if (avaliacaoExistente != null && StatusAvaliacao.AVALIADO.equals(avaliacaoExistente.getStatus())) {
                System.out.println("ERRO: Serviço já foi avaliado");
                request.setAttribute("erro", "Este serviço já foi avaliado");
                request.getRequestDispatcher("/WEB-INF/views/cliente/dashboard.jsp").forward(request, response);
                return;
            }

            
            Avaliacao avaliacao;
            if (avaliacaoExistente != null) {
                System.out.println("Atualizando avaliação existente: " + avaliacaoExistente.getId());
                avaliacao = avaliacaoExistente;
                avaliacao.setEstrelas(estrelas);
                avaliacao.setComentario(comentario != null && !comentario.trim().isEmpty() ? comentario : null);
                avaliacao.setStatus(StatusAvaliacao.AVALIADO);
                avaliacao.setDataAvaliacao(LocalDateTime.now());
                avaliacaoDAO.atualizar(avaliacao);
            } else {
                System.out.println("Criando nova avaliação");
                avaliacao = new Avaliacao();
                avaliacao.setCliente(clienteLogado);
                avaliacao.setProfissional(servico.getProfissional());
                avaliacao.setServico(servico);
                avaliacao.setEstrelas(estrelas);
                avaliacao.setComentario(comentario != null && !comentario.trim().isEmpty() ? comentario : null);
                avaliacao.setStatus(StatusAvaliacao.AVALIADO);
                avaliacao.setDataAvaliacao(LocalDateTime.now());
                avaliacaoDAO.salvar(avaliacao);
                System.out.println("Avaliação criada com ID: " + avaliacao.getId());
            }

            System.out.println("=== FIM AvaliarServlet ===");
            response.sendRedirect(request.getContextPath() + "/cliente/dashboard?sucesso=Avaliação realizada com sucesso");

        } catch (NumberFormatException e) {
            e.printStackTrace();
            System.out.println("ERRO: NumberFormatException - " + e.getMessage());
            request.setAttribute("erro", "Dados inválidos - verifique os campos do formulário");
            try {
                request.getRequestDispatcher("/WEB-INF/views/cliente/dashboard.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("ERRO: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            request.setAttribute("erro", "Erro ao processar avaliação: " + e.getMessage());
            try {
                request.getRequestDispatcher("/WEB-INF/views/cliente/dashboard.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}

