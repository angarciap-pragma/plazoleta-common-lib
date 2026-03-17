package com.plazoleta.common.constants;

/**
 * Centraliza constantes reutilizables de seguridad JWT.
 */
public final class SecurityConstants {

    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String CLAIM_USER_ID = "userId";
    public static final String CLAIM_ROLE = "role";
    public static final String CLAIM_EMAIL = "email";
    public static final String ROLE_PREFIX = "ROLE_";

    private SecurityConstants() {
    }
}
