package com.plazoleta.common.security;

import static org.assertj.core.api.Assertions.assertThat;

import com.plazoleta.common.properties.JwtSecurityProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BaseSecurityConfigTest {

    private final BaseSecurityConfig baseSecurityConfig = new BaseSecurityConfig();

    @Test
    @DisplayName("should create jwt claims extractor bean")
    void shouldCreateJwtClaimsExtractorBean() {
        assertThat(baseSecurityConfig.jwtClaimsExtractor()).isNotNull();
    }

    @Test
    @DisplayName("should create jwt token validator bean")
    void shouldCreateJwtTokenValidatorBean() {
        JwtSecurityProperties properties = new JwtSecurityProperties();
        properties.setSecret("this-is-a-shared-secret-key-with-safe-length-123456");
        properties.setIssuer("plazoleta-auth");

        assertThat(baseSecurityConfig.jwtTokenValidator(properties)).isNotNull();
    }

    @Test
    @DisplayName("should create jwt authentication filter bean")
    void shouldCreateJwtAuthenticationFilterBean() {
        JwtSecurityProperties properties = new JwtSecurityProperties();
        properties.setSecret("this-is-a-shared-secret-key-with-safe-length-123456");
        properties.setIssuer("plazoleta-auth");
        JwtTokenValidator validator = new JwtTokenValidator(properties);
        JwtClaimsExtractor extractor = new JwtClaimsExtractor();

        assertThat(baseSecurityConfig.jwtAuthenticationFilter(validator, extractor, properties)).isNotNull();
    }

    @Test
    @DisplayName("should create authenticated user provider bean")
    void shouldCreateAuthenticatedUserProviderBean() {
        assertThat(baseSecurityConfig.authenticatedUserProvider(baseSecurityConfig.jwtClaimsExtractor())).isNotNull();
    }

}
