package br.uern.conecto.listener;

import br.uern.conecto.dao.EspecialidadeDAO;
import br.uern.conecto.model.Especialidade;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.util.List;

public class InitializerListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            
            initializeEspecialidades();
            System.out.println("✓ Aplicação Conecto iniciada com sucesso!");
        } catch (Exception e) {
            System.err.println("✗ Erro ao inicializar a aplicação: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void initializeEspecialidades() {
        try {
            EspecialidadeDAO dao = new EspecialidadeDAO();
            List<Especialidade> existentes = dao.listarTodas();
            
            if (existentes == null || existentes.isEmpty()) {
                System.out.println("Criando especialidades padrão...");
                
                String[] especialidades = {
                    "Encanamento",
                    "Eletricidade",
                    "Limpeza",
                    "Jardinagem",
                    "Manutenção de AR",
                    "Conserto de Geladeira",
                    "Conserto de Fogão",
                    "Pintura",
                    "Carpintaria",
                    "Reparo de Telhado",
                    "Instalação de Piso",
                    "Manutenção de Computador"
                };
                
                for (String nome : especialidades) {
                    Especialidade e = new Especialidade();
                    e.setNome(nome);
                    dao.salvar(e);
                    System.out.println("  ✓ " + nome);
                }
            }
        } catch (Exception e) {
            System.err.println("Aviso: Erro ao inicializar especialidades (pode ser primeira vez): " + e.getMessage());
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Aplicação Conecto finalizada.");
    }
}
