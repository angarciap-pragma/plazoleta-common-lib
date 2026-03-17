package com.plazoleta.common.exception;

import static org.assertj.core.api.Assertions.assertThat;

import com.plazoleta.common.error.ErrorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class BusinessExceptionTest {

    @Test
    @DisplayName("should create business exception with default error code message")
    void shouldCreateBusinessExceptionWithDefaultErrorCodeMessage() {
        BusinessException exception = new BusinessException(TestErrorCode.BAD_REQUEST);

        assertThat(exception.getCode()).isEqualTo("COMMON_400");
        assertThat(exception.getStatus()).isEqualTo(400);
        assertThat(exception.getMessage()).isEqualTo("Default bad request message");
    }

    @Test
    @DisplayName("should override business exception message")
    void shouldOverrideBusinessExceptionMessage() {
        BusinessException exception = new BusinessException(TestErrorCode.NOT_FOUND, "User was not found");

        assertThat(exception.getCode()).isEqualTo("COMMON_404");
        assertThat(exception.getStatus()).isEqualTo(404);
        assertThat(exception.getMessage()).isEqualTo("User was not found");
    }

    private enum TestErrorCode implements ErrorCode {
        BAD_REQUEST("COMMON_400", "Default bad request message", HttpStatus.BAD_REQUEST),
        NOT_FOUND("COMMON_404", "Default not found message", HttpStatus.NOT_FOUND);

        private final String code;
        private final String defaultMessage;
        private final HttpStatus status;

        TestErrorCode(final String code, final String defaultMessage, final HttpStatus status) {
            this.code = code;
            this.defaultMessage = defaultMessage;
            this.status = status;
        }

        @Override
        public String code() {
            return code;
        }

        @Override
        public String defaultMessage() {
            return defaultMessage;
        }

        @Override
        public HttpStatus status() {
            return status;
        }
    }
}
