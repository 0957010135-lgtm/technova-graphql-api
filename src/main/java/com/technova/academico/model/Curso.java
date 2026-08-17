package com.technova.academico.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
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
 * Representa un "paralelo": una Asignatura especifica, dictada por un unico
 * Docente, durante un periodo academico determinado.
 *
 * <p>Esta entidad es la que permite modelar correctamente que una misma Asignatura
 * pueda ser impartida por distintos Docentes en distintos paralelos/periodos,
 * mientras que en un Curso concreto solo participa un Docente.
 */
@Entity
@Table(name = "cursos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"matriculas", "asignatura", "docente"})
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Ej: "A", "B", "Nocturno". */
    @NotBlank(message = "El paralelo es obligatorio")
    @Column(nullable = false)
    private String paralelo;

    /** Ej: "2026-2S" (segundo semestre de 2026). */
    @NotBlank(message = "El periodo academico es obligatorio")
    @Column(nullable = false)
    private String periodoAcademico;

    @NotNull(message = "El cupo maximo es obligatorio")
    private Integer cupoMaximo;

    private String aula;

    @NotNull(message = "El curso debe pertenecer a una asignatura")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asignatura_id", nullable = false)
    private Asignatura asignatura;

    @NotNull(message = "El curso debe tener un docente asignado")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "docente_id", nullable = false)
    private Docente docente;

    @OneToMany(mappedBy = "curso", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Matricula> matriculas = new ArrayList<>();
}
