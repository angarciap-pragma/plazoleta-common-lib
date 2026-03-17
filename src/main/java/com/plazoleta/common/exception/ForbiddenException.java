package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;

/**
 * Representa un error cuando el usuario no tiene permisos suficientes.
 */
public class ForbiddenException extends BusinessException {

    public ForbiddenException(final ErrorCode errorCode) {
        super(errorCode);
    }

    public ForbiddenException(final ErrorCode errorCode, final String message) {
        super(errorCode, message);
    }
}
