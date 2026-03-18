package com.plazoleta.common.security;

import com.plazoleta.common.constants.SecurityConstants;
import com.plazoleta.common.properties.JwtSecurityProperties;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Filtra las peticiones HTTP y registra la autenticación cuando el JWT es válido.
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenValidator jwtTokenValidator;
    private final JwtClaimsExtractor jwtClaimsExtractor;
    private final JwtSecurityProperties jwtSecurityProperties;

    public JwtAuthenticationFilter(
            final JwtTokenValidator jwtTokenValidator,
            final JwtClaimsExtractor jwtClaimsExtractor,
            final JwtSecurityProperties jwtSecurityProperties
    ) {
        this.jwtTokenValidator = jwtTokenValidator;
        this.jwtClaimsExtractor = jwtClaimsExtractor;
        this.jwtSecurityProperties = jwtSecurityProperties;
    }

    @Override
    protected void doFilterInternal(
            final HttpServletRequest request,
            final HttpServletResponse response,
            final FilterChain filterChain
    ) throws ServletException, IOException {
        String authorizationHeader = request.getHeader(jwtSecurityProperties.getHeader());

        if (!StringUtils.hasText(authorizationHeader)
                || !authorizationHeader.startsWith(jwtSecurityProperties.getTokenPrefix())) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authorizationHeader.substring(jwtSecurityProperties.getTokenPrefix().length());
        Claims claims = jwtTokenValidator.validateAndGetClaims(token);

        String subject = jwtClaimsExtractor.extractSubject(claims);
        String role = jwtClaimsExtractor.extractStringClaim(claims, "role");

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        subject,
                        null,
                        buildAuthorities(role)
                );

        authentication.setDetails(claims);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);
    }

    private List<SimpleGrantedAuthority> buildAuthorities(final String role) {
        if (!StringUtils.hasText(role)) {
            return List.of();
        }
        return List.of(new SimpleGrantedAuthority(buildRoleAuthority(role)));
    }

    private String buildRoleAuthority(final String role) {
        return role.startsWith(SecurityConstants.ROLE_PREFIX) ? role : SecurityConstants.ROLE_PREFIX + role;
    }
}
