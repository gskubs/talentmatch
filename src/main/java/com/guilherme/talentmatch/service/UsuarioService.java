package com.guilherme.talentmatch.service;

import com.guilherme.talentmatch.dto.UsuarioRequestDTO;
import com.guilherme.talentmatch.dto.UsuarioResponseDTO;
import com.guilherme.talentmatch.exception.RecursoNaoEncontradoException;
import com.guilherme.talentmatch.exception.RegraDeNegocioException;
import com.guilherme.talentmatch.model.Usuario;
import com.guilherme.talentmatch.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public UsuarioResponseDTO cadastrar(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.email())) {
            throw new RegraDeNegocioException("Já existe um usuário cadastrado com o e-mail: " + dto.email());
        }

        Usuario usuario = new Usuario(
                dto.nome(),
                dto.email(),
                dto.senha(),
                dto.perfil()
        );

        return UsuarioResponseDTO.fromEntity(usuarioRepository.save(usuario));
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado com ID: " + id));
        return UsuarioResponseDTO.fromEntity(usuario);
    }
}