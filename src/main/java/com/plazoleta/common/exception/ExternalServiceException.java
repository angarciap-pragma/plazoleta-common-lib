package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;

/**
 * Representa un error al interactuar con dependencias externas.
 */
public class ExternalServiceException extends BusinessException {

    public ExternalServiceException(final ErrorCode errorCode) {
        super(errorCode);
    }

    public ExternalServiceException(final ErrorCode errorCode, final String message) {
        super(errorCode, message);
    }
}
