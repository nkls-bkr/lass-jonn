package dev.bruenker.assignservice.domain.fahrt.service;

import dev.bruenker.assignservice.application.driven.fahrt.port.FahrtRepositoryPort;
import dev.bruenker.assignservice.application.driving.commands.FahrtAnlegenCommand;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrt;
import jakarta.annotation.Nonnull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.*;

import static java.util.Objects.requireNonNull;

@Service
public class FahrtDomainService {

    @Nonnull
    private final FahrtRepositoryPort fahrtRepositoryPort;

    public FahrtDomainService(
            @Nonnull final FahrtRepositoryPort fahrtRepositoryPort
    ) {
        this.fahrtRepositoryPort = requireNonNull(fahrtRepositoryPort, "fahrtRepositoryPort");
    }

    @Nonnull
    public Fahrt holeLetzteFahrt() {
        return fahrtRepositoryPort.findLetzteFahrt().orElseThrow();
    }

    @Nonnull
    public List<Fahrt> holeUeberlappendeFahrten(@Nonnull final ZonedDateTime startZeit, @Nonnull final ZonedDateTime endZeit) {
        requireNonNull(startZeit, "startZeit");
        requireNonNull(endZeit, "endZeit");

        return fahrtRepositoryPort.holeUeberlappendeFahrten(startZeit, endZeit);
    }

    @Nonnull
    @Transactional(transactionManager = "assignServiceTransactionManager")
    public Fahrt fahrtAnlegen(@Nonnull final FahrtAnlegenCommand fahrtAnlegenCommand) {
        requireNonNull(fahrtAnlegenCommand, "fahrtAnlegenCommand");

        final Fahrt newFahrt = new Fahrt(
                UUID.randomUUID(),
                fahrtAnlegenCommand.startZeit(),
                fahrtAnlegenCommand.endZeit(),
                fahrtAnlegenCommand.distanzInKm(),
                Set.of()
        );

        return fahrtRepositoryPort.save(newFahrt);
    }

    @Nonnull
    public List<Fahrt> speicherAlle(@Nonnull final List<Fahrt> fahrten) {
        return fahrtRepositoryPort.saveAll(fahrten);
    }
}
