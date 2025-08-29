package dev.bruenker.assignservice.application.driven.fahrt.port;

import dev.bruenker.assignservice.domain.fahrt.model.Fahrt;
import jakarta.annotation.Nonnull;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FahrtRepositoryPort {
    @Nonnull
    Fahrt save(@Nonnull Fahrt fahrt);

    @Nonnull
    List<Fahrt> holeUeberlappendeFahrten(@Nonnull ZonedDateTime start, @Nonnull ZonedDateTime end);

    @Nonnull
    List<Fahrt> saveAll(@Nonnull List<Fahrt> fahrten);

    void removeById(@Nonnull UUID id);

    @Nonnull
    Optional<Fahrt> findById(@Nonnull UUID id);

    @Nonnull
    List<Fahrt> findAllById(@Nonnull List<UUID> ids);

    Optional<Fahrt> findLetzteFahrt();
}
