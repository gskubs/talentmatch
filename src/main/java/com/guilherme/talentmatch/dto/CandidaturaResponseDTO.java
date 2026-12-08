package com.guilherme.talentmatch.dto;

import com.guilherme.talentmatch.model.Candidatura;
import com.guilherme.talentmatch.model.enums.StatusCandidatura;
import java.time.LocalDateTime;

public record CandidaturaResponseDTO(
        Long id,
        Long vagaId,
        String tituloVaga,
        Long candidatoId,
        String nomeCandidato,
        StatusCandidatura status,
        Integer scoreIa,
        String parecerIa,
        LocalDateTime dataCandidatura
) {
    public static CandidaturaResponseDTO fromEntity(Candidatura candidatura) {
        return new CandidaturaResponseDTO(
                candidatura.getId(),
                candidatura.getVaga().getId(),
                candidatura.getVaga().getTitulo(),
                candidatura.getCandidato().getId(),
                candidatura.getCandidato().getNome(),
                candidatura.getStatus(),
                candidatura.getScoreIa(),
                candidatura.getParecerIa(),
                candidatura.getDataCandidatura()
        );
    }
}