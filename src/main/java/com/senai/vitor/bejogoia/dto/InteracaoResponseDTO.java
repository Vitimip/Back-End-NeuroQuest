package com.senai.vitor.bejogoia.dto;

import br.edu.senaifatesg.neuroquest.model.Interacao;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO de resposta padronizado da API REST.
 */
public record InteracaoResponseDTO(
        UUID id,
        String sessaoId,
        Integer periodoHistorico,
        String eixoTematico,
        String abordagem,
        String tipoEvento,
        Boolean acertou,
        Integer pontuacaoAtual,
        String detalhesJson,
        LocalDateTime dataHora
) {
    public static InteracaoResponseDTO fromEntity(Interacao entity) {
        return new InteracaoResponseDTO(
                entity.getId(),
                entity.getSessaoId(),
                entity.getPeriodoHistorico(),
                entity.getEixoTematico(),
                entity.getAbordagem(),
                entity.getTipoEvento(),
                entity.getAcertou(),
                entity.getPontuacaoAtual(),
                entity.getDetalhesJson(),
                entity.getDataHora()
        );
    }
}
