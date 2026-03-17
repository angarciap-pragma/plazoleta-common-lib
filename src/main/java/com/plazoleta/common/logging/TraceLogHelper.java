package com.plazoleta.common.logging;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Provee una forma consistente de construir contexto de trazabilidad para logs.
 */
public final class TraceLogHelper {

    private TraceLogHelper() {
    }

    public static Map<String, String> buildBaseContext() {
        Map<String, String> context = new LinkedHashMap<>();
        LoggingHelper.getTraceId().ifPresent(traceId -> context.put(LogConstants.TRACE_ID, traceId));
        LoggingHelper.getRequestId().ifPresent(requestId -> context.put(LogConstants.REQUEST_ID, requestId));
        return context;
    }

    public static Map<String, String> buildUserContext(
            final String userId,
            final String role,
            final String email
    ) {
        Map<String, String> context = buildBaseContext();
        putIfHasText(context, LogConstants.USER_ID, userId);
        putIfHasText(context, LogConstants.ROLE, role);
        putIfHasText(context, LogConstants.EMAIL, email);
        return context;
    }

    public static Map<String, String> addRequestContext(
            final Map<String, String> context,
            final String method,
            final String path
    ) {
        Map<String, String> enrichedContext = new LinkedHashMap<>(context);
        putIfHasText(enrichedContext, LogConstants.HTTP_METHOD, method);
        putIfHasText(enrichedContext, LogConstants.PATH, path);
        return enrichedContext;
    }

    private static void putIfHasText(
            final Map<String, String> context,
            final String key,
            final String value
    ) {
        if (value != null && !value.isBlank()) {
            context.put(key, value);
        }
    }
}
