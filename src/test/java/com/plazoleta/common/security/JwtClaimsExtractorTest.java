package com.plazoleta.common.security;

import static org.assertj.core.api.Assertions.assertThat;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import java.util.HashMap;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JwtClaimsExtractorTest {

    private final JwtClaimsExtractor extractor = new JwtClaimsExtractor();

    @Test
    @DisplayName("should extract common claim values")
    void shouldExtractCommonClaimValues() {
        Claims claims = Jwts.claims()
                .subject("user@mail.com")
                .add(new HashMap<>() {{
                    put("userId", 15L);
                    put("role", "OWNER");
                }})
                .build();

        assertThat(extractor.extractSubject(claims)).isEqualTo("user@mail.com");
        assertThat(extractor.extractLongClaim(claims, "userId")).isEqualTo(15L);
        assertThat(extractor.extractStringClaim(claims, "role")).isEqualTo("OWNER");
        assertThat(extractor.extractStringClaim(claims, "missing")).isNull();
    }

    @Test
    @DisplayName("should extract long claim from string value")
    void shouldExtractLongClaimFromStringValue() {
        Claims claims = Jwts.claims()
                .add(new HashMap<>() {{
                    put("userId", "22");
                }})
                .build();

        assertThat(extractor.extractLongClaim(claims, "userId")).isEqualTo(22L);
        assertThat(extractor.extractLongClaim(claims, "missing")).isNull();
    }
}
