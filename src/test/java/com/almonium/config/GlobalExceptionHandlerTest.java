package com.almonium.config;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.learning.cover.client.WikimediaBusyException;
import com.almonium.util.dto.ApiResponse;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.context.request.async.AsyncRequestNotUsableException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@SuppressWarnings("DataFlowIssue")
class GlobalExceptionHandlerTest {

    GlobalExceptionHandler exceptionHandler;

    @BeforeEach
    void setUp() {
        exceptionHandler = new GlobalExceptionHandler();
    }

    @DisplayName("Should tell the caller when to come back when Wikimedia has no room")
    @Test
    void givenWikimediaBusyException_whenHandleException_thenRespondWithTooManyRequestsAndRetryAfter() {
        WikimediaBusyException ex =
                new WikimediaBusyException("Other works are being searched on Wikimedia", Duration.ofSeconds(60));

        ResponseEntity<ApiResponse> response = exceptionHandler.handleWikimediaBusyException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.TOO_MANY_REQUESTS);
        assertThat(response.getHeaders().getFirst(HttpHeaders.RETRY_AFTER)).isEqualTo("60");
        assertThat(response.getBody().success()).isFalse();
    }

    @DisplayName("Should write nothing when the client left before the response was written")
    @Test
    void givenClientDisconnected_whenHandleException_thenRespondWithNothing() {
        assertThat(exceptionHandler.handleGlobalException(new AsyncRequestNotUsableException(
                        "ServletOutputStream failed to write", new IOException("Broken pipe"))))
                .isNull();
        assertThat(exceptionHandler.handleGlobalException(new HttpMessageNotWritableException(
                        "Could not write JSON", new IOException("Connection reset by peer"))))
                .isNull();
    }

    @DisplayName("Should still fail when it is another service that dropped the connection")
    @Test
    void givenOutboundConnectionReset_whenHandleException_thenRespondWithServerError() {
        ResponseEntity<ApiResponse> response = exceptionHandler.handleGlobalException(
                new ResourceAccessException("I/O error on GET request", new IOException("Connection reset by peer")));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DisplayName("Should handle BadCredentialsException")
    @Test
    void givenBadCredentialsException_whenHandleException_thenRespondWithUnauthorized() {
        BadCredentialsException ex = new BadCredentialsException("Bad credentials");

        ResponseEntity<ApiResponse> response = exceptionHandler.handleBadCredentialsException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
        assertThat(response.getBody().message()).isEqualTo(ex.getMessage());
        assertThat(response.getBody().success()).isFalse();
    }

    @DisplayName("Should keep the status and reason of a ResponseStatusException")
    @Test
    void givenResponseStatusException_whenHandleException_thenRespondWithItsStatus() {
        ResponseStatusException ex = new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid publication request: sourceHash must not be blank");

        ResponseEntity<ApiResponse> response = exceptionHandler.handleResponseStatusException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().success()).isFalse();
        assertThat(response.getBody().message()).isEqualTo("Invalid publication request: sourceHash must not be blank");
    }

    @DisplayName("Should fall back to a generic message when a ResponseStatusException has no reason")
    @Test
    void givenResponseStatusExceptionWithoutReason_whenHandleException_thenRespondWithGenericMessage() {
        ResponseStatusException ex = new ResponseStatusException(HttpStatus.UNAUTHORIZED);

        ResponseEntity<ApiResponse> response = exceptionHandler.handleResponseStatusException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
        assertThat(response.getBody().message()).isEqualTo("Request rejected");
    }

    @DisplayName("Should handle NoResourceFoundException")
    @Test
    void givenNoResourceFoundException_whenHandleException_thenRespondWithNotFound() {
        // Arrange
        HttpMethod method = HttpMethod.GET;
        String resourcePath = "/non-existent-resource";
        NoResourceFoundException ex = new NoResourceFoundException(method, resourcePath, null);

        ResponseEntity<ApiResponse> response = exceptionHandler.handleNoResourceFoundException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @SuppressWarnings("unchecked")
    @DisplayName("Should handle MethodArgumentNotValidException")
    @Test
    void givenMethodArgumentNotValidException_whenHandleException_thenRespondWithBadRequest() {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "objectName");
        bindingResult.addError(new FieldError("objectName", "field", "defaultMessage"));
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<Object> response = exceptionHandler.handleMethodArgumentNotValid(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        Map<String, String> errors = (Map<String, String>) response.getBody();
        assertThat(errors).containsEntry("field", "defaultMessage");
    }

    @DisplayName("Should handle HttpRequestMethodNotSupportedException")
    @Test
    void givenHttpRequestMethodNotSupportedException_whenHandleException_thenRespondWithMethodNotAllowed() {
        HttpRequestMethodNotSupportedException ex = new HttpRequestMethodNotSupportedException("POST");

        ResponseEntity<ApiResponse> response = exceptionHandler.handleHttpRequestMethodNotSupportedException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.METHOD_NOT_ALLOWED);
        assertThat(response.getBody().message()).isEqualTo(ex.getMessage());
        assertThat(response.getBody().success()).isFalse();
    }

    @DisplayName("Should handle an optimistic locking conflict")
    @Test
    void givenOptimisticLockingFailure_whenHandleException_thenRespondWithConflict() {
        var ex = new OptimisticLockingFailureException("stale relationship");

        ResponseEntity<ApiResponse> response = exceptionHandler.handleDataConflictException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(response.getBody().success()).isFalse();
    }

    @DisplayName("Should map an external API failure without exposing provider details")
    @Test
    void givenApiIntegrationFailure_whenHandleException_thenRespondWithBadGateway() {
        ResponseEntity<ApiResponse> response =
                exceptionHandler.handleApiIntegrationException(new ApiIntegrationException("provider response body"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_GATEWAY);
        assertThat(response.getBody().message()).isEqualTo("An external service is temporarily unavailable");
    }

    @DisplayName("Should handle general Exception")
    @Test
    void givenException_whenHandleException_thenRespondWithInternalServerError() {
        Exception ex = new Exception("Something went wrong");

        ResponseEntity<ApiResponse> response = exceptionHandler.handleGlobalException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody().message()).isEqualTo(ex.getMessage());
        assertThat(response.getBody().success()).isFalse();
    }
}
