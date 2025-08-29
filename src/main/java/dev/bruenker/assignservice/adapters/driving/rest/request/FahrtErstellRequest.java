package dev.bruenker.assignservice.adapters.driving.rest.request;

import jakarta.annotation.Nonnull;

import java.time.ZonedDateTime;

public record FahrtErstellRequest(
        @Nonnull ZonedDateTime startDatum,
        @Nonnull ZonedDateTime endDatum,
        @Nonnull Double distanz
) {

}
