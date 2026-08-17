package com.technova.academico.model;

import com.technova.academico.model.enums.EstadoMatricula;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

/**
 * Entidad "puente" entre Estudiante y Curso. Se modela como entidad propia
 * (y no como una simple relacion N:M) porque una matricula tiene datos propios
 * relevantes para el negocio: fecha, estado academico y nota final.
 */
@Entity
@Table(name = "matriculas", uniqueConstraints = {
        // Un mismo estudiante no puede matricularse dos veces en el mismo curso
        @UniqueConstraint(columnNames = {"estudiante_id", "curso_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"estudiante", "curso"})
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha de matricula es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaMatricula;

    @NotNull(message = "El estado de la matricula es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoMatricula estado;

    /** Nota final sobre 10 o 20 segun la institucion; nula mientras el curso este activo. */
    @DecimalMin(value = "0.0", message = "La nota no puede ser negativa")
    @DecimalMax(value = "20.0", message = "La nota no puede ser mayor a 20")
    private Double notaFinal;

    @NotNull(message = "La matricula debe pertenecer a un estudiante")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    @NotNull(message = "La matricula debe pertenecer a un curso")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;
}
