package dev.bruenker.assignservice.application.driven.fahrt.port;

import dev.bruenker.assignservice.domain.fahrt.model.Fahrer;
import jakarta.annotation.Nonnull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FahrerRepositoryPort {
    @Nonnull
    Optional<Fahrer> findById(@Nonnull UUID id);

    @Nonnull
    Optional<Fahrer> findByVorname(@Nonnull String vorname);

    @Nonnull
    List<Fahrer> findAll();

    @Nonnull
    Fahrer save(@Nonnull Fahrer fahrer);
}
