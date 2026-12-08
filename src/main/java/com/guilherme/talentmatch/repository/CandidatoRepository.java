package com.guilherme.talentmatch.repository;

import com.guilherme.talentmatch.model.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CandidatoRepository extends JpaRepository<Candidato, Long> {
    Optional<Candidato> findByEmail(String email);
    boolean existsByEmail(String email);
}