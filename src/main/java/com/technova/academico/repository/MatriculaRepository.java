package com.technova.academico.repository;

import com.technova.academico.model.Matricula;
import com.technova.academico.model.enums.EstadoMatricula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findByEstudianteId(Long estudianteId);
    List<Matricula> findByCursoId(Long cursoId);
    // Usado para resolver de forma eficiente (batch) la relacion Curso -> Matriculas
    List<Matricula> findByCursoIdIn(List<Long> cursoIds);
    List<Matricula> findByEstudianteIdAndEstado(Long estudianteId, EstadoMatricula estado);
    boolean existsByEstudianteIdAndCursoId(Long estudianteId, Long cursoId);
}
