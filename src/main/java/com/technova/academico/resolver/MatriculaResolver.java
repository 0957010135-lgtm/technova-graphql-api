package com.technova.academico.resolver;

import com.technova.academico.dto.MatriculaInput;
import com.technova.academico.model.Curso;
import com.technova.academico.model.Estudiante;
import com.technova.academico.model.Matricula;
import com.technova.academico.model.enums.EstadoMatricula;
import com.technova.academico.repository.CursoRepository;
import com.technova.academico.repository.EstudianteRepository;
import com.technova.academico.service.MatriculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class MatriculaResolver {

    private final MatriculaService matriculaService;
    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;

    // ---------- Mutations ----------

    @MutationMapping
    public Matricula matricularEstudiante(@Argument MatriculaInput input) {
        return matriculaService.matricular(input);
    }

    @MutationMapping
    public Matricula actualizarMatricula(@Argument Long id,
                                          @Argument EstadoMatricula estado,
                                          @Argument Double notaFinal) {
        return matriculaService.actualizarEstado(id, estado, notaFinal);
    }

    // ---------- Resolvers de relacion ----------

    @SchemaMapping(typeName = "Matricula", field = "estudiante")
    public Estudiante estudianteDeMatricula(Matricula matricula) {
        return estudianteRepository.findById(matricula.getEstudiante().getId()).orElse(null);
    }

    @SchemaMapping(typeName = "Matricula", field = "curso")
    public Curso cursoDeMatricula(Matricula matricula) {
        return cursoRepository.findById(matricula.getCurso().getId()).orElse(null);
    }
}
