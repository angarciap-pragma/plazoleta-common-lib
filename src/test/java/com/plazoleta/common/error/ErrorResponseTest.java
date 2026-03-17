package com.plazoleta.common.error;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.OffsetDateTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ErrorResponseTest {

    @Test
    @DisplayName("should build error response with standard fields")
    void shouldBuildErrorResponseWithStandardFields() {
        OffsetDateTime timestamp = OffsetDateTime.parse("2026-03-13T10:15:30Z");

        ErrorResponse errorResponse = ErrorResponse.builder()
                .code("COMMON_400")
                .message("Invalid request")
                .status(400)
                .path("/api/test")
                .timestamp(timestamp)
                .build();

        assertThat(errorResponse.code()).isEqualTo("COMMON_400");
        assertThat(errorResponse.message()).isEqualTo("Invalid request");
        assertThat(errorResponse.status()).isEqualTo(400);
        assertThat(errorResponse.path()).isEqualTo("/api/test");
        assertThat(errorResponse.timestamp()).isEqualTo(timestamp);
    }
}
