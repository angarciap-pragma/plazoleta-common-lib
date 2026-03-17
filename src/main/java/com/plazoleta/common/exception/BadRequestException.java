package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;

/**
 * Representa un error de solicitud inválida.
 */
public class BadRequestException extends BusinessException {

    public BadRequestException(final ErrorCode errorCode) {
        super(errorCode);
    }

    public BadRequestException(final ErrorCode errorCode, final String message) {
        super(errorCode, message);
    }
}
