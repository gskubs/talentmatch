package com.guilherme.talentmatch.service;

import com.guilherme.talentmatch.dto.AnaliseTriagemDTO;
import com.guilherme.talentmatch.dto.AtualizarStatusCandidaturaDTO;
import com.guilherme.talentmatch.dto.CandidaturaRequestDTO;
import com.guilherme.talentmatch.dto.CandidaturaResponseDTO;
import com.guilherme.talentmatch.exception.RecursoNaoEncontradoException;
import com.guilherme.talentmatch.exception.RegraDeNegocioException;
import com.guilherme.talentmatch.model.Candidato;
import com.guilherme.talentmatch.model.Candidatura;
import com.guilherme.talentmatch.model.Vaga;
import com.guilherme.talentmatch.model.enums.StatusVaga;
import com.guilherme.talentmatch.repository.CandidatoRepository;
import com.guilherme.talentmatch.repository.CandidaturaRepository;
import com.guilherme.talentmatch.repository.VagaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CandidaturaService {

    private final CandidaturaRepository candidaturaRepository;
    private final VagaRepository vagaRepository;
    private final CandidatoRepository candidatoRepository;
    private final TriagemIAService triagemIAService;

    public CandidaturaService(
            CandidaturaRepository candidaturaRepository,
            VagaRepository vagaRepository,
            CandidatoRepository candidatoRepository,
            TriagemIAService triagemIAService) {
        this.candidaturaRepository = candidaturaRepository;
        this.vagaRepository = vagaRepository;
        this.candidatoRepository = candidatoRepository;
        this.triagemIAService = triagemIAService;
    }

    @Transactional
    public CandidaturaResponseDTO candidatar(CandidaturaRequestDTO dto) {
        Vaga vaga = vagaRepository.findById(dto.vagaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Vaga não encontrada com ID: " + dto.vagaId()));

        if (vaga.getStatus() != StatusVaga.ABERTA) {
            throw new RegraDeNegocioException("Não é possível se candidatar a uma vaga com status " + vaga.getStatus());
        }

        Candidato candidato = candidatoRepository.findById(dto.candidatoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Candidato não encontrado com ID: " + dto.candidatoId()));

        if (candidaturaRepository.existsByVagaIdAndCandidatoId(vaga.getId(), candidato.getId())) {
            throw new RegraDeNegocioException("Este candidato já está inscrito nesta vaga.");
        }

        AnaliseTriagemDTO analise = triagemIAService.avaliarCandidato(vaga, candidato);

        Candidatura candidatura = new Candidatura();
        candidatura.setVaga(vaga);
        candidatura.setCandidato(candidato);
        candidatura.setScoreIa(analise.score());
        candidatura.setParecerIa(analise.parecer());

        return CandidaturaResponseDTO.fromEntity(candidaturaRepository.save(candidatura));
    }

    @Transactional(readOnly = true)
    public List<CandidaturaResponseDTO> listarRankingPorVaga(Long vagaId) {
        if (!vagaRepository.existsById(vagaId)) {
            throw new RecursoNaoEncontradoException("Vaga não encontrada com ID: " + vagaId);
        }

        return candidaturaRepository.findByVagaIdOrderByScoreIaDesc(vagaId).stream()
                .map(CandidaturaResponseDTO::fromEntity)
                .toList();
    }

    @Transactional
    public CandidaturaResponseDTO atualizarStatus(Long id, AtualizarStatusCandidaturaDTO dto) {
        Candidatura candidatura = candidaturaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Candidatura não encontrada com ID: " + id));

        candidatura.setStatus(dto.status());
        return CandidaturaResponseDTO.fromEntity(candidaturaRepository.save(candidatura));
    }
}