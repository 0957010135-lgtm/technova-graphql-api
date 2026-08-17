package com.technova.academico.dto;

import com.technova.academico.model.Curso;
import com.technova.academico.model.Estudiante;
import com.technova.academico.model.Matricula;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

/**
 * Resultado consolidado de la Query "reporteAcademico".
 * Agrupa en un solo objeto informacion que, en un enfoque REST tradicional,
 * requeriria varias llamadas a distintos endpoints (estudiante, matriculas,
 * cursos activos, historial academico), demostrando como GraphQL resuelve el
 * problema de underfetching con una sola consulta.
 */
@Getter
@Builder
@AllArgsConstructor
public class ReporteAcademico {
    private Estudiante estudiante;
    private Integer totalCreditosAprobados;
    private Double promedioGeneral;
    private List<Curso> cursosActivos;
    private List<Matricula> materiasAprobadas;
    private List<Matricula> materiasReprobadas;
}
