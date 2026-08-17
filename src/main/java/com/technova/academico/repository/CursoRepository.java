package com.technova.academico.repository;

import com.technova.academico.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByAsignaturaId(Long asignaturaId);
    List<Curso> findByDocenteId(Long docenteId);
}
