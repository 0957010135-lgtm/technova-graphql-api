package com.technova.academico.config;

import com.technova.academico.model.Asignatura;
import com.technova.academico.model.Curso;
import com.technova.academico.model.Docente;
import com.technova.academico.model.Estudiante;
import com.technova.academico.model.Matricula;
import com.technova.academico.model.enums.EstadoCivil;
import com.technova.academico.model.enums.EstadoMatricula;
import com.technova.academico.model.enums.Sexo;
import com.technova.academico.model.enums.TipoIdentificacion;
import com.technova.academico.repository.AsignaturaRepository;
import com.technova.academico.repository.CursoRepository;
import com.technova.academico.repository.DocenteRepository;
import com.technova.academico.repository.EstudianteRepository;
import com.technova.academico.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Carga un conjunto de datos de ejemplo al levantar la aplicacion, para poder
 * probar de inmediato las Queries y Mutations sin necesidad de registrar todo
 * manualmente. Solo se ejecuta porque la base de datos H2 es en memoria
 * (se reinicia en cada arranque, ver ddl-auto=create-drop).
 */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final EstudianteRepository estudianteRepository;
    private final DocenteRepository docenteRepository;
    private final AsignaturaRepository asignaturaRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;

    @Override
    public void run(String... args) {

        // ---------- Docentes ----------
        Docente docente1 = docenteRepository.save(Docente.builder()
                .nombres("Mariana")
                .apellidos("Chávez Loor")
                .correo("mariana.chavez@technova.edu.ec")
                .fechaNacimiento(LocalDate.of(1985, 4, 12))
                .sexo(Sexo.F)
                .estadoCivil(EstadoCivil.CASADO)
                .tipoSangre("O+")
                .etnia("Mestiza")
                .tipoIdentificacion(TipoIdentificacion.CEDULA)
                .numeroIdentificacion("0912345678")
                .lugarNacimiento("Ecuador, Guayas, Guayaquil")
                .lugarResidencia("Ecuador, Guayas, Guayaquil, Urdesa")
                .discapacidad(false)
                .nacionalidad("Ecuatoriana")
                .tituloAcademico("Master en Ingenieria de Software")
                .especialidad("Desarrollo de Software")
                .build());

        Docente docente2 = docenteRepository.save(Docente.builder()
                .nombres("Jorge Luis")
                .apellidos("Andrade Ponce")
                .correo("jorge.andrade@technova.edu.ec")
                .fechaNacimiento(LocalDate.of(1979, 11, 3))
                .sexo(Sexo.M)
                .estadoCivil(EstadoCivil.SOLTERO)
                .tipoSangre("A+")
                .etnia("Mestizo")
                .tipoIdentificacion(TipoIdentificacion.CEDULA)
                .numeroIdentificacion("0923456789")
                .lugarNacimiento("Ecuador, Manabi, Portoviejo")
                .lugarResidencia("Ecuador, Guayas, Guayaquil, Tarqui")
                .discapacidad(false)
                .nacionalidad("Ecuatoriana")
                .tituloAcademico("PhD en Ciencias de la Computacion")
                .especialidad("Bases de Datos y Backend")
                .build());

        // ---------- Estudiantes ----------
        Estudiante estudiante1 = estudianteRepository.save(Estudiante.builder()
                .nombres("Ismael Andres")
                .apellidos("Reyes Morán")
                .correo("ismael.reyes@technova.edu.ec")
                .fechaNacimiento(LocalDate.of(2003, 6, 20))
                .sexo(Sexo.M)
                .estadoCivil(EstadoCivil.SOLTERO)
                .tipoSangre("O-")
                .etnia("Mestizo")
                .tipoIdentificacion(TipoIdentificacion.CEDULA)
                .numeroIdentificacion("0934567890")
                .lugarNacimiento("Ecuador, Guayas, Guayaquil")
                .lugarResidencia("Ecuador, Guayas, Guayaquil, Tarqui")
                .discapacidad(false)
                .nacionalidad("Ecuatoriana")
                .codigoEstudiante("SW2023-001")
                .build());

        Estudiante estudiante2 = estudianteRepository.save(Estudiante.builder()
                .nombres("Valentina")
                .apellidos("Zambrano Rios")
                .correo("valentina.zambrano@technova.edu.ec")
                .fechaNacimiento(LocalDate.of(2002, 9, 15))
                .sexo(Sexo.F)
                .estadoCivil(EstadoCivil.SOLTERO)
                .tipoSangre("B+")
                .etnia("Mestiza")
                .tipoIdentificacion(TipoIdentificacion.CEDULA)
                .numeroIdentificacion("0945678901")
                .lugarNacimiento("Ecuador, Los Rios, Babahoyo")
                .lugarResidencia("Ecuador, Guayas, Guayaquil, Norte")
                .discapacidad(false)
                .nacionalidad("Ecuatoriana")
                .codigoEstudiante("SW2023-002")
                .build());

        Estudiante estudiante3 = estudianteRepository.save(Estudiante.builder()
                .nombres("Carlos Daniel")
                .apellidos("Vera Suárez")
                .correo("carlos.vera@technova.edu.ec")
                .fechaNacimiento(LocalDate.of(2003, 1, 30))
                .sexo(Sexo.M)
                .estadoCivil(EstadoCivil.SOLTERO)
                .tipoSangre("AB+")
                .etnia("Montubio")
                .tipoIdentificacion(TipoIdentificacion.CEDULA)
                .numeroIdentificacion("0956789012")
                .lugarNacimiento("Ecuador, Guayas, Daule")
                .lugarResidencia("Ecuador, Guayas, Guayaquil, Sur")
                .discapacidad(false)
                .nacionalidad("Ecuatoriana")
                .codigoEstudiante("SW2023-003")
                .build());

        // ---------- Asignaturas ----------
        Asignatura progI = asignaturaRepository.save(Asignatura.builder()
                .nombre("Programacion I")
                .codigo("SW-101")
                .creditos(4)
                .horasSemanales(6)
                .descripcion("Fundamentos de programacion estructurada")
                .nivel(1)
                .build());

        Asignatura basesDatos = asignaturaRepository.save(Asignatura.builder()
                .nombre("Bases de Datos")
                .codigo("SW-205")
                .creditos(5)
                .horasSemanales(6)
                .descripcion("Diseno y administracion de bases de datos relacionales")
                .nivel(3)
                .build());

        Asignatura arqSoftware = asignaturaRepository.save(Asignatura.builder()
                .nombre("Arquitectura de Software")
                .codigo("SW-401")
                .creditos(5)
                .horasSemanales(5)
                .descripcion("Patrones y estilos arquitectonicos de aplicaciones")
                .nivel(6)
                .build());

        // ---------- Cursos (paralelos) ----------
        Curso cursoProgI_A = cursoRepository.save(Curso.builder()
                .paralelo("A")
                .periodoAcademico("2026-2S")
                .cupoMaximo(3)
                .aula("Lab 302")
                .asignatura(progI)
                .docente(docente2)
                .build());

        Curso cursoBasesDatos_A = cursoRepository.save(Curso.builder()
                .paralelo("A")
                .periodoAcademico("2026-2S")
                .cupoMaximo(2)
                .aula("Lab 305")
                .asignatura(basesDatos)
                .docente(docente2)
                .build());

        Curso cursoArqSoftware_A = cursoRepository.save(Curso.builder()
                .paralelo("A")
                .periodoAcademico("2026-2S")
                .cupoMaximo(30)
                .aula("Aula 210")
                .asignatura(arqSoftware)
                .docente(docente1)
                .build());

        // ---------- Matriculas ----------
        matriculaRepository.save(Matricula.builder()
                .estudiante(estudiante1)
                .curso(cursoProgI_A)
                .fechaMatricula(LocalDate.of(2026, 3, 1))
                .estado(EstadoMatricula.APROBADA)
                .notaFinal(18.5)
                .build());

        matriculaRepository.save(Matricula.builder()
                .estudiante(estudiante1)
                .curso(cursoBasesDatos_A)
                .fechaMatricula(LocalDate.of(2026, 8, 5))
                .estado(EstadoMatricula.ACTIVA)
                .build());

        matriculaRepository.save(Matricula.builder()
                .estudiante(estudiante2)
                .curso(cursoProgI_A)
                .fechaMatricula(LocalDate.of(2026, 3, 1))
                .estado(EstadoMatricula.APROBADA)
                .notaFinal(15.0)
                .build());

        matriculaRepository.save(Matricula.builder()
                .estudiante(estudiante2)
                .curso(cursoArqSoftware_A)
                .fechaMatricula(LocalDate.of(2026, 8, 5))
                .estado(EstadoMatricula.ACTIVA)
                .build());

        matriculaRepository.save(Matricula.builder()
                .estudiante(estudiante3)
                .curso(cursoProgI_A)
                .fechaMatricula(LocalDate.of(2026, 3, 1))
                .estado(EstadoMatricula.REPROBADA)
                .notaFinal(9.0)
                .build());
    }
}
