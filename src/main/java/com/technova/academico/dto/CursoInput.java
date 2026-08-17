package com.technova.academico.dto;

public record CursoInput(
        String paralelo,
        String periodoAcademico,
        Integer cupoMaximo,
        String aula,
        Long asignaturaId,
        Long docenteId
) {
}
