package com.wisevra.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import reactor.core.publisher.Mono;

public class ErrorUtils {

    public static <T> Mono<T> notFound(String message) {
        return Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, message));
    }

    public static Throwable mapDatabaseError(Throwable ex) {
        // Erro de sintaxe SQL (R2DBC)
        if (ex.getClass().getName().equals("io.r2dbc.postgresql.ExceptionFactory$PostgresqlBadGrammarException") ||
            ex.getClass().getName().equals("org.springframework.r2dbc.BadSqlGrammarException")) {
            return new ResponseStatusException(HttpStatus.BAD_REQUEST, "Erro de sintaxe SQL", ex);
        }
        // Banco de dados não disponível
        if (ex.getClass().getName().equals("io.r2dbc.postgresql.ExceptionFactory$PostgresqlNonTransientResourceException") ||
            ex.getClass().getName().equals("org.springframework.dao.DataAccessResourceFailureException")) {
            return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Banco de dados indisponível", ex);
        }
        // Violação de integridade
        if (ex.getClass().getName().equals("org.springframework.dao.DataIntegrityViolationException")) {
            return new ResponseStatusException(HttpStatus.CONFLICT, "Violação de integridade de dados", ex);
        }
        // Chave duplicada
        if (ex.getClass().getName().equals("org.springframework.dao.DuplicateKeyException")) {
            return new ResponseStatusException(HttpStatus.CONFLICT, "Chave duplicada", ex);
        }
        // Erro temporário/transiente
        if (ex.getClass().getName().equals("io.r2dbc.postgresql.ExceptionFactory$PostgresqlTransientException")) {
            return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Erro temporário no banco de dados", ex);
        }
        // Parâmetro inválido
        if (ex instanceof IllegalArgumentException) {
            return new ResponseStatusException(HttpStatus.BAD_REQUEST, "Parâmetro inválido", ex);
        }
        // Exceção genérica do driver JDBC PostgreSQL
        if (ex.getClass().getName().equals("org.postgresql.util.PSQLException")) {
            return new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro do driver PostgreSQL", ex);
        }
        // Fallback para erro inesperado
        return new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro inesperado", ex);
    }
}