package com.plazoleta.common.logging;

import com.plazoleta.common.constants.ApiConstants;
import java.util.Optional;
import org.slf4j.MDC;

/**
 * Provee utilidades simples para consultar identificadores de trazabilidad activos.
 */
public final class LoggingHelper {

    private LoggingHelper() {
    }

    public static Optional<String> getTraceId() {
        return Optional.ofNullable(MDC.get(ApiConstants.TRACE_ID_MDC_KEY));
    }

    public static Optional<String> getRequestId() {
        return Optional.ofNullable(MDC.get(ApiConstants.REQUEST_ID_MDC_KEY));
    }
}
