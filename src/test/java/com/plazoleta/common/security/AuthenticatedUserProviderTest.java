package com.plazoleta.common.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

class AuthenticatedUserProviderTest {

    private final AuthenticatedUserProvider authenticatedUserProvider =
            new AuthenticatedUserProvider(new JwtClaimsExtractor());

    @AfterEach
    void clearContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void shouldExtractCurrentAuthenticatedUser() {
        Claims claims = Mockito.mock(Claims.class);
        when(claims.get("userId")).thenReturn(7L);
        when(claims.get("email")).thenReturn("owner@plazoleta.com");
        when(claims.get("role")).thenReturn("OWNER");

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken("owner@plazoleta.com", null);
        authentication.setDetails(claims);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        AuthenticatedUser authenticatedUser = authenticatedUserProvider.getCurrentUser();

        assertThat(authenticatedUser.userId()).isEqualTo(7L);
        assertThat(authenticatedUser.email()).isEqualTo("owner@plazoleta.com");
        assertThat(authenticatedUser.role()).isEqualTo("OWNER");
    }
}
