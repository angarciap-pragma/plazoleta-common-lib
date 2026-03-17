package com.plazoleta.common.logging;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;

import com.plazoleta.common.constants.ApiConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

class TraceIdFilterTest {

    private final TraceIdFilter filter = new TraceIdFilter();

    @AfterEach
    void tearDown() {
        MDC.clear();
    }

    @Test
    @DisplayName("should propagate incoming trace identifiers")
    void shouldPropagateIncomingTraceIdentifiers() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        request.addHeader(ApiConstants.TRACE_ID_HEADER, "trace-abc");
        request.addHeader(ApiConstants.REQUEST_ID_HEADER, "request-def");
        FilterChain filterChain = mock(FilterChain.class);

        doAnswer(invocation -> {
            assertThat(MDC.get(ApiConstants.TRACE_ID_MDC_KEY)).isEqualTo("trace-abc");
            assertThat(MDC.get(ApiConstants.REQUEST_ID_MDC_KEY)).isEqualTo("request-def");
            return null;
        }).when(filterChain).doFilter(request, response);

        filter.doFilter(request, response, filterChain);

        assertThat(response.getHeader(ApiConstants.TRACE_ID_HEADER)).isEqualTo("trace-abc");
        assertThat(response.getHeader(ApiConstants.REQUEST_ID_HEADER)).isEqualTo("request-def");
        assertThat(MDC.get(ApiConstants.TRACE_ID_MDC_KEY)).isNull();
        assertThat(MDC.get(ApiConstants.REQUEST_ID_MDC_KEY)).isNull();
    }

    @Test
    @DisplayName("should generate identifiers when headers are missing")
    void shouldGenerateIdentifiersWhenHeadersAreMissing() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        HttpServletResponse response = new MockHttpServletResponse();
        FilterChain filterChain = mock(FilterChain.class);

        filter.doFilter(request, response, filterChain);

        assertThat(((MockHttpServletResponse) response).getHeader(ApiConstants.TRACE_ID_HEADER)).isNotBlank();
        assertThat(((MockHttpServletResponse) response).getHeader(ApiConstants.REQUEST_ID_HEADER)).isNotBlank();
    }

    @Test
    @DisplayName("should generate identifiers when headers are blank")
    void shouldGenerateIdentifiersWhenHeadersAreBlank() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        request.addHeader(ApiConstants.TRACE_ID_HEADER, " ");
        request.addHeader(ApiConstants.REQUEST_ID_HEADER, "");
        FilterChain filterChain = mock(FilterChain.class);

        filter.doFilter(request, response, filterChain);

        assertThat(response.getHeader(ApiConstants.TRACE_ID_HEADER)).isNotBlank();
        assertThat(response.getHeader(ApiConstants.REQUEST_ID_HEADER)).isNotBlank();
        assertThat(response.getHeader(ApiConstants.TRACE_ID_HEADER)).isNotEqualTo(" ");
    }
}
