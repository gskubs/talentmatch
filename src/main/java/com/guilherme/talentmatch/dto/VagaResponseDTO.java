package com.guilherme.talentmatch.dto;

import com.guilherme.talentmatch.model.Vaga;
import com.guilherme.talentmatch.model.enums.ModalidadeVaga;
import com.guilherme.talentmatch.model.enums.StatusVaga;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VagaResponseDTO(
        Long id,
        String titulo,
        String descricao,
        String requisitos,
        BigDecimal salario,
        ModalidadeVaga modalidade,
        StatusVaga status,
        LocalDateTime dataCriacao
) {
    public static VagaResponseDTO fromEntity(Vaga vaga) {
        return new VagaResponseDTO(
                vaga.getId(),
                vaga.getTitulo(),
                vaga.getDescricao(),
                vaga.getRequisitos(),
                vaga.getSalario(),
                vaga.getModalidade(),
                vaga.getStatus(),
                vaga.getDataCriacao()
        );
    }
}