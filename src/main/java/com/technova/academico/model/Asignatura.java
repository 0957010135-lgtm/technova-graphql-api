package com.technova.academico.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una asignatura del plan de estudios (ej: "Programacion I").
 * Una asignatura puede tener varios Cursos (paralelos), cada uno dictado por
 * un unico docente en un periodo academico especifico.
 */
@Entity
@Table(name = "asignaturas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "cursos")
public class Asignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la asignatura es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El codigo de la asignatura es obligatorio")
    @Column(nullable = false, unique = true)
    private String codigo;

    /**
     * Unidad que mide la carga académica de la asignatura dentro del plan de
     * estudios, conforme al Sistema de Créditos Académicos regulado por el
     * Consejo de Educación Superior (CES) en Ecuador.
     */
    @NotNull(message = "Los creditos son obligatorios")
    @Min(value = 1, message = "Los creditos deben ser al menos 1")
    private Integer creditos;

    @NotNull(message = "Las horas semanales son obligatorias")
    @Min(value = 1, message = "Las horas semanales deben ser al menos 1")
    private Integer horasSemanales;

    private String descripcion;

    /** Semestre o nivel de la carrera al que pertenece la asignatura (1, 2, 3...). */
    private Integer nivel;

    @OneToMany(mappedBy = "asignatura")
    @Builder.Default
    private List<Curso> cursos = new ArrayList<>();
}
