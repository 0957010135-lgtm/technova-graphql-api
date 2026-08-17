package com.technova.academico;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la API GraphQL de Gestion Academica de TechNova University.
 *
 * <p>Esta aplicacion expone un endpoint GraphQL unico ("/graphql") que permite a los
 * clientes (web, movil, sistemas de reportes) solicitar exactamente los datos que
 * necesitan sobre estudiantes, docentes, asignaturas, cursos y matriculas,
 * evitando los problemas de overfetching y underfetching propios de un enfoque REST.
 */
@SpringBootApplication
public class TechnovaGraphqlApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TechnovaGraphqlApiApplication.class, args);
    }
}
