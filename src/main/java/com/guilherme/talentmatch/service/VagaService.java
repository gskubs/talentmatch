package com.guilherme.talentmatch.service;

import com.guilherme.talentmatch.dto.VagaRequestDTO;
import com.guilherme.talentmatch.dto.VagaResponseDTO;
import com.guilherme.talentmatch.exception.RecursoNaoEncontradoException;
import com.guilherme.talentmatch.model.Vaga;
import com.guilherme.talentmatch.model.enums.ModalidadeVaga;
import com.guilherme.talentmatch.model.enums.StatusVaga;
import com.guilherme.talentmatch.repository.VagaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VagaService {

    private final VagaRepository vagaRepository;

    public VagaService(VagaRepository vagaRepository) {
        this.vagaRepository = vagaRepository;
    }

    @Transactional
    public VagaResponseDTO criar(VagaRequestDTO dto) {
        Vaga vaga = new Vaga();
        vaga.setTitulo(dto.titulo());
        vaga.setDescricao(dto.descricao());
        vaga.setRequisitos(dto.requisitos());
        vaga.setSalario(dto.salario());
        vaga.setModalidade(dto.modalidade());
        vaga.setStatus(StatusVaga.ABERTA);

        return VagaResponseDTO.fromEntity(vagaRepository.save(vaga));
    }

    @Transactional(readOnly = true)
    public Page<VagaResponseDTO> listar(StatusVaga status, ModalidadeVaga modalidade, Pageable pageable) {
        StatusVaga statusFiltro = (status != null) ? status : StatusVaga.ABERTA;

        Page<Vaga> pagina = (modalidade != null)
                ? vagaRepository.findByStatusAndModalidade(statusFiltro, modalidade, pageable)
                : vagaRepository.findByStatus(statusFiltro, pageable);

        return pagina.map(VagaResponseDTO::fromEntity);
    }

    @Transactional(readOnly = true)
    public VagaResponseDTO buscarPorId(Long id) {
        Vaga vaga = vagaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Vaga não encontrada com ID: " + id));
        return VagaResponseDTO.fromEntity(vaga);
    }

    @Transactional
    public VagaResponseDTO atualizarStatus(Long id, StatusVaga novoStatus) {
        Vaga vaga = vagaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Vaga não encontrada com ID: " + id));
        vaga.setStatus(novoStatus);
        return VagaResponseDTO.fromEntity(vagaRepository.save(vaga));
    }
}