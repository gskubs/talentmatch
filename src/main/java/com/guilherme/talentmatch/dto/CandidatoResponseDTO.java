package com.guilherme.talentmatch.dto;

import com.guilherme.talentmatch.model.Candidato;
import java.time.LocalDateTime;

public record CandidatoResponseDTO(
        Long id,
        String nome,
        String email,
        String telefone,
        String linkedinUrl,
        String resumoCurriculo,
        LocalDateTime dataCadastro
) {
    public static CandidatoResponseDTO fromEntity(Candidato candidato) {
        return new CandidatoResponseDTO(
                candidato.getId(),
                candidato.getNome(),
                candidato.getEmail(),
                candidato.getTelefone(),
                candidato.getLinkedinUrl(),
                candidato.getResumoCurriculo(),
                candidato.getDataCadastro()
        );
    }
}