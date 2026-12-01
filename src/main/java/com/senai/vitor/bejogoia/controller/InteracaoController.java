package com.senai.vitor.bejogoia.controller;
import com.senai.vitor.bejogoia.dto.AnalyticsResumoDTO;
import com.senai.vitor.bejogoia.dto.InteracaoRequestDTO;
import com.senai.vitor.bejogoia.dto.InteracaoResponseDTO;
import com.senai.vitor.bejogoia.service.InteracaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Controlador REST responsável pelos endpoints de telemetria e Analytics
 * do Museu Gamificado NeuroQuest Brasil.
 */
@RestController
@RequestMapping("/api/v1/interacoes")
public class InteracaoController {

    private final InteracaoService service;

    public InteracaoController(InteracaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<InteracaoResponseDTO> criar(@Valid @RequestBody InteracaoRequestDTO request) {
        InteracaoResponseDTO criada = service.registrarInteracao(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @GetMapping
    public ResponseEntity<List<InteracaoResponseDTO>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InteracaoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/sessao/{sessaoId}")
    public ResponseEntity<List<InteracaoResponseDTO>> listarPorSessao(@PathVariable String sessaoId) {
        return ResponseEntity.ok(service.listarPorSessao(sessaoId));
    }

    @GetMapping("/analytics/resumo")
    public ResponseEntity<AnalyticsResumoDTO> obterResumoAnalytics() {
        return ResponseEntity.ok(service.gerarResumoAnalytics());
    }
}

