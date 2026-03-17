package com.plazoleta.common.exception;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.plazoleta.common.error.ErrorCode;
import com.plazoleta.common.error.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.core.MethodParameter;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    @DisplayName("should map business exception to standard response")
    void shouldMapBusinessExceptionToStandardResponse() {
        HttpServletRequest request = buildRequest("/api/users");
        BusinessException exception = new BadRequestException(TestErrorCode.BAD_REQUEST, "Invalid document");

        ResponseEntity<ErrorResponse> response = handler.handleBusinessException(exception, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("COMMON_400");
        assertThat(response.getBody().message()).isEqualTo("Invalid document");
        assertThat(response.getBody().status()).isEqualTo(400);
        assertThat(response.getBody().path()).isEqualTo("/api/users");
    }

    @Test
    @DisplayName("should map validation exception to standard response")
    void shouldMapValidationExceptionToStandardResponse() throws NoSuchMethodException {
        HttpServletRequest request = buildRequest("/api/restaurants");
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "request");
        bindingResult.addError(new FieldError("request", "name", "must not be blank"));
        bindingResult.addError(new FieldError("request", "nit", "must be numeric"));

        MethodParameter parameter = new MethodParameter(
                TestController.class.getDeclaredMethod("handle", TestRequest.class),
                0
        );

        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(parameter, bindingResult);

        ResponseEntity<ErrorResponse> response =
                handler.handleMethodArgumentNotValidException(exception, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("COMMON_400");
        assertThat(response.getBody().message()).isEqualTo("name: must not be blank, nit: must be numeric");
        assertThat(response.getBody().path()).isEqualTo("/api/restaurants");
    }

    @Test
    @DisplayName("should map constraint violation exception to standard response")
    void shouldMapConstraintViolationExceptionToStandardResponse() {
        HttpServletRequest request = buildRequest("/api/orders");
        ConstraintViolation<Object> violation = mockConstraintViolation();
        jakarta.validation.Path propertyPath = Mockito.mock(jakarta.validation.Path.class);
        when(propertyPath.toString()).thenReturn("createOrder.customerId");
        when(violation.getPropertyPath()).thenReturn(propertyPath);
        when(violation.getMessage()).thenReturn("must not be null");
        ConstraintViolationException exception = new ConstraintViolationException(Set.of(violation));

        ResponseEntity<ErrorResponse> response = handler.handleConstraintViolationException(exception, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("COMMON_400");
        assertThat(response.getBody().message()).isEqualTo("createOrder.customerId: must not be null");
        assertThat(response.getBody().path()).isEqualTo("/api/orders");
    }

    @Test
    @DisplayName("should map unexpected exception to internal server error")
    void shouldMapUnexpectedExceptionToInternalServerError() {
        HttpServletRequest request = buildRequest("/api/auth/login");

        ResponseEntity<ErrorResponse> response =
                handler.handleUnexpectedException(new IllegalStateException("boom"), request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("COMMON_500");
        assertThat(response.getBody().message()).isEqualTo("Unexpected internal server error");
        assertThat(response.getBody().path()).isEqualTo("/api/auth/login");
    }

    private HttpServletRequest buildRequest(final String path) {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI(path);
        return request;
    }

    @SuppressWarnings("unchecked")
    private ConstraintViolation<Object> mockConstraintViolation() {
        return mock(ConstraintViolation.class);
    }

    private enum TestErrorCode implements ErrorCode {
        BAD_REQUEST("COMMON_400", "Default bad request message", HttpStatus.BAD_REQUEST);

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

    private record TestRequest(String value) {
    }

    private static final class TestController {
        @SuppressWarnings("unused")
        public void handle(final TestRequest request) {
        }
    }
}
