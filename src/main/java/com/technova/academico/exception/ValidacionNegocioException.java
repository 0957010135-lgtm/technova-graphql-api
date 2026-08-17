package com.technova.academico.exception;

/**
 * Se lanza cuando una operacion viola una regla de negocio (ej: cupo lleno,
 * estudiante ya matriculado en el mismo curso, correo duplicado).
 * Es traducida a un error GraphQL con codigo BAD_REQUEST.
 */
public class ValidacionNegocioException extends RuntimeException {
    public ValidacionNegocioException(String mensaje) {
        super(mensaje);
    }
}
