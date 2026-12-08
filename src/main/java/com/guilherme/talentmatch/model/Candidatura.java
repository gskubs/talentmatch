package com.guilherme.talentmatch.model;

import com.guilherme.talentmatch.model.enums.StatusCandidatura;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "candidaturas",
        uniqueConstraints = @UniqueConstraint(name = "uk_vaga_candidato", columnNames = {"vaga_id", "candidato_id"})
)
public class Candidatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vaga_id", nullable = false)
    private Vaga vaga;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidato_id", nullable = false)
    private Candidato candidato;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusCandidatura status;

    @Column(name = "score_ia")
    private Integer scoreIa;

    @Column(name = "parecer_ia", columnDefinition = "TEXT")
    private String parecerIa;

    @Column(name = "data_candidatura", nullable = false, updatable = false)
    private LocalDateTime dataCandidatura;

    public Candidatura() {}

    @PrePersist
    public void prePersist() {
        if (this.dataCandidatura == null) {
            this.dataCandidatura = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = StatusCandidatura.TRIAGEM;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Vaga getVaga() { return vaga; }
    public void setVaga(Vaga vaga) { this.vaga = vaga; }

    public Candidato getCandidato() { return candidato; }
    public void setCandidato(Candidato candidato) { this.candidato = candidato; }

    public StatusCandidatura getStatus() { return status; }
    public void setStatus(StatusCandidatura status) { this.status = status; }

    public Integer getScoreIa() { return scoreIa; }
    public void setScoreIa(Integer scoreIa) { this.scoreIa = scoreIa; }

    public String getParecerIa() { return parecerIa; }
    public void setParecerIa(String parecerIa) { this.parecerIa = parecerIa; }

    public LocalDateTime getDataCandidatura() { return dataCandidatura; }
    public void setDataCandidatura(LocalDateTime dataCandidatura) { this.dataCandidatura = dataCandidatura; }
}