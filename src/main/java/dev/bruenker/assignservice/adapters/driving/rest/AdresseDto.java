package dev.bruenker.assignservice.adapters.driving.rest;

import jakarta.annotation.Nullable;

public record AdresseDto(
        @Nullable String name,
        @Nullable String hausnummer,
        @Nullable String strasse,
        @Nullable String stadt
) {
}
