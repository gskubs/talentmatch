package com.guilherme.talentmatch.dto;

import com.guilherme.talentmatch.model.enums.StatusCandidatura;
import jakarta.validation.constraints.NotNull;

public record AtualizarStatusCandidaturaDTO(
        @NotNull(message = "O novo status da candidatura é obrigatório")
        StatusCandidatura status
) {}