package com.technova.academico.service;

import com.technova.academico.dto.MatriculaInput;
import com.technova.academico.exception.RecursoNoEncontradoException;
import com.technova.academico.exception.ValidacionNegocioException;
import com.technova.academico.model.Curso;
import com.technova.academico.model.Estudiante;
import com.technova.academico.model.Matricula;
import com.technova.academico.model.enums.EstadoMatricula;
import com.technova.academico.repository.CursoRepository;
import com.technova.academico.repository.EstudianteRepository;
import com.technova.academico.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;
    private final CursoService cursoService;

    @Transactional(readOnly = true)
    public Matricula obtenerPorId(Long id) {
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro una matricula con id " + id));
    }

    @Transactional(readOnly = true)
    public List<Matricula> listarPorEstudiante(Long estudianteId) {
        return matriculaRepository.findByEstudianteId(estudianteId);
    }

    @Transactional(readOnly = true)
    public List<Matricula> listarPorCurso(Long cursoId) {
        return matriculaRepository.findByCursoId(cursoId);
    }

    public Matricula matricular(MatriculaInput input) {
        Estudiante estudiante = estudianteRepository.findById(input.estudianteId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro un estudiante con id " + input.estudianteId()));

        Curso curso = cursoRepository.findById(input.cursoId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro un curso con id " + input.cursoId()));

        if (matriculaRepository.existsByEstudianteIdAndCursoId(input.estudianteId(), input.cursoId())) {
            throw new ValidacionNegocioException(
                    "El estudiante ya se encuentra matriculado en este curso");
        }

        if (cursoService.calcularCupoDisponible(curso) <= 0) {
            throw new ValidacionNegocioException(
                    "El curso " + curso.getAsignatura().getNombre() + " (" + curso.getParalelo()
                            + ") no tiene cupos disponibles");
        }

        Matricula matricula = Matricula.builder()
                .estudiante(estudiante)
                .curso(curso)
                .fechaMatricula(LocalDate.now())
                .estado(EstadoMatricula.ACTIVA)
                .build();

        return matriculaRepository.save(matricula);
    }

    public Matricula actualizarEstado(Long id, EstadoMatricula estado, Double notaFinal) {
        Matricula matricula = obtenerPorId(id);

        if (estado != null) {
            matricula.setEstado(estado);
        }
        if (notaFinal != null) {
            matricula.setNotaFinal(notaFinal);
        }

        return matriculaRepository.save(matricula);
    }
}
