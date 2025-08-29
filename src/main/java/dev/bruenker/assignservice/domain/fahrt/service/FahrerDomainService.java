package dev.bruenker.assignservice.domain.fahrt.service;

import dev.bruenker.assignservice.application.driven.fahrt.port.FahrerRepositoryPort;
import dev.bruenker.assignservice.application.driving.commands.FahrerRegistrierCommand;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrer;
import jakarta.annotation.Nonnull;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

import static java.util.Objects.requireNonNull;

@Service
public class FahrerDomainService {

    @Nonnull
    private final FahrerRepositoryPort fahrerRepositoryPort;

    public FahrerDomainService(@Nonnull final FahrerRepositoryPort fahrerRepositoryPort) {
        this.fahrerRepositoryPort = requireNonNull(fahrerRepositoryPort);
    }

    @Nonnull
    public Fahrer registrieren(@Nonnull final FahrerRegistrierCommand fahrerRegistrierCommand) {
        requireNonNull(fahrerRegistrierCommand, "fahrerRegistrierCommand");

        final Fahrer fahrerToSave = new Fahrer(
                UUID.randomUUID(),
                fahrerRegistrierCommand.vorname(),
                fahrerRegistrierCommand.nachanme()
        );

        return fahrerRepositoryPort.save(fahrerToSave);
    }

    @Nonnull
    public Optional<Fahrer> fahrerZurueckgeben(@Nonnull final String vorname) {
        requireNonNull(vorname, "vorname");

        return fahrerRepositoryPort.findByVorname(vorname);
    }
}
