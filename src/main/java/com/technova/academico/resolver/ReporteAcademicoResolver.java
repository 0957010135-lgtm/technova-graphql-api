package com.technova.academico.resolver;

import com.technova.academico.dto.ReporteAcademico;
import com.technova.academico.service.ReporteAcademicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ReporteAcademicoResolver {

    private final ReporteAcademicoService reporteAcademicoService;

    @QueryMapping
    public ReporteAcademico reporteAcademico(@Argument Long estudianteId) {
        return reporteAcademicoService.generar(estudianteId);
    }
}
