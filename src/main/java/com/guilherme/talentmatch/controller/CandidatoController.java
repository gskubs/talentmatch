package com.guilherme.talentmatch.controller;

import com.guilherme.talentmatch.dto.CandidatoRequestDTO;
import com.guilherme.talentmatch.dto.CandidatoResponseDTO;
import com.guilherme.talentmatch.service.CandidatoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/candidatos")
public class CandidatoController {

    private final CandidatoService candidatoService;

    public CandidatoController(CandidatoService candidatoService) {
        this.candidatoService = candidatoService;
    }

    @PostMapping
    public ResponseEntity<CandidatoResponseDTO> cadastrar(
            @Valid @RequestBody CandidatoRequestDTO dto,
            UriComponentsBuilder uriBuilder) {
        CandidatoResponseDTO cadastrado = candidatoService.cadastrar(dto);
        URI uri = uriBuilder.path("/api/v1/candidatos/{id}").buildAndExpand(cadastrado.id()).toUri();
        return ResponseEntity.created(uri).body(cadastrado);
    }

    @GetMapping
    public ResponseEntity<List<CandidatoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(candidatoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidatoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(candidatoService.buscarPorId(id));
    }
}