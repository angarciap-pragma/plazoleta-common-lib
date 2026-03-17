package com.plazoleta.common.logging;

import static org.assertj.core.api.Assertions.assertThat;

import com.plazoleta.common.constants.ApiConstants;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

class TraceLogHelperTest {

    @AfterEach
    void tearDown() {
        MDC.clear();
    }

    @Test
    @DisplayName("should build base context from trace identifiers")
    void shouldBuildBaseContextFromTraceIdentifiers() {
        MDC.put(ApiConstants.TRACE_ID_MDC_KEY, "trace-100");
        MDC.put(ApiConstants.REQUEST_ID_MDC_KEY, "request-200");

        Map<String, String> context = TraceLogHelper.buildBaseContext();

        assertThat(context)
                .containsEntry(LogConstants.TRACE_ID, "trace-100")
                .containsEntry(LogConstants.REQUEST_ID, "request-200");
    }

    @Test
    @DisplayName("should build user context including non blank user fields")
    void shouldBuildUserContextIncludingNonBlankUserFields() {
        MDC.put(ApiConstants.TRACE_ID_MDC_KEY, "trace-100");

        Map<String, String> context = TraceLogHelper.buildUserContext("15", "ADMIN", "user@mail.com");

        assertThat(context)
                .containsEntry(LogConstants.TRACE_ID, "trace-100")
                .containsEntry(LogConstants.USER_ID, "15")
                .containsEntry(LogConstants.ROLE, "ADMIN")
                .containsEntry(LogConstants.EMAIL, "user@mail.com");
    }

    @Test
    @DisplayName("should ignore blank user context values")
    void shouldIgnoreBlankUserContextValues() {
        Map<String, String> context = TraceLogHelper.buildUserContext(" ", null, "user@mail.com");

        assertThat(context)
                .doesNotContainKey(LogConstants.USER_ID)
                .doesNotContainKey(LogConstants.ROLE)
                .containsEntry(LogConstants.EMAIL, "user@mail.com");
    }

    @Test
    @DisplayName("should enrich context with request data")
    void shouldEnrichContextWithRequestData() {
        Map<String, String> baseContext = Map.of(LogConstants.TRACE_ID, "trace-300");

        Map<String, String> enrichedContext = TraceLogHelper.addRequestContext(
                baseContext,
                "POST",
                "/auth/login"
        );

        assertThat(enrichedContext)
                .containsEntry(LogConstants.TRACE_ID, "trace-300")
                .containsEntry(LogConstants.HTTP_METHOD, "POST")
                .containsEntry(LogConstants.PATH, "/auth/login");
    }
}
