CREATE TABLE usuarios (
                          id BIGSERIAL PRIMARY KEY,
                          nome VARCHAR(120) NOT NULL,
                          email VARCHAR(150) NOT NULL UNIQUE,
                          senha VARCHAR(255) NOT NULL,
                          perfil VARCHAR(30) NOT NULL
);

CREATE TABLE vagas (
                       id BIGSERIAL PRIMARY KEY,
                       titulo VARCHAR(150) NOT NULL,
                       descricao TEXT NOT NULL,
                       requisitos TEXT NOT NULL,
                       salario NUMERIC(10, 2),
                       modalidade VARCHAR(30) NOT NULL,
                       status VARCHAR(30) NOT NULL,
                       data_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE candidatos (
                            id BIGSERIAL PRIMARY KEY,
                            nome VARCHAR(120) NOT NULL,
                            email VARCHAR(150) NOT NULL UNIQUE,
                            telefone VARCHAR(30),
                            linkedin_url VARCHAR(255),
                            resumo_curriculo TEXT NOT NULL,
                            data_cadastro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE candidaturas (
                              id BIGSERIAL PRIMARY KEY,
                              vaga_id BIGINT NOT NULL REFERENCES vagas(id),
                              candidato_id BIGINT NOT NULL REFERENCES candidatos(id),
                              status VARCHAR(30) NOT NULL,
                              score_ia INTEGER,
                              parecer_ia TEXT,
                              data_candidatura TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              CONSTRAINT uk_vaga_candidato UNIQUE (vaga_id, candidato_id)
);