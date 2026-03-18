package com.plazoleta.common.security;

/**
 * Representa el usuario autenticado disponible en el contexto de seguridad.
 */
public record AuthenticatedUser(
        Long userId,
        String email,
        String role
) {
}
