package com.plazoleta.common.security;

import com.plazoleta.common.properties.JwtSecurityProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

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
    public SecurityFilterChain securityFilterChain(
            final HttpSecurity httpSecurity,
            final JwtAuthenticationFilter jwtAuthenticationFilter
    ) {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .cors(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return httpSecurity.build();
    }
}
