package com.technova.academico.resolver;

import com.technova.academico.dto.EstudianteInput;
import com.technova.academico.dto.EstudianteUpdateInput;
import com.technova.academico.model.Estudiante;
import com.technova.academico.model.Matricula;
import com.technova.academico.repository.MatriculaRepository;
import com.technova.academico.service.EstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class EstudianteResolver {

    private final EstudianteService estudianteService;
    private final MatriculaRepository matriculaRepository;

    // ---------- Queries ----------

    @QueryMapping
    public List<Estudiante> estudiantes() {
        return estudianteService.listarTodos();
    }

    @QueryMapping
    public Estudiante estudiante(@Argument Long id) {
        return estudianteService.obtenerPorId(id);
    }

    // ---------- Mutations ----------

    @MutationMapping
    public Estudiante crearEstudiante(@Argument EstudianteInput input) {
        return estudianteService.crear(input);
    }

    @MutationMapping
    public Estudiante actualizarEstudiante(@Argument Long id, @Argument EstudianteUpdateInput input) {
        return estudianteService.actualizar(id, input);
    }

    // ---------- Resolver de relacion: Estudiante.matriculas ----------

    /**
     * Resuelve el campo "matriculas" de Estudiante solo cuando el cliente lo
     * solicita explicitamente en la consulta GraphQL (lazy, bajo demanda),
     * lo que evita el overfetching tipico de REST.
     */
    @SchemaMapping(typeName = "Estudiante", field = "matriculas")
    public List<Matricula> matriculasDeEstudiante(Estudiante estudiante) {
        return matriculaRepository.findByEstudianteId(estudiante.getId());
    }
}
