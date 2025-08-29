package dev.bruenker.assignservice.adapters.driving.rest;

import jakarta.annotation.Nonnull;

import java.time.ZonedDateTime;
import java.util.List;

public record FahrtDto(
        @Nonnull String id,
        @Nonnull ZonedDateTime startZeit,
        @Nonnull ZonedDateTime endZeit,
        @Nonnull Double distanzInKm
) {
}
