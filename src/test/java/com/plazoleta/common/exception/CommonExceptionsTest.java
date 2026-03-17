package com.plazoleta.common.exception;

import static org.assertj.core.api.Assertions.assertThat;

import com.plazoleta.common.error.ErrorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class CommonExceptionsTest {

    @Test
    @DisplayName("should create bad request exception with default message")
    void shouldCreateBadRequestExceptionWithDefaultMessage() {
        BadRequestException exception = new BadRequestException(TestErrorCode.BAD_REQUEST);

        assertThat(exception.getCode()).isEqualTo("COMMON_400");
        assertThat(exception.getStatus()).isEqualTo(400);
        assertThat(exception.getMessage()).isEqualTo("Bad request");
    }

    @Test
    @DisplayName("should create conflict exception with custom message")
    void shouldCreateConflictExceptionWithCustomMessage() {
        ConflictException exception = new ConflictException(TestErrorCode.CONFLICT, "Order already assigned");

        assertThat(exception.getCode()).isEqualTo("COMMON_409");
        assertThat(exception.getStatus()).isEqualTo(409);
        assertThat(exception.getMessage()).isEqualTo("Order already assigned");
    }

    @Test
    @DisplayName("should create resource not found exception with default message")
    void shouldCreateResourceNotFoundExceptionWithDefaultMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException(TestErrorCode.NOT_FOUND);

        assertThat(exception.getCode()).isEqualTo("COMMON_404");
        assertThat(exception.getStatus()).isEqualTo(404);
        assertThat(exception.getMessage()).isEqualTo("Resource not found");
    }

    @Test
    @DisplayName("should create forbidden exception with custom message")
    void shouldCreateForbiddenExceptionWithCustomMessage() {
        ForbiddenException exception = new ForbiddenException(TestErrorCode.FORBIDDEN, "Access denied");

        assertThat(exception.getCode()).isEqualTo("COMMON_403");
        assertThat(exception.getStatus()).isEqualTo(403);
        assertThat(exception.getMessage()).isEqualTo("Access denied");
    }

    @Test
    @DisplayName("should create unauthorized exception with default message")
    void shouldCreateUnauthorizedExceptionWithDefaultMessage() {
        UnauthorizedException exception = new UnauthorizedException(TestErrorCode.UNAUTHORIZED);

        assertThat(exception.getCode()).isEqualTo("COMMON_401");
        assertThat(exception.getStatus()).isEqualTo(401);
        assertThat(exception.getMessage()).isEqualTo("Unauthorized");
    }

    @Test
    @DisplayName("should create external service exception with custom message")
    void shouldCreateExternalServiceExceptionWithCustomMessage() {
        ExternalServiceException exception = new ExternalServiceException(
                TestErrorCode.EXTERNAL_SERVICE,
                "Messaging provider unavailable"
        );

        assertThat(exception.getCode()).isEqualTo("COMMON_503");
        assertThat(exception.getStatus()).isEqualTo(503);
        assertThat(exception.getMessage()).isEqualTo("Messaging provider unavailable");
    }

    @Test
    @DisplayName("should create invalid token exception with custom message")
    void shouldCreateInvalidTokenExceptionWithCustomMessage() {
        InvalidTokenException exception = new InvalidTokenException(TestErrorCode.INVALID_TOKEN, "Malformed token");

        assertThat(exception.getCode()).isEqualTo("SECURITY_401_INVALID_TOKEN");
        assertThat(exception.getStatus()).isEqualTo(401);
        assertThat(exception.getMessage()).isEqualTo("Malformed token");
    }

    @Test
    @DisplayName("should create token expired exception with custom message")
    void shouldCreateTokenExpiredExceptionWithCustomMessage() {
        TokenExpiredException exception = new TokenExpiredException(TestErrorCode.TOKEN_EXPIRED, "Expired token");

        assertThat(exception.getCode()).isEqualTo("SECURITY_401_TOKEN_EXPIRED");
        assertThat(exception.getStatus()).isEqualTo(401);
        assertThat(exception.getMessage()).isEqualTo("Expired token");
    }

    @Test
    @DisplayName("should create conflict exception with default message")
    void shouldCreateConflictExceptionWithDefaultMessage() {
        ConflictException exception = new ConflictException(TestErrorCode.CONFLICT);

        assertThat(exception.getCode()).isEqualTo("COMMON_409");
        assertThat(exception.getStatus()).isEqualTo(409);
        assertThat(exception.getMessage()).isEqualTo("Conflict");
    }

    @Test
    @DisplayName("should create resource not found exception with custom message")
    void shouldCreateResourceNotFoundExceptionWithCustomMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException(
                TestErrorCode.NOT_FOUND,
                "Restaurant was not found"
        );

        assertThat(exception.getCode()).isEqualTo("COMMON_404");
        assertThat(exception.getStatus()).isEqualTo(404);
        assertThat(exception.getMessage()).isEqualTo("Restaurant was not found");
    }

    @Test
    @DisplayName("should create forbidden exception with default message")
    void shouldCreateForbiddenExceptionWithDefaultMessage() {
        ForbiddenException exception = new ForbiddenException(TestErrorCode.FORBIDDEN);

        assertThat(exception.getCode()).isEqualTo("COMMON_403");
        assertThat(exception.getStatus()).isEqualTo(403);
        assertThat(exception.getMessage()).isEqualTo("Forbidden");
    }

    @Test
    @DisplayName("should create unauthorized exception with custom message")
    void shouldCreateUnauthorizedExceptionWithCustomMessage() {
        UnauthorizedException exception = new UnauthorizedException(
                TestErrorCode.UNAUTHORIZED,
                "Missing authentication"
        );

        assertThat(exception.getCode()).isEqualTo("COMMON_401");
        assertThat(exception.getStatus()).isEqualTo(401);
        assertThat(exception.getMessage()).isEqualTo("Missing authentication");
    }

    @Test
    @DisplayName("should create external service exception with default message")
    void shouldCreateExternalServiceExceptionWithDefaultMessage() {
        ExternalServiceException exception = new ExternalServiceException(TestErrorCode.EXTERNAL_SERVICE);

        assertThat(exception.getCode()).isEqualTo("COMMON_503");
        assertThat(exception.getStatus()).isEqualTo(503);
        assertThat(exception.getMessage()).isEqualTo("External service error");
    }

    private enum TestErrorCode implements ErrorCode {
        BAD_REQUEST("COMMON_400", "Bad request", HttpStatus.BAD_REQUEST),
        CONFLICT("COMMON_409", "Conflict", HttpStatus.CONFLICT),
        NOT_FOUND("COMMON_404", "Resource not found", HttpStatus.NOT_FOUND),
        FORBIDDEN("COMMON_403", "Forbidden", HttpStatus.FORBIDDEN),
        UNAUTHORIZED("COMMON_401", "Unauthorized", HttpStatus.UNAUTHORIZED),
        EXTERNAL_SERVICE("COMMON_503", "External service error", HttpStatus.SERVICE_UNAVAILABLE),
        INVALID_TOKEN("SECURITY_401_INVALID_TOKEN", "Invalid JWT token", HttpStatus.UNAUTHORIZED),
        TOKEN_EXPIRED("SECURITY_401_TOKEN_EXPIRED", "JWT token expired", HttpStatus.UNAUTHORIZED);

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
