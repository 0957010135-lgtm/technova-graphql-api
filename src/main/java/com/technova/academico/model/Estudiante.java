package com.technova.academico.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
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
 * Representa a un estudiante de TechNova University.
 * Un estudiante puede tener muchas matriculas (una por cada curso en el que se inscribe).
 */
@Entity
@Table(name = "estudiantes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString(callSuper = true, exclude = "matriculas")
public class Estudiante extends Persona {

    @NotBlank(message = "El codigo de estudiante es obligatorio")
    @Column(nullable = false, unique = true)
    private String codigoEstudiante;

    @OneToMany(mappedBy = "estudiante", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Matricula> matriculas = new ArrayList<>();
}
