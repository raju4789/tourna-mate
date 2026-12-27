package com.tournament.controller;

import com.tournament.config.security.SecurityFilterConfig;
import com.tournament.service.auth.AppAuthenticationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Locks the identity service's authorization posture:
 * - endpoints not explicitly permitted must be denied (explicit default-deny);
 * - the auth API must not advertise a wildcard CORS origin.
 */
@WebMvcTest(controllers = AppAuthenticationController.class)
@Import(SecurityFilterConfig.class)
class IdentitySecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AppAuthenticationService appAuthenticationService;

    @Test
    void unmatchedPathIsDeniedByDefault() throws Exception {
        mockMvc.perform(get("/api/v1/something-not-permitted"))
                .andExpect(status().isForbidden());
    }

    @Test
    void authEndpointDoesNotAdvertiseWildcardCorsOrigin() throws Exception {
        mockMvc.perform(options("/api/v1/auth/authenticate")
                        .header("Origin", "http://evil.example.com")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(header().doesNotExist("Access-Control-Allow-Origin"));
    }
}
