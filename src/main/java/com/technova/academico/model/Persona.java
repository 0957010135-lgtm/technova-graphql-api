package com.technova.academico.model;

import com.technova.academico.model.enums.EstadoCivil;
import com.technova.academico.model.enums.Sexo;
import com.technova.academico.model.enums.TipoIdentificacion;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

/**
 * Superclase mapeada que agrupa los datos de "informacion general" comunes a
 * cualquier persona dentro del sistema academico (Estudiante y Docente).
 *
 * <p>Se modela como {@code @MappedSuperclass} (y no como una tabla/entidad propia
 * con herencia JOINED) para mantener el modelo simple y evitar una tabla adicional
 * que requeriria normalizacion extra sin aportar valor al ejercicio de GraphQL.
 */
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Los nombres son obligatorios")
    @Column(nullable = false)
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Column(nullable = false)
    private String apellidos;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo debe tener un formato valido")
    @Column(nullable = false)
    private String correo;

    @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
    private LocalDate fechaNacimiento;

    @Enumerated(EnumType.STRING)
    private Sexo sexo;

    @Enumerated(EnumType.STRING)
    private EstadoCivil estadoCivil;

    /** Ej: "O+", "A-", "AB+". Se maneja como texto libre para simplificar el modelo. */
    private String tipoSangre;

    /** Autoidentificacion etnica, segun la clasificacion usada en Ecuador (texto libre). */
    private String etnia;

    @Enumerated(EnumType.STRING)
    private TipoIdentificacion tipoIdentificacion;

    @NotBlank(message = "El numero de identificacion es obligatorio")
    @Column(nullable = false, unique = true)
    private String numeroIdentificacion;

    /** Ej: "Ecuador, Guayas, Guayaquil, Tarqui". */
    private String lugarNacimiento;

    /** Ej: "Ecuador, Guayas, Guayaquil, Tarqui". */
    private String lugarResidencia;

    /** Indica si la persona tiene algun tipo de discapacidad registrada. */
    private Boolean discapacidad;

    private String nacionalidad;
}
