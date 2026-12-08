package com.guilherme.talentmatch.service;

import com.guilherme.talentmatch.dto.AnaliseTriagemDTO;
import com.guilherme.talentmatch.exception.RegraDeNegocioException;
import com.guilherme.talentmatch.model.Candidato;
import com.guilherme.talentmatch.model.Vaga;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class TriagemIAService {

    private final ChatClient chatClient;

    public TriagemIAService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public AnaliseTriagemDTO avaliarCandidato(Vaga vaga, Candidato candidato) {
        String systemPrompt = """
            Você é um especialista sênior em Recrutamento Técnico e People Analytics.
            Avalie a aderência entre o currículo do candidato e os requisitos da vaga.
            Regras para resposta:
            - score: número inteiro de 0 a 100 representando o percentual de compatibilidade técnica e experiência.
            - parecer: análise objetiva em português (máximo 3 frases) destacando pontos fortes e eventuais lacunas.
            """;

        String userPrompt = """
            VAGA: %s
            DESCRIÇÃO: %s
            REQUISITOS: %s

            CANDIDATO: %s
            CURRÍCULO: %s
            """.formatted(
                vaga.getTitulo(),
                vaga.getDescricao(),
                vaga.getRequisitos(),
                candidato.getNome(),
                candidato.getResumoCurriculo()
        );

        try {
            AnaliseTriagemDTO resultado = chatClient.prompt()
                    .system(systemPrompt)
                    .user(userPrompt)
                    .call()
                    .entity(AnaliseTriagemDTO.class);

            if (resultado == null || resultado.score() == null) {
                throw new RegraDeNegocioException("A IA não retornou uma avaliação válida.");
            }

            int scoreNormalizado = Math.max(0, Math.min(100, resultado.score()));
            return new AnaliseTriagemDTO(scoreNormalizado, resultado.parecer());

        } catch (RegraDeNegocioException ex) {
            throw ex;
        } catch (Exception ex) {
            String detalhe = (ex.getCause() != null) ? ex.getCause().getMessage() : ex.getMessage();
            throw new RegraDeNegocioException("Falha ao processar triagem com IA: " + detalhe);
        }
    }
}