package com.senai.vitor.bejogoia.dto;

import java.util.Map;

/**
 * DTO com indicadores agregados de uso e aprendizagem para o painel de Analytics.
 */
public record AnalyticsResumoDTO(
        long totalInteracoes,
        long totalSessoesUnicas,
        long totalAcertos,
        double taxaAcertoPercentual,
        Map<Integer, Long> interacoesPorPeriodo
) {
}
