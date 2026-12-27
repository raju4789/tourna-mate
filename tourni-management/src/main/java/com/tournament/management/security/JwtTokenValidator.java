package com.tournament.management.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * Validates a bearer JWT and maps its claims to a {@link UserContext}.
 *
 * This is the authoritative source of caller identity in the management service.
 * Forwarded X-User-* headers are NOT trusted because they can be forged by anyone
 * who can reach this service directly.
 */
@Slf4j
@Component
public class JwtTokenValidator {

    @Value("${jwt.secret}")
    private String secretKey;

    /**
     * Validate the token signature and expiry and return the derived user context.
     *
     * @return the validated user context, or {@code null} if the token is invalid or expired.
     */
    public UserContext validate(String token) {
        if (token == null || token.isBlank()) {
            return null;
        }
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(getSignInKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            Date expiration = claims.getExpiration();
            if (expiration == null || expiration.before(new Date())) {
                return null;
            }

            String username = claims.getSubject();
            List<String> roles = extractRoles(claims.get("roles", String.class));
            String email = claims.get("email", String.class);

            return UserContext.builder()
                    .username(username)
                    .roles(roles)
                    .email(email)
                    .build();
        } catch (Exception e) {
            log.debug("Rejected invalid JWT: {}", e.getMessage());
            return null;
        }
    }

    private static List<String> extractRoles(String rolesStr) {
        if (rolesStr == null || rolesStr.isEmpty()) {
            return List.of();
        }
        return Arrays.stream(rolesStr.split(","))
                .map(String::trim)
                .filter(r -> !r.isEmpty())
                .toList();
    }

    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
