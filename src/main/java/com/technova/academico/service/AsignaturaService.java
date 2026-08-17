package com.technova.academico.service;

import com.technova.academico.dto.AsignaturaInput;
import com.technova.academico.dto.AsignaturaUpdateInput;
import com.technova.academico.exception.RecursoNoEncontradoException;
import com.technova.academico.exception.ValidacionNegocioException;
import com.technova.academico.model.Asignatura;
import com.technova.academico.repository.AsignaturaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AsignaturaService {

    private final AsignaturaRepository asignaturaRepository;

    @Transactional(readOnly = true)
    public List<Asignatura> listarTodas() {
        return asignaturaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Asignatura obtenerPorId(Long id) {
        return asignaturaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontro una asignatura con id " + id));
    }

    public Asignatura crear(AsignaturaInput input) {
        if (asignaturaRepository.existsByCodigo(input.codigo())) {
            throw new ValidacionNegocioException(
                    "Ya existe una asignatura registrada con el codigo " + input.codigo());
        }

        Asignatura asignatura = Asignatura.builder()
                .nombre(input.nombre())
                .codigo(input.codigo())
                .creditos(input.creditos())
                .horasSemanales(input.horasSemanales())
                .descripcion(input.descripcion())
                .nivel(input.nivel())
                .build();

        return asignaturaRepository.save(asignatura);
    }

    public Asignatura actualizar(Long id, AsignaturaUpdateInput input) {
        Asignatura asignatura = obtenerPorId(id);

        if (input.nombre() != null) asignatura.setNombre(input.nombre());
        if (input.codigo() != null) asignatura.setCodigo(input.codigo());
        if (input.creditos() != null) asignatura.setCreditos(input.creditos());
        if (input.horasSemanales() != null) asignatura.setHorasSemanales(input.horasSemanales());
        if (input.descripcion() != null) asignatura.setDescripcion(input.descripcion());
        if (input.nivel() != null) asignatura.setNivel(input.nivel());

        return asignaturaRepository.save(asignatura);
    }
}
