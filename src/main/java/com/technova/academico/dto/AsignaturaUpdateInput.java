package com.technova.academico.dto;

public record AsignaturaUpdateInput(
        String nombre,
        String codigo,
        Integer creditos,
        Integer horasSemanales,
        String descripcion,
        Integer nivel
) {
}
