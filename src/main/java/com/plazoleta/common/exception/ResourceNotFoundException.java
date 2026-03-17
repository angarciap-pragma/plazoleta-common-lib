package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;

/**
 * Representa un error cuando un recurso requerido no existe.
 */
public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(final ErrorCode errorCode) {
        super(errorCode);
    }

    public ResourceNotFoundException(final ErrorCode errorCode, final String message) {
        super(errorCode, message);
    }
}
