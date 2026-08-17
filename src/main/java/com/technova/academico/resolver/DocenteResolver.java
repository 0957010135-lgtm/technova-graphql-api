package com.technova.academico.resolver;

import com.technova.academico.dto.DocenteInput;
import com.technova.academico.model.Curso;
import com.technova.academico.model.Docente;
import com.technova.academico.repository.CursoRepository;
import com.technova.academico.service.DocenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class DocenteResolver {

    private final DocenteService docenteService;
    private final CursoRepository cursoRepository;

    // ---------- Queries ----------

    @QueryMapping
    public List<Docente> docentes() {
        return docenteService.listarTodos();
    }

    @QueryMapping
    public Docente docente(@Argument Long id) {
        return docenteService.obtenerPorId(id);
    }

    // ---------- Mutations ----------

    @MutationMapping
    public Docente crearDocente(@Argument DocenteInput input) {
        return docenteService.crear(input);
    }

    // ---------- Resolver de relacion: Docente.cursos ----------

    @SchemaMapping(typeName = "Docente", field = "cursos")
    public List<Curso> cursosDeDocente(Docente docente) {
        return cursoRepository.findByDocenteId(docente.getId());
    }
}
