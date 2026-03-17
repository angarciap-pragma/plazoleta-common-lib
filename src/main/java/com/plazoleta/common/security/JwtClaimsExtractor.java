package com.plazoleta.common.security;

import io.jsonwebtoken.Claims;

/**
 * Centraliza la lectura segura de claims comunes desde un JWT.
 */
public class JwtClaimsExtractor {

    public String extractSubject(final Claims claims) {
        return claims.getSubject();
    }

    public String extractStringClaim(final Claims claims, final String claimName) {
        Object claimValue = claims.get(claimName);
        return claimValue != null ? String.valueOf(claimValue) : null;
    }

    public Long extractLongClaim(final Claims claims, final String claimName) {
        Object claimValue = claims.get(claimName);
        if (claimValue == null) {
            return null;
        }
        if (claimValue instanceof Number number) {
            return number.longValue();
        }
        return Long.parseLong(String.valueOf(claimValue));
    }
}
