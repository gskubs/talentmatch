package com.guilherme.talentmatch.service;

import com.guilherme.talentmatch.dto.CandidatoRequestDTO;
import com.guilherme.talentmatch.dto.CandidatoResponseDTO;
import com.guilherme.talentmatch.exception.RecursoNaoEncontradoException;
import com.guilherme.talentmatch.exception.RegraDeNegocioException;
import com.guilherme.talentmatch.model.Candidato;
import com.guilherme.talentmatch.repository.CandidatoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CandidatoService {

    private final CandidatoRepository candidatoRepository;

    public CandidatoService(CandidatoRepository candidatoRepository) {
        this.candidatoRepository = candidatoRepository;
    }

    @Transactional
    public CandidatoResponseDTO cadastrar(CandidatoRequestDTO dto) {
        if (candidatoRepository.existsByEmail(dto.email())) {
            throw new RegraDeNegocioException("Já existe um candidato cadastrado com o e-mail: " + dto.email());
        }

        Candidato candidato = new Candidato();
        candidato.setNome(dto.nome());
        candidato.setEmail(dto.email());
        candidato.setTelefone(dto.telefone());
        candidato.setLinkedinUrl(dto.linkedinUrl());
        candidato.setResumoCurriculo(dto.resumoCurriculo());

        return CandidatoResponseDTO.fromEntity(candidatoRepository.save(candidato));
    }

    @Transactional(readOnly = true)
    public List<CandidatoResponseDTO> listarTodos() {
        return candidatoRepository.findAll().stream()
                .map(CandidatoResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public CandidatoResponseDTO buscarPorId(Long id) {
        Candidato candidato = candidatoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Candidato não encontrado com ID: " + id));
        return CandidatoResponseDTO.fromEntity(candidato);
    }
}