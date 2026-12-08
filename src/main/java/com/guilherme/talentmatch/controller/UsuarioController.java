package com.guilherme.talentmatch.controller;

import com.guilherme.talentmatch.dto.UsuarioRequestDTO;
import com.guilherme.talentmatch.dto.UsuarioResponseDTO;
import com.guilherme.talentmatch.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> cadastrar(
            @Valid @RequestBody UsuarioRequestDTO dto,
            UriComponentsBuilder uriBuilder) {
        UsuarioResponseDTO cadastrado = usuarioService.cadastrar(dto);
        URI uri = uriBuilder.path("/api/v1/usuarios/{id}").buildAndExpand(cadastrado.id()).toUri();
        return ResponseEntity.created(uri).body(cadastrado);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }
}