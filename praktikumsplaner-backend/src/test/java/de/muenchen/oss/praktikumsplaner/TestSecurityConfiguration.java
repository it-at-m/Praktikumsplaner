package de.muenchen.oss.praktikumsplaner;

import de.muenchen.oss.praktikumsplaner.configuration.security.SecurityProperties;
import de.muenchen.oss.praktikumsplaner.security.Authorities;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;

/// Supplies role-bearing JWTs for backend integration tests.
///
/// A bearer token containing an authority enum name is mapped to that role.
@TestConfiguration
@RequiredArgsConstructor
public class TestSecurityConfiguration {

    private static final List<String> MOCKED_ROLES = Arrays.stream(Authorities.AuthoritiesEnum.values())
            .map(Enum::name)
            .toList();

    private final SecurityProperties securityProperties;

    @Bean
    public JwtDecoder mockedJwtDecoder() {
        final JwtDecoder mockedJwtDecoder = Mockito.mock(JwtDecoder.class);
        MOCKED_ROLES.forEach(role -> Mockito.when(mockedJwtDecoder.decode(role)).thenReturn(jwtWithRole(role)));
        return mockedJwtDecoder;
    }

    private Jwt jwtWithRole(final String role) {
        return Jwt.withTokenValue(role)
                .header("alg", "none")
                .subject(role)
                .claim("email", "test@test.de")
                .claim("department", "ITM-SLP3")
                .claim("resource_access", Map.of(securityProperties.getClientId(), Map.of("roles", List.of(role))))
                .build();
    }

}
