package de.muenchen.oss.praktikumsplaner;

import de.muenchen.oss.praktikumsplaner.security.Authorities;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.yaml.snakeyaml.Yaml;

public class TestUtils {

    public static JwtAuthenticationToken getJwtAuthenticationToken(Authorities.AuthoritiesEnum role) {
        var jwt = new Jwt(
                "token",
                Instant.now(),
                Instant.now().plusSeconds(1000),
                Collections.singletonMap("typ", "JWT"),
                Map.of("email", "test@test.de", "department", "ITM-SLP3"));
        return new JwtAuthenticationToken(jwt, List.of(new SimpleGrantedAuthority("ROLE_" + role.name())));
    }

    public static String getImageFromDockerCompose(final String serviceName) {
        final Yaml yaml = new Yaml();

        try (InputStream input = Files.newInputStream(Path.of("../stack/docker-compose.yml"))) {
            final Map<String, Object> compose = yaml.load(input);
            final Object image = ((Map<?, ?>) ((Map<?, ?>) compose.get("services")).get(serviceName))
                    .get("image");

            if (!(image instanceof String)) {
                throw new IllegalStateException(String.format(
                        "Could not find services.%s.image in docker-compose.yml", serviceName));
            }

            return removeImageTag((String) image);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read docker-compose.yml", e);
        }
    }

    private static String removeImageTag(final String imageName) {
        final int digestSeparator = imageName.indexOf("@");

        if (digestSeparator >= 0) {
            final String repository = imageName.substring(0, digestSeparator);
            final String digest = imageName.substring(digestSeparator);
            final int tagSeparator = repository.lastIndexOf(":");
            final int pathSeparator = repository.lastIndexOf("/");
            final String imageWithoutTag = tagSeparator > pathSeparator
                    ? repository.substring(0, tagSeparator)
                    : repository;

            return imageWithoutTag + digest;
        }

        return imageName;
    }
}
