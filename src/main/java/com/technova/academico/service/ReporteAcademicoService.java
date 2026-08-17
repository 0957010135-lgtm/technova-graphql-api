package com.technova.academico.service;

import com.technova.academico.dto.ReporteAcademico;
import com.technova.academico.model.Curso;
import com.technova.academico.model.Estudiante;
import com.technova.academico.model.Matricula;
import com.technova.academico.model.enums.EstadoMatricula;
import com.technova.academico.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.OptionalDouble;

/**
 * Construye el "reporte academico personalizado" solicitado por el enunciado:
 * una unica consulta GraphQL que combina informacion del estudiante, sus cursos
 * activos y su historial (materias aprobadas/reprobadas), evitando que el
 * cliente tenga que hacer varias peticiones encadenadas como ocurriria en REST.
 */
@Service
@RequiredArgsConstructor
public class ReporteAcademicoService {

    private final EstudianteService estudianteService;
    private final MatriculaRepository matriculaRepository;

    @Transactional(readOnly = true)
    public ReporteAcademico generar(Long estudianteId) {
        Estudiante estudiante = estudianteService.obtenerPorId(estudianteId);
        List<Matricula> matriculas = matriculaRepository.findByEstudianteId(estudianteId);

        List<Curso> cursosActivos = matriculas.stream()
                .filter(m -> m.getEstado() == EstadoMatricula.ACTIVA)
                .map(Matricula::getCurso)
                .toList();

        List<Matricula> aprobadas = matriculas.stream()
                .filter(m -> m.getEstado() == EstadoMatricula.APROBADA)
                .toList();

        List<Matricula> reprobadas = matriculas.stream()
                .filter(m -> m.getEstado() == EstadoMatricula.REPROBADA)
                .toList();

        int totalCreditosAprobados = aprobadas.stream()
                .mapToInt(m -> m.getCurso().getAsignatura().getCreditos())
                .sum();

        OptionalDouble promedioCalculado = matriculas.stream()
                .filter(m -> m.getNotaFinal() != null)
                .mapToDouble(Matricula::getNotaFinal)
                .average();
        Double promedioGeneral = promedioCalculado.isPresent() ? promedioCalculado.getAsDouble() : null;

        return ReporteAcademico.builder()
                .estudiante(estudiante)
                .totalCreditosAprobados(totalCreditosAprobados)
                .promedioGeneral(promedioGeneral)
                .cursosActivos(cursosActivos)
                .materiasAprobadas(aprobadas)
                .materiasReprobadas(reprobadas)
                .build();
    }
}
