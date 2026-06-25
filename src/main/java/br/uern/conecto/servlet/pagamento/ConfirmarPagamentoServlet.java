package br.uern.conecto.servlet.pagamento;

import br.uern.conecto.dao.*;
import br.uern.conecto.model.*;
import br.uern.conecto.util.StatusAvaliacao;
import br.uern.conecto.util.StatusServico;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ConfirmarPagamentoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("clienteLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        try {
            Cliente clienteLogado = (Cliente) session.getAttribute("clienteLogado");
            Long servicoId = Long.parseLong(req.getParameter("servicoId"));
            
            System.out.println("=== ConfirmarPagamento ===");
            System.out.println("Cliente: " + clienteLogado.getId());
            System.out.println("Serviço: " + servicoId);
            
            ServicoDAO servicoDAO = new ServicoDAO();
            Servico servico = servicoDAO.buscarPorId(servicoId);
            
            if (servico == null) {
                resp.sendRedirect(req.getContextPath() + "/cliente/dashboard?erro=Serviço não encontrado");
                return;
            }
            
            System.out.println("Status atual: " + servico.getStatus());
            
            
            if (!servico.getCliente().getId().equals(clienteLogado.getId())) {
                resp.sendRedirect(req.getContextPath() + "/cliente/dashboard?erro=Acesso negado");
                return;
            }
            
            
            if (!StatusServico.CONCLUIDO.equals(servico.getStatus())) {
                resp.sendRedirect(req.getContextPath() + "/cliente/dashboard?erro=Serviço não está concluído. Status: " + servico.getStatus());
                return;
            }
            
            
            Orcamento orcamento = new OrcamentoDAO().buscarPorServico(servicoId);
            if (orcamento == null) {
                resp.sendRedirect(req.getContextPath() + "/cliente/dashboard?erro=Orçamento não encontrado");
                return;
            }

            BigDecimal valor = orcamento.getValorTotal();
            System.out.println("Valor: " + valor);
            
            
            new PagamentoDAO().confirmarPagamento(servicoId, valor);

            System.out.println("Pagamento confirmado. Criando avaliação...");

            
            if (servico.getProfissional() != null) {
                AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();
                Avaliacao avaliacaoExistente = avaliacaoDAO.findByServicoId(servicoId);

                if (avaliacaoExistente == null) {
                    Avaliacao avaliacao = new Avaliacao();
                    avaliacao.setCliente(clienteLogado);  
                    avaliacao.setProfissional(servico.getProfissional());
                    avaliacao.setServico(servico);
                    avaliacao.setStatus(StatusAvaliacao.PENDENTE);
                    avaliacao.setDataCriacao(LocalDateTime.now());

                    avaliacaoDAO.salvar(avaliacao);
                    System.out.println("Avaliação criada com sucesso");
                } else {
                    System.out.println("Avaliação já existe: " + avaliacaoExistente.getId());
                }
            }

            System.out.println("=== FIM ConfirmarPagamento ===");
            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard?sucesso=Pagamento confirmado com sucesso. Por favor, avalie o técnico.");

        } catch (NumberFormatException e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard?erro=Dados inválidos");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/cliente/dashboard?erro=Erro ao confirmar pagamento: " + e.getMessage());
        }
    }
}
