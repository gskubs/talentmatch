// VagaRequestDTO.java
package com.guilherme.talentmatch.dto;

import com.guilherme.talentmatch.model.enums.ModalidadeVaga;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record VagaRequestDTO(
        @NotBlank(message = "O título da vaga é obrigatório")
        @Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
        String titulo,

        @NotBlank(message = "A descrição da vaga é obrigatória")
        String descricao,

        @NotBlank(message = "Os requisitos da vaga são obrigatórios")
        String requisitos,

        @Positive(message = "O salário deve ser maior que zero")
        BigDecimal salario,

        @NotNull(message = "A modalidade da vaga é obrigatória")
        ModalidadeVaga modalidade
) {}