package com.guilherme.talentmatch.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErroPadraoDTO(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho,
        List<String> detalhes
) {}