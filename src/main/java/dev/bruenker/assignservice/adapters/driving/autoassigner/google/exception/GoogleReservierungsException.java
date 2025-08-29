package dev.bruenker.assignservice.adapters.driving.autoassigner.google.exception;

import jakarta.annotation.Nonnull;

public class GoogleReservierungsException extends RuntimeException {
    public GoogleReservierungsException(@Nonnull final Throwable cause) {
        super(cause);
    }
}
