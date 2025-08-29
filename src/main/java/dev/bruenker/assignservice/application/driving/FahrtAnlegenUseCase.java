package dev.bruenker.assignservice.application.driving;

import dev.bruenker.assignservice.common.UseCase;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrt;
import dev.bruenker.assignservice.domain.fahrt.service.FahrtDomainService;
import dev.bruenker.assignservice.application.driving.commands.FahrtAnlegenCommand;
import jakarta.annotation.Nonnull;

import static java.util.Objects.requireNonNull;

@UseCase
public class FahrtAnlegenUseCase {

    @Nonnull
    private final FahrtDomainService fahrtDomainService;

    public FahrtAnlegenUseCase(@Nonnull final FahrtDomainService fahrtDomainService) {
        this.fahrtDomainService = requireNonNull(fahrtDomainService, "fahrtDomainService");
    }

    public Fahrt fahrtAnlegen(@Nonnull final FahrtAnlegenCommand fahrtAnlegenCommand) {
        return fahrtDomainService.fahrtAnlegen(fahrtAnlegenCommand);
    }
}
