package com.technova.academico.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un docente de TechNova University.
 * Un docente puede impartir varios Cursos (paralelos) a lo largo de distintos
 * periodos academicos; una misma Asignatura puede ser dictada por varios docentes
 * distintos en paralelos diferentes (relacion N:M resuelta a traves de Curso).
 */
@Entity
@Table(name = "docentes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString(callSuper = true, exclude = "cursos")
public class Docente extends Persona {

    /** Ej: "Magister en Ingenieria de Software". */
    private String tituloAcademico;

    /** Area de especializacion del docente, ej: "Desarrollo de Software". */
    private String especialidad;

    @OneToMany(mappedBy = "docente")
    @Builder.Default
    private List<Curso> cursos = new ArrayList<>();
}
