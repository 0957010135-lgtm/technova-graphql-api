package com.technova.academico.resolver;

import com.technova.academico.dto.CursoInput;
import com.technova.academico.model.Asignatura;
import com.technova.academico.model.Curso;
import com.technova.academico.model.Docente;
import com.technova.academico.model.Matricula;
import com.technova.academico.repository.AsignaturaRepository;
import com.technova.academico.repository.DocenteRepository;
import com.technova.academico.repository.MatriculaRepository;
import com.technova.academico.service.CursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CursoResolver {

    private final CursoService cursoService;
    private final AsignaturaRepository asignaturaRepository;
    private final DocenteRepository docenteRepository;
    private final MatriculaRepository matriculaRepository;

    // ---------- Queries ----------

    @QueryMapping
    public List<Curso> cursos() {
        return cursoService.listarTodos();
    }

    @QueryMapping
    public Curso curso(@Argument Long id) {
        return cursoService.obtenerPorId(id);
    }

    // ---------- Mutations ----------

    @MutationMapping
    public Curso crearCurso(@Argument CursoInput input) {
        return cursoService.crear(input);
    }

    // ---------- Resolvers de relacion ----------

    @SchemaMapping(typeName = "Curso", field = "asignatura")
    public Asignatura asignaturaDeCurso(Curso curso) {
        return asignaturaRepository.findById(curso.getAsignatura().getId()).orElse(null);
    }

    @SchemaMapping(typeName = "Curso", field = "docente")
    public Docente docenteDeCurso(Curso curso) {
        return docenteRepository.findById(curso.getDocente().getId()).orElse(null);
    }

    @SchemaMapping(typeName = "Curso", field = "matriculas")
    public List<Matricula> matriculasDeCurso(Curso curso) {
        return matriculaRepository.findByCursoId(curso.getId());
    }

    @SchemaMapping(typeName = "Curso", field = "cupoDisponible")
    public Integer cupoDisponible(Curso curso) {
        return cursoService.calcularCupoDisponible(curso);
    }
}
