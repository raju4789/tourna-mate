package com.tournament.management.security;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Populates the request-scoped {@link UserContext} from a validated bearer JWT.
 *
 * The X-User-* headers forwarded by the gateway are intentionally NOT read here:
 * they are client-forgeable when this service is reachable directly, so trusting
 * them would be an authentication bypass. The JWT signature is the trust anchor.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UserContextInterceptor implements HandlerInterceptor {

    private static final String AUTH_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";

    private final JwtTokenValidator jwtTokenValidator;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String authHeader = request.getHeader(AUTH_HEADER);
        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            String token = authHeader.substring(BEARER_PREFIX.length()).trim();
            UserContext userContext = jwtTokenValidator.validate(token);
            if (userContext != null) {
                UserContextHolder.setContext(userContext);
                log.debug("User context set from JWT: {} with roles {}",
                        userContext.getUsername(), userContext.getRoles());
            }
        }
        // If no valid token, context stays empty -> @RequiresAdmin/@RequiresUser deny.
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        UserContextHolder.clear();
    }
}
