# Talent Match — API de Triagem Técnica e Ranqueamento com IA

API REST desenvolvida em **Java 21** e **Spring Boot** para gestão de vagas, candidatos e candidaturas, integrada ao **Google Gemini** via **Spring AI** para avaliação automatizada de aderência técnica, atribuição de score (`0` a `100`) e geração de parecer estruturado em linguagem natural.

---

## Funcionalidades Principais

* **Gestão de Vagas:** Criação, consulta paginada com filtros dinâmicos (`status` e `modalidade`) e atualização de ciclo de vida (`ABERTA`, `PAUSADA`, `ENCERRADA`).
* **Banco de Talentos:** Cadastro e consulta de candidatos com validação de unicidade de e-mail.
* **Triagem Automatizada com IA:** Ao submeter uma candidatura, o sistema envia os requisitos da vaga e o resumo do currículo para o **Google Gemini**, convertendo a resposta do modelo diretamente em um objeto Java tipado (*Structured Outputs*).
* **Ranqueamento por Aderência:** Listagem das candidaturas de uma vaga ordenadas de forma decrescente pelo `scoreIa` calculado.
* **Controle de Funil e Usuários:** Gestão de etapas do processo seletivo (`TRIAGEM`, `ENTREVISTA`, `PROPOSTA`, `APROVADO`, `REPROVADO`) e perfis de acesso (`ADMIN`, `RECRUITER`).
* **Consistência e Segurança:** Migrations versionadas com Flyway, validação estrita de schema pelo Hibernate (`validate`) e tratamento centralizado de exceções HTTP.

---

## Stack Tecnológica

* **Linguagem:** Java 21 (Records, Text Blocks, Streams)
* **Framework:** Spring Boot 4.2.0 (Spring Web, Spring Data JPA, Bean Validation)
* **Inteligência Artificial:** Spring AI (`spring-ai-starter-model-google-genai` — modelo `gemini-3.8-flash`)
* **Banco de Dados & Migrations:** PostgreSQL e Flyway
* **Build:** Maven Wrapper (`mvnw`)

---

## Arquitetura do Projeto

```text
src/main/java/com/guilherme/talentmatch
├── controller      # Endpoints REST e validação de entrada (@Valid)
├── dto             # Contratos imutáveis de Request, Response e saída estruturada da IA (Records)
├── exception       # Exceções de domínio e GlobalExceptionHandler (@RestControllerAdvice)
├── model           # Entidades JPA mapeadas para o PostgreSQL
│   └── enums       # Tipagem forte de status, perfis e modalidades
├── repository      # Interfaces Spring Data JPA com consultas derivadas
└── service         # Regras de negócio e integração com o Gemini (TriagemIAService)

src/main/resources
├── db/migration    # Scripts SQL versionados pelo Flyway (V1__create_tables.sql)
└── application.properties
```

---

## Pré-requisitos e Execução Local

1. **Requisitos:**
    * JDK 21 instalado
    * PostgreSQL em execução na porta `5432` com um banco de dados chamado `talentmatch`
    * Chave de API ativa do Google AI Studio (`GEMINI_API_KEY`)

2. **Configurar variáveis de ambiente:**
   Defina as variáveis na sua IDE (*Edit Configurations*) ou no terminal antes de iniciar:
   ```powershell
   $env:GEMINI_API_KEY="sua_chave_google_ai_studio"
   $env:DB_PASSWORD="postgres"
   ```

3. **Executar a aplicação:**
   Na raiz do projeto, utilize o Maven Wrapper:
   ```powershell
   ./mvnw spring-boot:run
   ```
   O Flyway aplicará automaticamente a migration `V1__create_tables.sql` e a API ficará disponível em `http://localhost:8080`.

---

## Endpoints da API (`/api/v1`)

### Vagas (`/api/v1/vagas`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/v1/vagas` | Cadastra uma nova vaga (status inicial `ABERTA`) |
| `GET` | `/api/v1/vagas` | Lista vagas paginadas (filtros opcionais: `?status=&modalidade=`) |
| `GET` | `/api/v1/vagas/{id}` | Busca detalhes de uma vaga por ID |
| `PATCH` | `/api/v1/vagas/{id}/status?status=PAUSADA` | Atualiza o status da vaga |

### Candidatos (`/api/v1/candidatos`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/v1/candidatos` | Cadastra um novo candidato no banco de talentos |
| `GET` | `/api/v1/candidatos` | Lista todos os candidatos cadastrados |
| `GET` | `/api/v1/candidatos/{id}` | Busca detalhes de um candidato por ID |

### Candidaturas e Triagem IA (`/api/v1/candidaturas`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/v1/candidaturas` | Inscreve candidato na vaga e executa a avaliação com o Gemini |
| `GET` | `/api/v1/candidaturas/vaga/{vagaId}/ranking` | Retorna os candidatos da vaga ordenados pelo maior `scoreIa` |
| `PATCH` | `/api/v1/candidaturas/{id}/status` | Atualiza a etapa da candidatura no funil |

### Usuários (`/api/v1/usuarios`)
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/v1/usuarios` | Cadastra um recrutador ou administrador |
| `GET` | `/api/v1/usuarios` | Lista todos os usuários |
| `GET` | `/api/v1/usuarios/{id}` | Busca usuário por ID |

---

## Exemplo de Fluxo (PowerShell)

**1. Submeter uma candidatura para avaliação da IA (`POST /api/v1/candidaturas`):**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/v1/candidaturas" `
  -Method Post `
  -ContentType "application/json" `
  -Body '{"vagaId": 1, "candidatoId": 1}'
```

**Resposta (`201 Created`):**
```json
{
  "id": 1,
  "vagaId": 1,
  "tituloVaga": "Desenvolvedor Back-end Java Pleno",
  "candidatoId": 1,
  "nomeCandidato": "Ana Silva",
  "status": "TRIAGEM",
  "scoreIa": 92,
  "parecerIa": "Candidata possui sólida experiência em Java, Spring Boot, PostgreSQL e testes unitários com JUnit 5, atendendo integralmente aos requisitos técnicos da posição.",
  "dataCandidatura": "2026-12-08T15:40:12.410"
}
```

---

## Tratamento Padronizado de Erros

Todas as falhas de validação (`400`), violações de regra de negócio (`400`) ou recursos inexistentes (`404`) são interceptadas pelo `GlobalExceptionHandler` e retornam um contrato uniforme:

```json
{
  "timestamp": "2026-12-08T15:41:32.041",
  "status": 400,
  "erro": "Violação de regra de negócio",
  "mensagem": "Este candidato já está inscrito nesta vaga.",
  "caminho": "/api/v1/candidaturas",
  "detalhes": []
}
```