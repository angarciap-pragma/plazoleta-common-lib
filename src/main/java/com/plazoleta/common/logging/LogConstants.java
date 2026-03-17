package com.plazoleta.common.logging;

/**
 * Centraliza claves comunes para enriquecer logs estructurados.
 */
public final class LogConstants {

    public static final String TRACE_ID = "traceId";
    public static final String REQUEST_ID = "requestId";
    public static final String USER_ID = "userId";
    public static final String ROLE = "role";
    public static final String EMAIL = "email";
    public static final String HTTP_METHOD = "httpMethod";
    public static final String PATH = "path";

    private LogConstants() {
    }
}
