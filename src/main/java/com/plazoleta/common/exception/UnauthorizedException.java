package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;

/**
 * Representa un error cuando el usuario no está autenticado correctamente.
 */
public class UnauthorizedException extends BusinessException {

    public UnauthorizedException(final ErrorCode errorCode) {
        super(errorCode);
    }

    public UnauthorizedException(final ErrorCode errorCode, final String message) {
        super(errorCode, message);
    }
}
