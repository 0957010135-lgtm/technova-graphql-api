package com.technova.academico.model.enums;

/**
 * Representa el estado academico de una matricula durante y despues del curso.
 */
public enum EstadoMatricula {
    /** El estudiante esta cursando actualmente la asignatura. */
    ACTIVA,
    /** El estudiante se retiro del curso antes de finalizarlo. */
    RETIRADA,
    /** El estudiante finalizo el curso y obtuvo una nota aprobatoria. */
    APROBADA,
    /** El estudiante finalizo el curso pero no alcanzo la nota minima. */
    REPROBADA
}
