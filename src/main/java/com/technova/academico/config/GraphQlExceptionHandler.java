package com.technova.academico.config;

import com.technova.academico.exception.RecursoNoEncontradoException;
import com.technova.academico.exception.ValidacionNegocioException;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import jakarta.validation.ConstraintViolationException;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Component;

/**
 * Traduce las excepciones lanzadas por los servicios en errores GraphQL bien
 * formados (con "extensions.classification"), en lugar de dejar que se filtren
 * como errores genericos de tipo INTERNAL_ERROR.
 */
@Component
public class GraphQlExceptionHandler extends DataFetcherExceptionResolverAdapter {

    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        if (ex instanceof RecursoNoEncontradoException) {
            return buildError(ex, env, ErrorType.NOT_FOUND);
        }
        if (ex instanceof ValidacionNegocioException || ex instanceof ConstraintViolationException) {
            return buildError(ex, env, ErrorType.BAD_REQUEST);
        }
        return buildError(ex, env, ErrorType.INTERNAL_ERROR);
    }

    private GraphQLError buildError(Throwable ex, DataFetchingEnvironment env, ErrorType type) {
        return GraphqlErrorBuilder.newError(env)
                .message(ex.getMessage())
                .errorType(type)
                .build();
    }
}
