package com.plazoleta.common.exception;

import com.plazoleta.common.error.ErrorCode;

/**
 * Representa un error cuando el token JWT ya expiró.
 */
public class TokenExpiredException extends BusinessException {

    public TokenExpiredException(final ErrorCode errorCode) {
        super(errorCode);
    }

    public TokenExpiredException(final ErrorCode errorCode, final String message) {
        super(errorCode, message);
    }
}
