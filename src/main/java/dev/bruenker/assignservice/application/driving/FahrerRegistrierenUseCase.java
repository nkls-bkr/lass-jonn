package dev.bruenker.assignservice.application.driving;

import dev.bruenker.assignservice.common.UseCase;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrer;
import dev.bruenker.assignservice.domain.fahrt.service.FahrerDomainService;
import dev.bruenker.assignservice.application.driving.commands.FahrerRegistrierCommand;
import jakarta.annotation.Nonnull;

import static java.util.Objects.requireNonNull;

@UseCase
public class FahrerRegistrierenUseCase {

    @Nonnull
    private final FahrerDomainService fahrerDomainService;

    public FahrerRegistrierenUseCase(@Nonnull final FahrerDomainService fahrerDomainService) {
        this.fahrerDomainService = requireNonNull(fahrerDomainService, "fahrerDomainService");
    }

    public Fahrer registrieren(@Nonnull final FahrerRegistrierCommand fahrerRegistrierCommand) {
        return fahrerDomainService.registrieren(fahrerRegistrierCommand);
    }
}
