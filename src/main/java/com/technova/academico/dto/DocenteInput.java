package com.technova.academico.dto;

import com.technova.academico.model.enums.EstadoCivil;
import com.technova.academico.model.enums.Sexo;
import com.technova.academico.model.enums.TipoIdentificacion;

public record DocenteInput(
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
        String tituloAcademico,
        String especialidad
) {
}
