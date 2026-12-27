package com.tournament.controller;

import com.tournament.service.auth.AppAuthenticationService;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Guards against unauthenticated token minting.
 *
 * The service previously exposed generateToken(String) which minted a valid JWT
 * for any username with no credentials. It backed a (malformed, unreachable)
 * GET /api/v1/auth/generateToken endpoint. Both must not exist, otherwise a
 * trivial mapping fix resurrects a full authentication bypass.
 *
 * The HTTP-level routing/404 assertion is covered separately by the global
 * exception handler work, so this guard targets the service contract directly.
 */
class AppAuthenticationControllerSecurityTest {

    @Test
    void serviceDoesNotExposeCredentiallessGenerateToken() {
        boolean hasGenerateTokenMethod = Arrays.stream(AppAuthenticationService.class.getMethods())
                .anyMatch(m -> m.getName().equals("generateToken") && m.getParameterCount() == 1);
        assertFalse(hasGenerateTokenMethod,
                "AppAuthenticationService must not expose generateToken(String) for unauthenticated callers");
    }
}
