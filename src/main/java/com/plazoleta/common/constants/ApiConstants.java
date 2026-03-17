package com.plazoleta.common.constants;

/**
 * Centraliza constantes HTTP y de trazabilidad compartidas.
 */
public final class ApiConstants {

    public static final String TRACE_ID_HEADER = "X-Trace-Id";
    public static final String REQUEST_ID_HEADER = "X-Request-Id";
    public static final String TRACE_ID_MDC_KEY = "traceId";
    public static final String REQUEST_ID_MDC_KEY = "requestId";

    private ApiConstants() {
    }
}
