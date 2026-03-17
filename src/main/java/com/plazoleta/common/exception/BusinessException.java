package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;
import lombok.Getter;

/**
 * Representa la excepción base reutilizable para reglas de negocio y errores funcionales.
 */
@Getter
public class BusinessException extends RuntimeException {

    private final String code;
    private final int status;

    public BusinessException(final ErrorCode errorCode) {
        this(errorCode, errorCode.defaultMessage());
    }

    public BusinessException(final ErrorCode errorCode, final String message) {
        super(message);
        this.code = errorCode.code();
        this.status = errorCode.status().value();
    }
}
