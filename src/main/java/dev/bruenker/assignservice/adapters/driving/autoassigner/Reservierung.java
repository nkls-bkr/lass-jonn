package dev.bruenker.assignservice.adapters.driving.autoassigner;

import jakarta.annotation.Nonnull;

import java.time.ZonedDateTime;
import java.util.List;

public record Reservierung(
        @Nonnull List<String> firstName,
        @Nonnull ZonedDateTime start,
        @Nonnull ZonedDateTime end
) {}
