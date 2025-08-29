package dev.bruenker.assignservice.adapters.driving.autoassigner;

import dev.bruenker.assignservice.domain.fahrt.service.FahrerDomainService;
import dev.bruenker.assignservice.domain.fahrt.service.FahrtDomainService;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrer;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrt;
import jakarta.annotation.Nonnull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import static java.util.Objects.requireNonNull;

@Component
public class AutoZuweiser {

    @Nonnull
    private static final Logger LOGGER = LoggerFactory.getLogger(AutoZuweiser.class);

    @Nonnull
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @Nonnull
    private static final ZonedDateTime ABGLEICH_START = ZonedDateTime.now().minus(Duration.ofDays(90));

    @Nonnull
    private static final ZonedDateTime ABGLEICH_ENDE = ZonedDateTime.now();

    @Nonnull
    private final FahrtDomainService fahrtDomainService;

    @Nonnull
    private final FahrerDomainService fahrerDomainService;

    @Nonnull
    private final ReservierungsProvider reservierungsProvider;

    public AutoZuweiser(
            @Nonnull final FahrtDomainService fahrtDomainService,
            @Nonnull final FahrerDomainService fahrerDomainService,
            @Nonnull final ReservierungsProvider reservierungsProvider
    ) {
        this.fahrtDomainService = requireNonNull(fahrtDomainService, "fahrtService");
        this.fahrerDomainService = requireNonNull(fahrerDomainService, "fahrerService");
        this.reservierungsProvider = requireNonNull(reservierungsProvider, "reservierungsProvider");
    }

    @Scheduled(initialDelay = 1000, fixedDelay = 10000000)
    public void weiseFahrtenZu() {
        try {
            LOGGER.info("Starte mit Zuweisung der Fahrten");
            final List<Reservierung> reservierungen = reservierungsProvider.getReservierungenForInterval(
                    ABGLEICH_START,
                    ABGLEICH_ENDE
            );

            if (reservierungen.isEmpty()) {
                LOGGER.warn("Keine Reservierungen im angegebenen Zeitraum gefunden. Verarbeitung beendet.");
                return;
            }

            reservierungen.forEach(this::weiseFahrtenZu);
        } catch (final Exception e) {
            LOGGER.error("Kritischer Fehler beim Zuweisen der Fahrten", e);
        }
        LOGGER.info("Zuweisung abgeschlossen.");
    }

    private void weiseFahrtenZu(@Nonnull final Reservierung reservierung) {
        final List<Fahrt> fahrten = fahrtDomainService.holeUeberlappendeFahrten(
                reservierung.start(),
                reservierung.end()
        );

        if (fahrten.isEmpty()) {
            LOGGER.debug("Keine überlappenden Fahrten gefunden für Reservierung: {}", formatReservierung(reservierung));
            return;
        }

        final List<Fahrer> verfuegbareFahrer = reservierung.firstName().stream()
                .map(fahrerDomainService::fahrerZurueckgeben)
                .filter(fahrerOpt -> {
                    if (fahrerOpt.isEmpty()) {
                        LOGGER.warn("Fahrer nicht gefunden für Name(n) '{}' aus Reservierung: {}", reservierung.firstName(), formatReservierung(reservierung));
                    }
                    return fahrerOpt.isPresent();
                })
                .map(Optional::get)
                .toList();

        if (verfuegbareFahrer.isEmpty()) {
            LOGGER.warn("Keine gültigen Fahrer gefunden für Reservierung: {}. Überspringe Zuweisung.",
                    formatReservierung(reservierung));
            return;
        }

        fahrten.forEach(fahrt -> {
            try {
                verfuegbareFahrer.forEach(fahrt::fuegeFahrerHinzu);
            } catch (final Exception _) {
            }
        });

        fahrtDomainService.speicherAlle(fahrten);
    }

    @Nonnull
    private String formatReservierung(@Nonnull final Reservierung reservierung) {
        return String.format("[%s - %s, %d Fahrer]",
                reservierung.start().format(DATE_FORMATTER),
                reservierung.end().format(DATE_FORMATTER),
                reservierung.firstName().size());
    }
}