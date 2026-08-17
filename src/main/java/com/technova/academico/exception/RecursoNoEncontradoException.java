package com.technova.academico.exception;

/**
 * Se lanza cuando se solicita o referencia una entidad (por id) que no existe
 * en la base de datos. Es traducida a un error GraphQL con codigo NOT_FOUND
 * por el GraphQlExceptionHandler.
 */
public class RecursoNoEncontradoException extends RuntimeException {
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
