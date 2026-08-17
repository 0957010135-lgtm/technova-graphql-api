package com.technova.academico.service;

import com.technova.academico.dto.DocenteInput;
import com.technova.academico.exception.RecursoNoEncontradoException;
import com.technova.academico.exception.ValidacionNegocioException;
import com.technova.academico.model.Docente;
import com.technova.academico.repository.DocenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DocenteService {

    private final DocenteRepository docenteRepository;

    @Transactional(readOnly = true)
    public List<Docente> listarTodos() {
        return docenteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Docente obtenerPorId(Long id) {
        return docenteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro un docente con id " + id));
    }

    public Docente crear(DocenteInput input) {
        if (docenteRepository.existsByCorreo(input.correo())) {
            throw new ValidacionNegocioException(
                    "Ya existe un docente registrado con el correo " + input.correo());
        }

        Docente docente = Docente.builder()
                .nombres(input.nombres())
                .apellidos(input.apellidos())
                .correo(input.correo())
                .fechaNacimiento(input.fechaNacimiento() != null ? LocalDate.parse(input.fechaNacimiento()) : null)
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
                .tituloAcademico(input.tituloAcademico())
                .especialidad(input.especialidad())
                .build();

        return docenteRepository.save(docente);
    }
}
