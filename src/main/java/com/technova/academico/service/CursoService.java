package com.technova.academico.service;

import com.technova.academico.dto.CursoInput;
import com.technova.academico.exception.RecursoNoEncontradoException;
import com.technova.academico.model.Asignatura;
import com.technova.academico.model.Curso;
import com.technova.academico.model.Docente;
import com.technova.academico.model.enums.EstadoMatricula;
import com.technova.academico.repository.AsignaturaRepository;
import com.technova.academico.repository.CursoRepository;
import com.technova.academico.repository.DocenteRepository;
import com.technova.academico.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CursoService {

    private final CursoRepository cursoRepository;
    private final AsignaturaRepository asignaturaRepository;
    private final DocenteRepository docenteRepository;
    private final MatriculaRepository matriculaRepository;

    @Transactional(readOnly = true)
    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Curso obtenerPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro un curso con id " + id));
    }

    public Curso crear(CursoInput input) {
        Asignatura asignatura = asignaturaRepository.findById(input.asignaturaId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro una asignatura con id " + input.asignaturaId()));

        Docente docente = docenteRepository.findById(input.docenteId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro un docente con id " + input.docenteId()));

        Curso curso = Curso.builder()
                .paralelo(input.paralelo())
                .periodoAcademico(input.periodoAcademico())
                .cupoMaximo(input.cupoMaximo())
                .aula(input.aula())
                .asignatura(asignatura)
                .docente(docente)
                .build();

        return cursoRepository.save(curso);
    }

    /**
     * Calcula los cupos disponibles restando del cupo maximo las matriculas
     * que actualmente ocupan un lugar (ACTIVA o APROBADA).
     */
    @Transactional(readOnly = true)
    public int calcularCupoDisponible(Curso curso) {
        long ocupados = matriculaRepository.findByCursoId(curso.getId()).stream()
                .filter(m -> m.getEstado() == EstadoMatricula.ACTIVA || m.getEstado() == EstadoMatricula.APROBADA)
                .count();
        return curso.getCupoMaximo() - (int) ocupados;
    }
}
