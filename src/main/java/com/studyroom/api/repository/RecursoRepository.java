package com.studyroom.api.repository;

import com.studyroom.api.entity.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecursoRepository extends JpaRepository<Recurso, Long> {
    boolean existsByNome(String nome);
}
