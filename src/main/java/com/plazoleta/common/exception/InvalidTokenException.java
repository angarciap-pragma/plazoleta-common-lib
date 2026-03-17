package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;

/**
 * Representa un error cuando el token no cumple las validaciones esperadas.
 */
public class InvalidTokenException extends BusinessException {

    public InvalidTokenException(final ErrorCode errorCode) {
        super(errorCode);
    }

    public InvalidTokenException(final ErrorCode errorCode, final String message) {
        super(errorCode, message);
    }
}
