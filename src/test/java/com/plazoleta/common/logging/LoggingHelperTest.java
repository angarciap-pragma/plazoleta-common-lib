package com.plazoleta.common.logging;

import static org.assertj.core.api.Assertions.assertThat;

import com.plazoleta.common.constants.ApiConstants;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

class LoggingHelperTest {

    @AfterEach
    void tearDown() {
        MDC.clear();
    }

    @Test
    @DisplayName("should read trace and request identifiers from mdc")
    void shouldReadTraceAndRequestIdentifiersFromMdc() {
        MDC.put(ApiConstants.TRACE_ID_MDC_KEY, "trace-123");
        MDC.put(ApiConstants.REQUEST_ID_MDC_KEY, "request-456");

        assertThat(LoggingHelper.getTraceId()).contains("trace-123");
        assertThat(LoggingHelper.getRequestId()).contains("request-456");
    }

    @Test
    @DisplayName("should return empty values when identifiers are missing")
    void shouldReturnEmptyValuesWhenIdentifiersAreMissing() {
        assertThat(LoggingHelper.getTraceId()).isEmpty();
        assertThat(LoggingHelper.getRequestId()).isEmpty();
    }
}
