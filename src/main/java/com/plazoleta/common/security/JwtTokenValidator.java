package com.plazoleta.common.security;

import com.plazoleta.common.error.ErrorCode;
import com.plazoleta.common.exception.InvalidTokenException;
import com.plazoleta.common.exception.TokenExpiredException;
import com.plazoleta.common.properties.JwtSecurityProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;

/**
 * Valida y parsea tokens JWT usando la configuración compartida.
 */
public class JwtTokenValidator {

    private static final ErrorCode INVALID_TOKEN_ERROR = new SecurityErrorCode(
            "SECURITY_401_INVALID_TOKEN",
            "Invalid JWT token",
            401
    );
    private static final ErrorCode EXPIRED_TOKEN_ERROR = new SecurityErrorCode(
            "SECURITY_401_TOKEN_EXPIRED",
            "JWT token expired",
            401
    );

    private final JwtSecurityProperties properties;

    public JwtTokenValidator(final JwtSecurityProperties properties) {
        this.properties = properties;
    }

    public Claims validateAndGetClaims(final String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .requireIssuer(properties.getIssuer())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (ExpiredJwtException exception) {
            throw new TokenExpiredException(EXPIRED_TOKEN_ERROR);
        } catch (JwtException | IllegalArgumentException exception) {
            throw new InvalidTokenException(INVALID_TOKEN_ERROR);
        }
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(properties.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    private record SecurityErrorCode(String code, String defaultMessage, int statusCode) implements ErrorCode {
        @Override
        public org.springframework.http.HttpStatus status() {
            return org.springframework.http.HttpStatus.valueOf(statusCode);
        }
    }
}
