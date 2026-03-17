package com.plazoleta.common.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.plazoleta.common.constants.SecurityConstants;
import com.plazoleta.common.properties.JwtSecurityProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

class JwtAuthenticationFilterTest {

    private final JwtTokenValidator jwtTokenValidator = Mockito.mock(JwtTokenValidator.class);
    private final JwtClaimsExtractor jwtClaimsExtractor = Mockito.mock(JwtClaimsExtractor.class);
    private final JwtSecurityProperties jwtSecurityProperties = buildProperties();
    private final JwtAuthenticationFilter filter =
            new JwtAuthenticationFilter(jwtTokenValidator, jwtClaimsExtractor, jwtSecurityProperties);

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    @DisplayName("should authenticate request when bearer token is valid")
    void shouldAuthenticateRequestWhenBearerTokenIsValid() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid-token");
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        FilterChain filterChain = Mockito.mock(FilterChain.class);
        Claims claims = Jwts.claims().build();

        when(jwtTokenValidator.validateAndGetClaims("valid-token")).thenReturn(claims);
        when(jwtClaimsExtractor.extractSubject(claims)).thenReturn("user@mail.com");
        when(jwtClaimsExtractor.extractStringClaim(claims, SecurityConstants.CLAIM_ROLE)).thenReturn("ADMIN");
        doNothing().when(filterChain).doFilter(request, response);

        filter.doFilter(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertThat(authentication).isNotNull();
        assertThat(authentication.getName()).isEqualTo("user@mail.com");
        assertThat(authentication.getAuthorities())
                .extracting("authority")
                .containsExactly("ROLE_ADMIN");
        verify(filterChain).doFilter(request, response);
    }

    @Test
    @DisplayName("should continue chain without authentication when header is missing")
    void shouldContinueChainWithoutAuthenticationWhenHeaderIsMissing() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        FilterChain filterChain = Mockito.mock(FilterChain.class);
        doNothing().when(filterChain).doFilter(request, response);

        filter.doFilter(request, response, filterChain);

        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
        verify(filterChain).doFilter(request, response);
    }

    @Test
    @DisplayName("should continue chain without authentication when header prefix is invalid")
    void shouldContinueChainWithoutAuthenticationWhenHeaderPrefixIsInvalid() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Token invalid-token");
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        FilterChain filterChain = Mockito.mock(FilterChain.class);
        doNothing().when(filterChain).doFilter(request, response);

        filter.doFilter(request, response, filterChain);

        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
        verify(filterChain).doFilter(request, response);
    }

    @Test
    @DisplayName("should authenticate without authorities when role claim is missing")
    void shouldAuthenticateWithoutAuthoritiesWhenRoleClaimIsMissing() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid-token");
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        FilterChain filterChain = Mockito.mock(FilterChain.class);
        Claims claims = Jwts.claims().build();

        when(jwtTokenValidator.validateAndGetClaims("valid-token")).thenReturn(claims);
        when(jwtClaimsExtractor.extractSubject(claims)).thenReturn("user@mail.com");
        when(jwtClaimsExtractor.extractStringClaim(claims, SecurityConstants.CLAIM_ROLE)).thenReturn(null);
        doNothing().when(filterChain).doFilter(request, response);

        filter.doFilter(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertThat(authentication).isNotNull();
        assertThat(authentication.getAuthorities()).isEmpty();
        verify(filterChain).doFilter(request, response);
    }

    @Test
    @DisplayName("should keep role prefix when role already contains it")
    void shouldKeepRolePrefixWhenRoleAlreadyContainsIt() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid-token");
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        FilterChain filterChain = Mockito.mock(FilterChain.class);
        Claims claims = Jwts.claims().build();

        when(jwtTokenValidator.validateAndGetClaims("valid-token")).thenReturn(claims);
        when(jwtClaimsExtractor.extractSubject(claims)).thenReturn("user@mail.com");
        when(jwtClaimsExtractor.extractStringClaim(claims, SecurityConstants.CLAIM_ROLE)).thenReturn("ROLE_ADMIN");
        doNothing().when(filterChain).doFilter(request, response);

        filter.doFilter(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertThat(authentication.getAuthorities())
                .extracting("authority")
                .containsExactly("ROLE_ADMIN");
        verify(filterChain).doFilter(request, response);
    }

    private JwtSecurityProperties buildProperties() {
        JwtSecurityProperties properties = new JwtSecurityProperties();
        properties.setHeader("Authorization");
        properties.setTokenPrefix("Bearer ");
        return properties;
    }
}
