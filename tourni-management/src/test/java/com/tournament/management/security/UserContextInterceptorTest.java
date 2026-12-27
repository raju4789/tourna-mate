package com.tournament.management.security;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * The management service must derive the caller identity from a validated JWT,
 * never from the client-supplied X-User-* headers. A forged header alone must
 * not grant ADMIN.
 */
class UserContextInterceptorTest {

    @AfterEach
    void cleanup() {
        UserContextHolder.clear();
    }

    @Test
    void forgedIdentityHeadersWithoutValidTokenDoNotGrantAdmin() {
        JwtTokenValidator validator = mock(JwtTokenValidator.class);
        UserContextInterceptor interceptor = new UserContextInterceptor(validator);

        MockHttpServletRequest req = new MockHttpServletRequest();
        req.addHeader(SecurityConstants.USER_HEADER, "evil");
        req.addHeader(SecurityConstants.ROLES_HEADER, "ADMIN");
        // no Authorization header at all

        interceptor.preHandle(req, new MockHttpServletResponse(), new Object());

        UserContext ctx = UserContextHolder.getContext();
        assertFalse(ctx.isAdmin(), "forged ADMIN header must not grant admin");
        assertTrue(ctx.getUsername() == null || ctx.getUsername().isEmpty(),
                "forged username header must not populate the caller identity");
    }

    @Test
    void invalidOrExpiredTokenYieldsNoPrivileges() {
        JwtTokenValidator validator = mock(JwtTokenValidator.class);
        when(validator.validate(any())).thenReturn(null);
        UserContextInterceptor interceptor = new UserContextInterceptor(validator);

        MockHttpServletRequest req = new MockHttpServletRequest();
        req.addHeader("Authorization", "Bearer invalid.token.value");
        req.addHeader(SecurityConstants.ROLES_HEADER, "ADMIN");

        interceptor.preHandle(req, new MockHttpServletResponse(), new Object());

        UserContext ctx = UserContextHolder.getContext();
        assertFalse(ctx.isAdmin(), "invalid token must not grant admin");
        assertTrue(ctx.getUsername() == null, "invalid token must not populate identity");
    }

    @Test
    void validTokenPopulatesContextFromClaimsAndIgnoresSpoofedHeaders() {
        JwtTokenValidator validator = mock(JwtTokenValidator.class);
        UserContext fromToken = UserContext.builder()
                .username("alice")
                .roles(List.of("USER"))
                .email("alice@example.com")
                .build();
        when(validator.validate(any())).thenReturn(fromToken);
        UserContextInterceptor interceptor = new UserContextInterceptor(validator);

        MockHttpServletRequest req = new MockHttpServletRequest();
        req.addHeader("Authorization", "Bearer good.token.value");
        // spoofed admin header must be ignored even when a valid token is present
        req.addHeader(SecurityConstants.ROLES_HEADER, "ADMIN");

        interceptor.preHandle(req, new MockHttpServletResponse(), new Object());

        UserContext ctx = UserContextHolder.getContext();
        assertEquals("alice", ctx.getUsername());
        assertFalse(ctx.isAdmin(), "spoofed ADMIN header must be ignored");
        assertTrue(ctx.hasRole("USER"));
    }
}
