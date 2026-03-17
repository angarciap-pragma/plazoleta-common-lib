package com.plazoleta.common.error;

import org.springframework.http.HttpStatus;

/**
 * Define el contrato mínimo para los códigos de error reutilizables.
 */
public interface ErrorCode {

    String code();

    String defaultMessage();

    HttpStatus status();
}
