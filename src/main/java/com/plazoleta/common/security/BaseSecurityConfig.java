package com.plazoleta.common.security;

import com.plazoleta.common.properties.JwtSecurityProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * Define la configuración base reutilizable de seguridad para validación de JWT.
 */
@Configuration
@EnableConfigurationProperties(JwtSecurityProperties.class)
public class BaseSecurityConfig {

    @Bean
    public JwtClaimsExtractor jwtClaimsExtractor() {
        return new JwtClaimsExtractor();
    }

    @Bean
    public JwtTokenValidator jwtTokenValidator(final JwtSecurityProperties jwtSecurityProperties) {
        return new JwtTokenValidator(jwtSecurityProperties);
    }

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(
            final JwtTokenValidator jwtTokenValidator,
            final JwtClaimsExtractor jwtClaimsExtractor,
            final JwtSecurityProperties jwtSecurityProperties
    ) {
        return new JwtAuthenticationFilter(jwtTokenValidator, jwtClaimsExtractor, jwtSecurityProperties);
    }

    @Bean
    public AuthenticatedUserProvider authenticatedUserProvider(final JwtClaimsExtractor jwtClaimsExtractor) {
        return new AuthenticatedUserProvider(jwtClaimsExtractor);
    }
}
