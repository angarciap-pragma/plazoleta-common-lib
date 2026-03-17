package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;

/**
 * Representa un conflicto funcional o de estado.
 */
public class ConflictException extends BusinessException {

    public ConflictException(final ErrorCode errorCode) {
        super(errorCode);
    }

    public ConflictException(final ErrorCode errorCode, final String message) {
        super(errorCode, message);
    }
}
