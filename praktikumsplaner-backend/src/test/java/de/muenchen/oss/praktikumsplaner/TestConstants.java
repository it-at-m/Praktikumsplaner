/*
 * Copyright (c): it@M - Dienstleister für Informations- und Telekommunikationstechnik
 * der Landeshauptstadt München, 2023
 */
package de.muenchen.oss.praktikumsplaner;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.hateoas.RepresentationModel;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class TestConstants {

    public static final String SPRING_TEST_PROFILE = "test";

    public static final String TEST_AUSBILDUNGSLEITUNG_TOKEN = "AUSBILDUNGSLEITUNG";

    public static final String TEST_AUSBILDUNGSLEITUNG_AUTHORIZATION = "Bearer AUSBILDUNGSLEITUNG";

    public static final String TESTCONTAINERS_POSTGRES_IMAGE = "postgres:17.4-alpine3.21";

    @NoArgsConstructor
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = true)
    @ToString(callSuper = true)
    public static class TheEntityDto extends RepresentationModel {

        private String textAttribute;

    }

}
