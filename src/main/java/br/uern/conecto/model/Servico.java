package br.uern.conecto.model;

import br.uern.conecto.util.StatusServico;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "servicos")
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "profissional_id")
    private Profissional profissional;

    @ManyToOne
    @JoinColumn(name = "especialidade_id")
    private Especialidade especialidade;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private StatusServico status = StatusServico.SOLICITADO;

    @Column(name = "contador_recusas")
    private Integer contadorRecusas = 0;

    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "servico_profissionais_recusados",
            joinColumns = @JoinColumn(name = "servico_id"))
    @Column(name = "profissional_id")
    private Set<Long> profissionaisRecusados = new HashSet<>();

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToOne(mappedBy = "servico", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Orcamento orcamento;

    @OneToOne(mappedBy = "servico", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Pagamento pagamento;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Profissional getProfissional() { return profissional; }
    public void setProfissional(Profissional profissional) { this.profissional = profissional; }

    public Especialidade getEspecialidade() { return especialidade; }
    public void setEspecialidade(Especialidade especialidade) { this.especialidade = especialidade; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public StatusServico getStatus() { return status; }
    public void setStatus(StatusServico status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public Orcamento getOrcamento() { return orcamento; }
    public void setOrcamento(Orcamento orcamento) { this.orcamento = orcamento; }

    public Pagamento getPagamento() { return pagamento; }
    public void setPagamento(Pagamento pagamento) { this.pagamento = pagamento; }

    public Integer getContadorRecusas() { return contadorRecusas != null ? contadorRecusas : 0; }
    public void setContadorRecusas(Integer contadorRecusas) { this.contadorRecusas = contadorRecusas; }

    public void incrementarRecusas() { this.contadorRecusas = getContadorRecusas() + 1; }

    public Set<Long> getProfissionaisRecusados() { return profissionaisRecusados; }
    public void setProfissionaisRecusados(Set<Long> profissionaisRecusados) { this.profissionaisRecusados = profissionaisRecusados; }

    public void adicionarProfissionalRecusado(Long profissionalId) {
        if (this.profissionaisRecusados == null) {
            this.profissionaisRecusados = new HashSet<>();
        }
        this.profissionaisRecusados.add(profissionalId);
    }
}
