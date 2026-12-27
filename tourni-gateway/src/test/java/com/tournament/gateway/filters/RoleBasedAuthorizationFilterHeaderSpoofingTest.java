package com.tournament.gateway.filters;

import com.tournament.gateway.security.JwtUtil;
import com.tournament.gateway.security.SecurityConstants;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.lang.reflect.Field;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * A client must never be able to spoof the trusted identity headers that the
 * gateway propagates downstream. If a client sends X-User-* headers, the gateway
 * must replace them with values derived from the validated JWT.
 */
class RoleBasedAuthorizationFilterHeaderSpoofingTest {

    @Test
    void clientSuppliedIdentityHeadersAreReplacedWithJwtDerivedValues() throws Exception {
        JwtUtil jwtUtil = mock(JwtUtil.class);
        RouteValidator routeValidator = new RouteValidator();
        String token = "valid-token";
        when(jwtUtil.isTokenExpired(token)).thenReturn(false);
        when(jwtUtil.extractUsername(token)).thenReturn("alice");
        when(jwtUtil.extractRoles(token)).thenReturn(List.of("USER"));
        when(jwtUtil.extractEmail(token)).thenReturn("alice@example.com");

        RoleBasedAuthorizationFilter filter = new RoleBasedAuthorizationFilter(routeValidator, jwtUtil);
        // Populate the @Value fields that Spring would normally inject.
        setField(filter, "tokenPrefix", "Bearer ");
        setField(filter, "authorizationHeaderString", "Authorization");
        setField(filter, "headerSkipLength", 7);

        RoleBasedAuthorizationFilter.Config config = new RoleBasedAuthorizationFilter.Config();
        config.setRequiredRoles(List.of("USER", "ADMIN"));
        GatewayFilter gatewayFilter = filter.apply(config);

        // Client tries to escalate by pre-seeding ADMIN headers in the request.
        ServerWebExchange exchange = MockServerWebExchange.from(
                MockServerHttpRequest.get("/api/v1/manage/tournaments")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .header(SecurityConstants.USER_HEADER, "evil")
                        .header(SecurityConstants.ROLES_HEADER, "ADMIN")
                        .header(SecurityConstants.EMAIL_HEADER, "evil@example.com")
                        .build());

        AtomicReference<ServerWebExchange> forwarded = new AtomicReference<>();
        gatewayFilter.filter(exchange, ex -> {
            forwarded.set(ex);
            return Mono.empty();
        }).block();

        HttpHeaders headers = forwarded.get().getRequest().getHeaders();

        // The spoofed values must be gone; only the JWT-derived identity remains.
        System.out.println("DEBUG_FORWARDED_USER=" + headers.get(SecurityConstants.USER_HEADER));
        System.out.println("DEBUG_FORWARDED_ROLES=" + headers.get(SecurityConstants.ROLES_HEADER));
        List<String> usernames = headerValues(headers, SecurityConstants.USER_HEADER);
        List<String> roles = headerValues(headers, SecurityConstants.ROLES_HEADER);

        assertFalse(usernames.contains("evil"), "spoofed username header must be removed");
        assertTrue(usernames.stream().allMatch(v -> v.equals("alice")),
                "username header must be JWT-derived only, was: " + usernames);
        assertTrue(roles.stream().noneMatch(v -> v.contains("ADMIN")),
                "roles header must not carry spoofed ADMIN, was: " + roles);
        assertTrue(roles.contains("USER"),
                "roles header must carry JWT-derived USER role, was: " + roles);
    }

    private static List<String> headerValues(HttpHeaders headers, String name) {
        List<String> values = headers.get(name);
        return values == null ? List.of() : values;
    }

    private static void setField(Object target, String name, Object value) throws Exception {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        field.set(target, value);
    }
}
