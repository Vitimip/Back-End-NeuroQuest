package com.senai.vitor.bejogoia.service;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.senai.vitor.bejogoia.dto.AnalyticsResumoDTO;
import com.senai.vitor.bejogoia.dto.InteracaoRequestDTO;
import com.senai.vitor.bejogoia.dto.InteracaoResponseDTO;
import com.senai.vitor.bejogoia.entity.Interacao;
import com.senai.vitor.bejogoia.repository.InteracaoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Camada de regras de negócio responsável por validar, converter e persistir
 * as interações do jogo NeuroQuest Brasil.
 */
@Service
public class InteracaoService {

    private final InteracaoRepository repository;
    private final ObjectMapper objectMapper;

    public InteracaoService(InteracaoRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public InteracaoResponseDTO registrarInteracao(InteracaoRequestDTO dto) {
        if (dto == null || dto.getSessaoId() == null || dto.getSessaoId().isBlank()) {
            throw new IllegalArgumentException("O identificador da sessão é obrigatório.");
        }
        if (dto.getPeriodoHistorico() == null || dto.getPeriodoHistorico() < 0 || dto.getPeriodoHistorico() > 6) {
            throw new IllegalArgumentException("O período histórico deve estar entre 0 e 6.");
        }

        Interacao entity = new Interacao();
        entity.setSessaoId(dto.getSessaoId().trim());
        entity.setPeriodoHistorico(dto.getPeriodoHistorico());
        entity.setEixoTematico(
                dto.getEixoTematico() != null && !dto.getEixoTematico().isBlank()
                        ? dto.getEixoTematico().trim()
                        : "INTELIGENCIA_ARTIFICIAL"
        );
        entity.setAbordagem(
                dto.getAbordagem() != null && !dto.getAbordagem().isBlank()
                        ? dto.getAbordagem().trim()
                        : "MUSEU_GAMIFICADO"
        );
        entity.setTipoEvento(dto.getTipoEvento().trim());
        entity.setAcertou(dto.getAcertou());
        entity.setPontuacaoAtual(dto.getPontuacaoAtual());
        entity.setDetalhesJson(serializarDetalhes(dto.getDetalhes()));
        entity.setDataHora(parseDataHora(dto.getDataHora()));

        Interacao salva = repository.save(entity);
        return InteracaoResponseDTO.fromEntity(salva);
    }

    @Transactional(readOnly = true)
    public List<InteracaoResponseDTO> listarTodas() {
        return repository.findAll()
                .stream()
                .map(InteracaoResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public InteracaoResponseDTO buscarPorId(UUID id) {
        Interacao interacao = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Interação não encontrada para o ID: " + id));
        return InteracaoResponseDTO.fromEntity(interacao);
    }

    @Transactional(readOnly = true)
    public List<InteracaoResponseDTO> listarPorSessao(String sessaoId) {
        return repository.findBySessaoIdOrderByDataHoraAsc(sessaoId)
                .stream()
                .map(InteracaoResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public AnalyticsResumoDTO gerarResumoAnalytics() {
        List<Interacao> todas = repository.findAll();
        long total = todas.size();
        long sessoes = repository.countDistinctSessoes();
        long acertos = repository.countByAcertouTrue();
        double taxaAcerto = total == 0 ? 0.0 : Math.round((acertos * 10000.0) / total) / 100.0;

        Map<Integer, Long> porPeriodo = new LinkedHashMap<>();
        for (int p = 0; p <= 6; p++) {
            final int periodoAtual = p;
            long qtd = todas.stream().filter(i -> i.getPeriodoHistorico() == periodoAtual).count();
            porPeriodo.put(periodoAtual, qtd);
        }

        return new AnalyticsResumoDTO(total, sessoes, acertos, taxaAcerto, porPeriodo);
    }

    private String serializarDetalhes(Map<String, Object> detalhes) {
        if (detalhes == null || detalhes.isEmpty()) {
            return "{}";
        }
        try {
            return objectMapper.writeValueAsString(detalhes);
        } catch (JsonProcessingException e) {
            return "{}";
        }
    }

    private LocalDateTime parseDataHora(String dataHoraIso) {
        if (dataHoraIso == null || dataHoraIso.isBlank()) {
            return LocalDateTime.now();
        }
        try {
            return OffsetDateTime.parse(dataHoraIso).toLocalDateTime();
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }
}

