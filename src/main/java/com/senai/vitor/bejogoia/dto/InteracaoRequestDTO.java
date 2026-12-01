package com.senai.vitor.bejogoia.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

/**
 * DTO de entrada para registro de interações enviadas pelo front-end (App/Web).
 */
public class InteracaoRequestDTO {

    @NotBlank(message = "O identificador da sessão (sessaoId) é obrigatório.")
    private String sessaoId;

    @NotNull(message = "O período histórico (0 a 6) é obrigatório.")
    @Min(value = 0, message = "O período histórico mínimo é 0 (Sítio da IA).")
    @Max(value = 6, message = "O período histórico máximo é 6 (Sala Especial Brasil).")
    private Integer periodoHistorico;

    private String eixoTematico = "INTELIGENCIA_ARTIFICIAL";

    private String abordagem = "MUSEU_GAMIFICADO";

    @NotBlank(message = "O tipo de evento (tipoEvento) é obrigatório.")
    private String tipoEvento;

    @NotNull(message = "O campo acertou (true/false) é obrigatório.")
    private Boolean acertou;

    @NotNull(message = "A pontuação atual é obrigatória.")
    @Min(value = 0, message = "A pontuação não pode ser negativa.")
    private Integer pontuacaoAtual;

    private Map<String, Object> detalhes;

    private String dataHora;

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

    public Map<String, Object> getDetalhes() { return detalhes; }
    public void setDetalhes(Map<String, Object> detalhes) { this.detalhes = detalhes; }

    public String getDataHora() { return dataHora; }
    public void setDataHora(String dataHora) { this.dataHora = dataHora; }
}
