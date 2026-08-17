package com.technova.academico.dto;

import com.technova.academico.model.enums.EstadoCivil;
import com.technova.academico.model.enums.Sexo;
import com.technova.academico.model.enums.TipoIdentificacion;

/**
 * DTO de entrada para la Mutation actualizarEstudiante.
 * Todos los campos son opcionales (pueden llegar en null): solo se
 * actualizan en la entidad los campos que efectivamente se envien.
 */
public record EstudianteUpdateInput(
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
