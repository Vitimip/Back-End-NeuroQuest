package com.senai.vitor.bejogoia.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade JPA que representa cada evento de telemetria registrado pelo visitante
 * no jogo NeuroQuest Brasil, estruturada para futuras análises em Analytics.
 */
@Entity
@Table(name = "TB_INTERACOES")
public class Interacao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "sessao_id", nullable = false, length = 64)
    private String sessaoId;

    /**
     * 0 = Sítio da Computação (Área Externa)
     * 1 a 5 = As 5 Eras Históricas da IA
     * 6 = Sala Especial do Brasil
     */
    @Column(name = "periodo_historico", nullable = false)
    private Integer periodoHistorico;

    @Column(name = "eixo_tematico", nullable = false, length = 60)
    private String eixoTematico;

    @Column(name = "abordagem", nullable = false, length = 60)
    private String abordagem;

    @Column(name = "tipo_evento", nullable = false, length = 80)
    private String tipoEvento;

    @Column(name = "acertou", nullable = false)
    private Boolean acertou;

    @Column(name = "pontuacao_atual", nullable = false)
    private Integer pontuacaoAtual;

    @Column(name = "detalhes_json", columnDefinition = "TEXT")
    private String detalhesJson;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    public Interacao() {
    }

    @PrePersist
    public void prePersist() {
        if (this.dataHora == null) {
            this.dataHora = LocalDateTime.now();
        }
        if (this.eixoTematico == null || this.eixoTematico.isBlank()) {
            this.eixoTematico = "INTELIGENCIA_ARTIFICIAL";
        }
        if (this.abordagem == null || this.abordagem.isBlank()) {
            this.abordagem = "MUSEU_GAMIFICADO";
        }
    }

    // Getters e Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getSessaoId() { return sessaoId; }
    public void setSessaoId(String sessaoId) { this.sessaoId = sessaoId; }

    public Integer getPeriodoHistorico() { return periodoHistorico; }
    public void setPeriodoHistorico(Integer periodoHistorico) { this.periodoHistorico = periodoHistorico; }

    public String getEixoTematico() { return eixoTematico; }
    public void setEixoTematico(String eixoTematico) { this.eixoTematico = eixoTematico; }

    public String getAbordagem() { return abordagem; }
    public void setAbordagem(String abordagem) { this.abordagem = abordagem; }

    public String getTipoEvento() { return tipoEvento; }
    public void setTipoEvento(String tipoEvento) { this.tipoEvento = tipoEvento; }

    public Boolean getAcertou() { return acertou; }
    public void setAcertou(Boolean acertou) { this.acertou = acertou; }

    public Integer getPontuacaoAtual() { return pontuacaoAtual; }
    public void setPontuacaoAtual(Integer pontuacaoAtual) { this.pontuacaoAtual = pontuacaoAtual; }

    public String getDetalhesJson() { return detalhesJson; }
    public void setDetalhesJson(String detalhesJson) { this.detalhesJson = detalhesJson; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}

