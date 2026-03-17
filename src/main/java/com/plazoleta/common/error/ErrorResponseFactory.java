package com.plazoleta.common.error;

import java.time.OffsetDateTime;

/**
 * Construye respuestas de error estándar de manera consistente.
 */
public final class ErrorResponseFactory {

    private ErrorResponseFactory() {
    }

    public static ErrorResponse from(
            final String code,
            final String message,
            final int status,
            final String path
    ) {
        return ErrorResponse.builder()
                .code(code)
                .message(message)
                .status(status)
                .path(path)
                .timestamp(OffsetDateTime.now())
                .build();
    }
}
