package com.plazoleta.common.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.plazoleta.common.exception.InvalidTokenException;
import com.plazoleta.common.exception.TokenExpiredException;
import com.plazoleta.common.properties.JwtSecurityProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import javax.crypto.SecretKey;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JwtTokenValidatorTest {

    private static final String SECRET = "this-is-a-shared-secret-key-with-safe-length-123456";
    private static final String ISSUER = "plazoleta-auth";

    @Test
    @DisplayName("should validate token and return claims")
    void shouldValidateTokenAndReturnClaims() {
        JwtTokenValidator validator = new JwtTokenValidator(buildProperties());
        String token = buildToken(
                Date.from(Instant.now().plusSeconds(300)),
                ISSUER,
                SECRET
        );

        Claims claims = validator.validateAndGetClaims(token);

        assertThat(claims.getSubject()).isEqualTo("user@mail.com");
        assertThat(claims.get("role", String.class)).isEqualTo("ADMIN");
    }

    @Test
    @DisplayName("should throw invalid token exception when issuer does not match")
    void shouldThrowInvalidTokenExceptionWhenIssuerDoesNotMatch() {
        JwtTokenValidator validator = new JwtTokenValidator(buildProperties());
        String token = buildToken(
                Date.from(Instant.now().plusSeconds(300)),
                "another-issuer",
                SECRET
        );

        assertThatThrownBy(() -> validator.validateAndGetClaims(token))
                .isInstanceOf(InvalidTokenException.class)
                .hasMessage("Invalid JWT token");
    }

    @Test
    @DisplayName("should throw token expired exception when token is expired")
    void shouldThrowTokenExpiredExceptionWhenTokenIsExpired() {
        JwtTokenValidator validator = new JwtTokenValidator(buildProperties());
        String token = buildToken(
                Date.from(Instant.now().minusSeconds(60)),
                ISSUER,
                SECRET
        );

        assertThatThrownBy(() -> validator.validateAndGetClaims(token))
                .isInstanceOf(TokenExpiredException.class)
                .hasMessage("JWT token expired");
    }

    private JwtSecurityProperties buildProperties() {
        JwtSecurityProperties properties = new JwtSecurityProperties();
        properties.setSecret(SECRET);
        properties.setIssuer(ISSUER);
        return properties;
    }

    private String buildToken(final Date expiration, final String issuer, final String secret) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .subject("user@mail.com")
                .issuer(issuer)
                .claim("role", "ADMIN")
                .claim("userId", 1L)
                .expiration(expiration)
                .signWith(key)
                .compact();
    }
}
