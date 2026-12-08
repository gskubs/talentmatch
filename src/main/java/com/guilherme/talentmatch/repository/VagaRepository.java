package com.guilherme.talentmatch.repository;

import com.guilherme.talentmatch.model.Vaga;
import com.guilherme.talentmatch.model.enums.ModalidadeVaga;
import com.guilherme.talentmatch.model.enums.StatusVaga;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VagaRepository extends JpaRepository<Vaga, Long> {
    Page<Vaga> findByStatus(StatusVaga status, Pageable pageable);
    Page<Vaga> findByStatusAndModalidade(StatusVaga status, ModalidadeVaga modalidade, Pageable pageable);
}