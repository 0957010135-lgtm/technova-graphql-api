package com.technova.academico.dto;

public record AsignaturaInput(
        String nombre,
        String codigo,
        Integer creditos,
        Integer horasSemanales,
        String descripcion,
        Integer nivel
) {
}
