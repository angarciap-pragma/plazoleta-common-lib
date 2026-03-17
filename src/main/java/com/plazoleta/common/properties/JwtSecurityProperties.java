package com.plazoleta.common.properties;

import com.plazoleta.common.constants.SecurityConstants;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Representa las propiedades compartidas para validación de JWT.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "security.jwt")
public class JwtSecurityProperties {

    private String secret;
    private String issuer;
    private String header = SecurityConstants.AUTHORIZATION_HEADER;
    private String tokenPrefix = SecurityConstants.TOKEN_PREFIX;
}
