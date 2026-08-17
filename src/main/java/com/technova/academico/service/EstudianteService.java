package com.technova.academico.service;

import com.technova.academico.dto.EstudianteInput;
import com.technova.academico.dto.EstudianteUpdateInput;
import com.technova.academico.exception.RecursoNoEncontradoException;
import com.technova.academico.exception.ValidacionNegocioException;
import com.technova.academico.model.Estudiante;
import com.technova.academico.repository.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    @Transactional(readOnly = true)
    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Estudiante obtenerPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro un estudiante con id " + id));
    }

    public Estudiante crear(EstudianteInput input) {
        if (estudianteRepository.existsByCorreo(input.correo())) {
            throw new ValidacionNegocioException(
                    "Ya existe un estudiante registrado con el correo " + input.correo());
        }

        Estudiante estudiante = Estudiante.builder()
                .nombres(input.nombres())
                .apellidos(input.apellidos())
                .correo(input.correo())
                .fechaNacimiento(parseFecha(input.fechaNacimiento()))
                .sexo(input.sexo())
                .estadoCivil(input.estadoCivil())
                .tipoSangre(input.tipoSangre())
                .etnia(input.etnia())
                .tipoIdentificacion(input.tipoIdentificacion())
                .numeroIdentificacion(input.numeroIdentificacion())
                .lugarNacimiento(input.lugarNacimiento())
                .lugarResidencia(input.lugarResidencia())
                .discapacidad(input.discapacidad())
                .nacionalidad(input.nacionalidad())
                .codigoEstudiante(input.codigoEstudiante())
                .build();

        return estudianteRepository.save(estudiante);
    }

    public Estudiante actualizar(Long id, EstudianteUpdateInput input) {
        Estudiante estudiante = obtenerPorId(id);

        if (input.nombres() != null) estudiante.setNombres(input.nombres());
        if (input.apellidos() != null) estudiante.setApellidos(input.apellidos());
        if (input.correo() != null) estudiante.setCorreo(input.correo());
        if (input.fechaNacimiento() != null) estudiante.setFechaNacimiento(parseFecha(input.fechaNacimiento()));
        if (input.sexo() != null) estudiante.setSexo(input.sexo());
        if (input.estadoCivil() != null) estudiante.setEstadoCivil(input.estadoCivil());
        if (input.tipoSangre() != null) estudiante.setTipoSangre(input.tipoSangre());
        if (input.etnia() != null) estudiante.setEtnia(input.etnia());
        if (input.tipoIdentificacion() != null) estudiante.setTipoIdentificacion(input.tipoIdentificacion());
        if (input.numeroIdentificacion() != null) estudiante.setNumeroIdentificacion(input.numeroIdentificacion());
        if (input.lugarNacimiento() != null) estudiante.setLugarNacimiento(input.lugarNacimiento());
        if (input.lugarResidencia() != null) estudiante.setLugarResidencia(input.lugarResidencia());
        if (input.discapacidad() != null) estudiante.setDiscapacidad(input.discapacidad());
        if (input.nacionalidad() != null) estudiante.setNacionalidad(input.nacionalidad());
        if (input.codigoEstudiante() != null) estudiante.setCodigoEstudiante(input.codigoEstudiante());

        return estudianteRepository.save(estudiante);
    }

    private LocalDate parseFecha(String fecha) {
        return fecha == null ? null : LocalDate.parse(fecha);
    }
}
