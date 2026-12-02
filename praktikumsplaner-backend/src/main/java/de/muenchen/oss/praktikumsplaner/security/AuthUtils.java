package de.muenchen.oss.praktikumsplaner.security;

import de.muenchen.oss.praktikumsplaner.configuration.security.SecurityProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

/**
 * Utilities for authentication data.
 */
@Component
@Profile("!no-security")
@RequiredArgsConstructor
public class AuthUtils {

    public static final String NAME_UNAUTHENTICATED_USER = "unauthenticated";

    private final SecurityProperties securityProperties;

    /**
     * Extracts the username from the existing Spring Security Context via
     * {@link SecurityContextHolder}.
     *
     * @return the username or an "unauthenticated" if no {@link Authentication} exists
     */
    public String getUsername() {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            return (String) jwtAuth.getTokenAttributes().get(securityProperties.getUsernameClaim());
        } else if (authentication instanceof UsernamePasswordAuthenticationToken usernameAuth) {
            return usernameAuth.getName();
        } else {
            return NAME_UNAUTHENTICATED_USER;
        }
    }

    /**
     * Extrahiert die Mail Adresse aus dem vorliegenden Spring Security Context via
     * {@link SecurityContextHolder}.
     *
     * @return Mail-Adresse
     */
    public static String getMailFromUser() {

        if (getAuthentication() instanceof JwtAuthenticationToken jwtAuth) {
            final String email = jwtAuth.getToken().getClaimAsString("email");
            if (email == null || email.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing email claim in JWT token");
            }
            return email;
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expected JWT authentication");
        }
    }

    /**
     * Extracts the users department from the Spring Security Context.
     *
     * @return the department of the user.
     */
    public static String getDepartmentFromUser() {
        if (getAuthentication() instanceof JwtAuthenticationToken jwtAuth) {
            final String department = jwtAuth.getToken().getClaimAsString("department");
            if (department == null || department.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing department claim in JWT token");
            }
            return department;
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expected JWT authentication");
        }
    }

    /**
     * Prüft ob der User aus dem vorliegenden Spring Security Context via
     * {@link SecurityContextHolder} ein AUSBILDER ist.
     *
     * @return true, wenn User die Rolle AUSBILDER hat, sonst false
     */
    public static boolean isAusbilder() {
        return getAuthentication().getAuthorities()
                .stream()
                .anyMatch(authority -> ("ROLE_" + Authorities.AuthoritiesEnum.AUSBILDER.name()).equals(authority.getAuthority()));
    }

    /**
     * Prüft ob der User aus dem vorliegenden Spring Security Context via
     * {@link SecurityContextHolder} ein AUSBILDUNGSLEITUNG ist.
     *
     * @return true, wenn User die Rolle AUSBILDUNGSLEITUNG hat, sonst false
     */
    public static boolean isAusbildungsleitung() {
        return getAuthentication().getAuthorities()
                .stream()
                .anyMatch(authority -> ("ROLE_" + Authorities.AuthoritiesEnum.AUSBILDUNGSLEITUNG.name()).equals(authority.getAuthority()));
    }

    private static Authentication getAuthentication() {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No authentication found");
        }
        return authentication;
    }
}
