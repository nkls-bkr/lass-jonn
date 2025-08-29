package dev.bruenker.assignservice.application.driving.commands;

import jakarta.annotation.Nonnull;

import java.time.ZonedDateTime;

import static java.util.Objects.requireNonNull;

public record FahrtAnlegenCommand(
        @Nonnull
        ZonedDateTime startZeit,

        @Nonnull
        ZonedDateTime endZeit,

        @Nonnull
        Double distanzInKm
) {
    public FahrtAnlegenCommand {
        requireNonNull(startZeit, "startZeit");
        requireNonNull(endZeit, "endZeit");
        requireNonNull(distanzInKm, "distanzInKm");
    }
}
