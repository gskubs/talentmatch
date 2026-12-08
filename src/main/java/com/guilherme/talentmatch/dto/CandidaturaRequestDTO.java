package com.guilherme.talentmatch.dto;

import jakarta.validation.constraints.NotNull;

public record CandidaturaRequestDTO(
        @NotNull(message = "O ID da vaga é obrigatório")
        Long vagaId,

        @NotNull(message = "O ID do candidato é obrigatório")
        Long candidatoId
) {}