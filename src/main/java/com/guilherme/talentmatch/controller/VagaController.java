package com.guilherme.talentmatch.controller;

import com.guilherme.talentmatch.dto.VagaRequestDTO;
import com.guilherme.talentmatch.dto.VagaResponseDTO;
import com.guilherme.talentmatch.model.enums.ModalidadeVaga;
import com.guilherme.talentmatch.model.enums.StatusVaga;
import com.guilherme.talentmatch.service.VagaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/vagas")
public class VagaController {

    private final VagaService vagaService;

    public VagaController(VagaService vagaService) {
        this.vagaService = vagaService;
    }

    @PostMapping
    public ResponseEntity<VagaResponseDTO> criar(
            @Valid @RequestBody VagaRequestDTO dto,
            UriComponentsBuilder uriBuilder) {
        VagaResponseDTO criada = vagaService.criar(dto);
        URI uri = uriBuilder.path("/api/v1/vagas/{id}").buildAndExpand(criada.id()).toUri();
        return ResponseEntity.created(uri).body(criada);
    }

    @GetMapping
    public ResponseEntity<Page<VagaResponseDTO>> listar(
            @RequestParam(required = false) StatusVaga status,
            @RequestParam(required = false) ModalidadeVaga modalidade,
            @PageableDefault(size = 10, sort = "dataCriacao", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(vagaService.listar(status, modalidade, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VagaResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(vagaService.buscarPorId(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<VagaResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusVaga status) {
        return ResponseEntity.ok(vagaService.atualizarStatus(id, status));
    }
}