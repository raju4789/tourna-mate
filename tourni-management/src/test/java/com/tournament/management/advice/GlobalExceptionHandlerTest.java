package com.tournament.management.advice;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MissingServletRequestParameterException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void accessDeniedMapsTo403() {
        var response = handler.handleAccessDeniedException(new AccessDeniedException("Access Denied"));
        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }

    @Test
    void authenticationExceptionMapsTo401() {
        var response = handler.handleAuthenticationException(new AuthenticationException("Not authenticated") {});
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void unexpectedExceptionDoesNotLeakInternalMessage() {
        var response = handler.handleRuntimeException(
                new RuntimeException("SQL syntax error near 'secret_table' at line 1"));
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        String message = response.getBody().getErrorDetails().getErrorMessage();
        assertFalse(message.contains("secret_table"), "internal detail must not leak");
        assertEquals("An unexpected error occurred", message);
    }

    @Test
    void missingRequestParameterMapsTo400() {
        var response = handler.handleMissingRequestParameter(
                new MissingServletRequestParameterException("tournamentId", "Long"));
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }
}
