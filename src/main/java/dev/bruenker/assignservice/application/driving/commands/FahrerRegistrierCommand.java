package dev.bruenker.assignservice.application.driving.commands;

import jakarta.annotation.Nonnull;

import static java.util.Objects.requireNonNull;

public record FahrerRegistrierCommand(
        @Nonnull
        String nutzername,

        @Nonnull
        String vorname,

        @Nonnull
        String nachanme
) {
    public FahrerRegistrierCommand {
        requireNonNull(nutzername, "nutzername");
        requireNonNull(vorname, "vorname");
        requireNonNull(nachanme, "nachname");
    }
}
