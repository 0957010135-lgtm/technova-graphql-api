# TechNova University - API GraphQL de Gestión Académica

API GraphQL desarrollada con Spring Boot para la gestión de información académica de una institución educativa TechNova University: estudiantes, docentes, asignaturas, cursos y matrículas.

Proyecto académico que demuestra el diseño e implementación de una API GraphQL como alternativa a un enfoque REST tradicional, evidenciando la reducción de overfetching y underfetching mediante consultas flexibles y centralizadas.

## Stack tecnológico

- **Java 21**
- **Spring Boot 4.1.0**
- **Spring for GraphQL** (librería oficial)
- **Spring Data JPA** + **Hibernate**
- **H2** (base de datos en memoria)
- **Bean Validation** (Hibernate Validator)
- **Lombok**
- **Maven**

## Modelo de datos

5 entidades principales:

- **Estudiante** — datos personales + código de estudiante
- **Docente** — datos personales + título académico y especialidad
- **Asignatura** — materia del plan de estudios (nombre, código, créditos, horas semanales)
- **Curso** — un "paralelo": una Asignatura específica, dictada por un único Docente, en un período académico determinado
- **Matrícula** — entidad propia que conecta a un Estudiante con un Curso, con su propio estado (`ACTIVA`, `RETIRADA`, `APROBADA`, `REPROBADA`) y nota final

### Relaciones

```
Docente     1───N   Curso
Asignatura  1───N   Curso
Curso       1───N   Matrícula
Estudiante  1───N   Matrícula
```

Un Curso representa un paralelo específico: esto permite que una misma Asignatura sea impartida por distintos Docentes en distintos paralelos/períodos, mientras que cada Curso concreto tiene un único Docente asignado.

## Cómo ejecutar el proyecto

1. Clonar o descargar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA (detecta el `pom.xml` automáticamente).
3. Esperar a que Maven descargue las dependencias.
4. Ejecutar la clase `TechnovaGraphqlApiApplication`.
5. La aplicación queda disponible en `http://localhost:8080`.

Al iniciar, se cargan automáticamente datos de ejemplo (2 docentes, 3 estudiantes, 3 asignaturas, 3 cursos y 5 matrículas), ya que la base de datos H2 es en memoria y se reinicia en cada arranque.

## Endpoints disponibles

| Recurso | URL |
|---|---|
| Endpoint GraphQL (POST) | `http://localhost:8080/graphql` |
| GraphiQL (interfaz interactiva) | `http://localhost:8080/graphiql` |
| Esquema GraphQL impreso (SDL) | `http://localhost:8080/graphql/schema` |
| Consola H2 | `http://localhost:8080/h2-console` |

**Conexión a la consola H2:**
- JDBC URL: `jdbc:h2:mem:technova_db`
- User Name: `sa`
- Password: *(vacío)*

## Queries disponibles

- `estudiantes` / `estudiante(id)`
- `docentes` / `docente(id)`
- `asignaturas` / `asignatura(id)`
- `cursos` / `curso(id)`
- `reporteAcademico(estudianteId)` — reporte académico consolidado en una sola consulta

## Mutations disponibles

- `crearEstudiante`, `crearDocente`, `crearAsignatura`, `crearCurso`
- `matricularEstudiante`
- `actualizarEstudiante`, `actualizarAsignatura`, `actualizarMatricula`

## Ejemplo de consulta

```graphql
query {
  estudiante(id: "1") {
    nombres
    apellidos
    matriculas {
      estado
      notaFinal
      curso {
        paralelo
        asignatura {
          nombre
          creditos
        }
      }
    }
  }
}
```

## Notas de diseño

- La entidad `Persona` (`@MappedSuperclass`) agrupa los campos comunes a Estudiante y Docente, evitando duplicación de código.
- Las relaciones se resuelven mediante métodos `@SchemaMapping`, cargando cada relación bajo demanda solo cuando el cliente la solicita explícitamente en la consulta.
- Las reglas de negocio (cupo lleno, matrícula duplicada, correo duplicado) se validan en la capa de servicio y se traducen a errores GraphQL bien formados (`BAD_REQUEST`, `NOT_FOUND`) mediante un manejador de excepciones centralizado.
