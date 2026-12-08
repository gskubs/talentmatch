package com.guilherme.talentmatch.controller;

import com.guilherme.talentmatch.dto.AtualizarStatusCandidaturaDTO;
import com.guilherme.talentmatch.dto.CandidaturaRequestDTO;
import com.guilherme.talentmatch.dto.CandidaturaResponseDTO;
import com.guilherme.talentmatch.service.CandidaturaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/candidaturas")
public class CandidaturaController {

    private final CandidaturaService candidaturaService;

    public CandidaturaController(CandidaturaService candidaturaService) {
        this.candidaturaService = candidaturaService;
    }

    @PostMapping
    public ResponseEntity<CandidaturaResponseDTO> candidatar(
            @Valid @RequestBody CandidaturaRequestDTO dto,
            UriComponentsBuilder uriBuilder) {
        CandidaturaResponseDTO criada = candidaturaService.candidatar(dto);
        URI uri = uriBuilder.path("/api/v1/candidaturas/{id}").buildAndExpand(criada.id()).toUri();
        return ResponseEntity.created(uri).body(criada);
    }

    @GetMapping("/vaga/{vagaId}/ranking")
    public ResponseEntity<List<CandidaturaResponseDTO>> listarRankingPorVaga(@PathVariable Long vagaId) {
        return ResponseEntity.ok(candidaturaService.listarRankingPorVaga(vagaId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<CandidaturaResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @Valid @RequestBody AtualizarStatusCandidaturaDTO dto) {
        return ResponseEntity.ok(candidaturaService.atualizarStatus(id, dto));
    }
}