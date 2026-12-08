package com.guilherme.talentmatch.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CandidatoRequestDTO(
        @NotBlank(message = "O nome do candidato é obrigatório")
        @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "Formato de e-mail inválido")
        @Size(max = 150, message = "O e-mail deve ter no máximo 150 caracteres")
        String email,

        @Size(max = 30, message = "O telefone deve ter no máximo 30 caracteres")
        String telefone,

        @Size(max = 255, message = "A URL do LinkedIn deve ter no máximo 255 caracteres")
        String linkedinUrl,

        @NotBlank(message = "O resumo do currículo é obrigatório")
        String resumoCurriculo
) {}