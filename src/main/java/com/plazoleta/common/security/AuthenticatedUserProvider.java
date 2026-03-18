package com.plazoleta.common.security;

import com.plazoleta.common.constants.SecurityConstants;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Resuelve el usuario autenticado actual a partir del contexto de seguridad.
 */
public class AuthenticatedUserProvider {

    private final JwtClaimsExtractor jwtClaimsExtractor;

    public AuthenticatedUserProvider(final JwtClaimsExtractor jwtClaimsExtractor) {
        this.jwtClaimsExtractor = jwtClaimsExtractor;
    }

    public AuthenticatedUser getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Claims claims = (Claims) authentication.getDetails();

        return new AuthenticatedUser(
                jwtClaimsExtractor.extractLongClaim(claims, SecurityConstants.CLAIM_USER_ID),
                jwtClaimsExtractor.extractStringClaim(claims, SecurityConstants.CLAIM_EMAIL),
                jwtClaimsExtractor.extractStringClaim(claims, SecurityConstants.CLAIM_ROLE)
        );
    }
}
