package com.guilherme.talentmatch.repository;

import com.guilherme.talentmatch.model.Candidatura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {
    boolean existsByVagaIdAndCandidatoId(Long vagaId, Long candidatoId);
    List<Candidatura> findByVagaIdOrderByScoreIaDesc(Long vagaId);
}