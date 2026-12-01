package com.senai.vitor.bejogoia;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.senai.vitor.bejogoia.dto.InteracaoRequestDTO;
import com.senai.vitor.bejogoia.dto.InteracaoResponseDTO;
import com.senai.vitor.bejogoia.entity.Interacao;
import com.senai.vitor.bejogoia.repository.InteracaoRepository;
import com.senai.vitor.bejogoia.service.InteracaoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes Unitários (JUnit 5 + Mockito) para a disciplina de Teste de Software.
 * Valida o registro correto de telemetria e o bloqueio de entradas inválidas.
 */
@ExtendWith(MockitoExtension.class)
class InteracaoServiceTest {

    @Mock
    private InteracaoRepository repository;

    private InteracaoService service;

    @BeforeEach
    void setUp() {
        service = new InteracaoService(repository, new ObjectMapper());
    }

    @Test
    @DisplayName("Teste Unitário 1: Deve registrar interação válida e retornar DTO persistido")
    void deveRegistrarInteracaoValidaComSucesso() {
        InteracaoRequestDTO request = new InteracaoRequestDTO();
        request.setSessaoId("SES-PI2026");
        request.setPeriodoHistorico(6);
        request.setTipoEvento("CONCLUIU_MINIGAME_PORTA");
        request.setAcertou(true);
        request.setPontuacaoAtual(900);
        request.setDetalhes(Map.of("sala", "Protagonismo Brasileiro na IA"));

        Interacao entidadeSalva = new Interacao();
        entidadeSalva.setId(UUID.randomUUID());
        entidadeSalva.setSessaoId("SES-PI2026");
        entidadeSalva.setPeriodoHistorico(6);
        entidadeSalva.setEixoTematico("INTELIGENCIA_ARTIFICIAL");
        entidadeSalva.setAbordagem("MUSEU_GAMIFICADO");
        entidadeSalva.setTipoEvento("CONCLUIU_MINIGAME_PORTA");
        entidadeSalva.setAcertou(true);
        entidadeSalva.setPontuacaoAtual(900);
        entidadeSalva.setDetalhesJson("{\"sala\":\"Protagonismo Brasileiro na IA\"}");
        entidadeSalva.setDataHora(LocalDateTime.now());

        when(repository.save(any(Interacao.class))).thenReturn(entidadeSalva);

        InteracaoResponseDTO response = service.registrarInteracao(request);

        assertNotNull(response);
        assertEquals("SES-PI2026", response.sessaoId());
        assertEquals(6, response.periodoHistorico());
        assertTrue(response.acertou());
        assertEquals(900, response.pontuacaoAtual());
        verify(repository, times(1)).save(any(Interacao.class));
    }

    @Test
    @DisplayName("Teste Unitário 2: Deve lançar IllegalArgumentException quando período histórico for inválido")
    void deveLancarExcecaoQuandoPeriodoHistoricoForInvalido() {
        InteracaoRequestDTO requestInvalido = new InteracaoRequestDTO();
        requestInvalido.setSessaoId("SES-PI2026");
        requestInvalido.setPeriodoHistorico(9); // Período inexistente (válido: 0 a 6)
        requestInvalido.setTipoEvento("ENTROU_SALA");
        requestInvalido.setAcertou(true);
        requestInvalido.setPontuacaoAtual(0);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.registrarInteracao(requestInvalido)
        );

        assertTrue(ex.getMessage().contains("período histórico"));
        verify(repository, never()).save(any());
    }
}

