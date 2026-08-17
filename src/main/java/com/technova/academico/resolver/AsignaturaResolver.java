package com.technova.academico.resolver;

import com.technova.academico.dto.AsignaturaInput;
import com.technova.academico.dto.AsignaturaUpdateInput;
import com.technova.academico.model.Asignatura;
import com.technova.academico.model.Curso;
import com.technova.academico.repository.CursoRepository;
import com.technova.academico.service.AsignaturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class AsignaturaResolver {

    private final AsignaturaService asignaturaService;
    private final CursoRepository cursoRepository;

    // ---------- Queries ----------

    @QueryMapping
    public List<Asignatura> asignaturas() {
        return asignaturaService.listarTodas();
    }

    @QueryMapping
    public Asignatura asignatura(@Argument Long id) {
        return asignaturaService.obtenerPorId(id);
    }

    // ---------- Mutations ----------

    @MutationMapping
    public Asignatura crearAsignatura(@Argument AsignaturaInput input) {
        return asignaturaService.crear(input);
    }

    @MutationMapping
    public Asignatura actualizarAsignatura(@Argument Long id, @Argument AsignaturaUpdateInput input) {
        return asignaturaService.actualizar(id, input);
    }

    // ---------- Resolver de relacion: Asignatura.cursos ----------

    @SchemaMapping(typeName = "Asignatura", field = "cursos")
    public List<Curso> cursosDeAsignatura(Asignatura asignatura) {
        return cursoRepository.findByAsignaturaId(asignatura.getId());
    }
}
