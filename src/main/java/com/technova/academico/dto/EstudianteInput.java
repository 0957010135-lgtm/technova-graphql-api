package com.technova.academico.dto;

import com.technova.academico.model.enums.EstadoCivil;
import com.technova.academico.model.enums.Sexo;
import com.technova.academico.model.enums.TipoIdentificacion;

/**
 * DTO de entrada para la Mutation crearEstudiante.
 * Los campos coinciden en nombre con el input "EstudianteInput" del esquema
 * GraphQL, lo que permite a Spring for GraphQL enlazarlos automaticamente.
 */
public record EstudianteInput(
        String nombres,
        String apellidos,
        String correo,
        String fechaNacimiento,
        Sexo sexo,
        EstadoCivil estadoCivil,
        String tipoSangre,
        String etnia,
        TipoIdentificacion tipoIdentificacion,
        String numeroIdentificacion,
        String lugarNacimiento,
        String lugarResidencia,
        Boolean discapacidad,
        String nacionalidad,
        String codigoEstudiante
) {
}
