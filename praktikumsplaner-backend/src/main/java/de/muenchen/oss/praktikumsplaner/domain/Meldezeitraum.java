package de.muenchen.oss.praktikumsplaner.domain;

import static java.sql.Types.TIMESTAMP;

import de.muenchen.oss.praktikumsplaner.annotations.StartDateBeforeEndDate;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.JdbcTypeCode;

@Entity
@Getter
@Setter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@StartDateBeforeEndDate(startDate = "getStartZeitpunkt", endDate = "getEndZeitpunkt", message = "Startdatum muss vor dem Enddatum liegen.")
@SuppressWarnings("PMD.MissingSerialVersionUID")
public class Meldezeitraum extends BaseEntity {

    @Size(max = 255, message = "Name für Zeitraum darf nicht länger als {max} Zeichen sein.") @NotBlank private String zeitraumName;

    @JdbcTypeCode(TIMESTAMP)
    @NotNull private LocalDate startZeitpunkt;

    @JdbcTypeCode(TIMESTAMP)
    @NotNull private LocalDate endZeitpunkt;
}
