package com.plazoleta.common.logging;

import com.plazoleta.common.constants.ApiConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;
import org.slf4j.MDC;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Garantiza que cada petición tenga identificadores de trazabilidad reutilizables.
 */
public class TraceIdFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            final HttpServletRequest request,
            final HttpServletResponse response,
            final FilterChain filterChain
    ) throws ServletException, IOException {
        String traceId = resolveOrGenerate(request.getHeader(ApiConstants.TRACE_ID_HEADER));
        String requestId = resolveOrGenerate(request.getHeader(ApiConstants.REQUEST_ID_HEADER));

        response.setHeader(ApiConstants.TRACE_ID_HEADER, traceId);
        response.setHeader(ApiConstants.REQUEST_ID_HEADER, requestId);

        try {
            MDC.put(ApiConstants.TRACE_ID_MDC_KEY, traceId);
            MDC.put(ApiConstants.REQUEST_ID_MDC_KEY, requestId);
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove(ApiConstants.TRACE_ID_MDC_KEY);
            MDC.remove(ApiConstants.REQUEST_ID_MDC_KEY);
        }
    }

    private String resolveOrGenerate(final String headerValue) {
        return headerValue != null && !headerValue.isBlank()
                ? headerValue
                : UUID.randomUUID().toString();
    }
}
