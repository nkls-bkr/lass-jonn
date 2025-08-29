package dev.bruenker.assignservice.adapters.driving.autoassigner;

import jakarta.annotation.Nonnull;

import java.time.ZonedDateTime;
import java.util.List;

public interface ReservierungsProvider {
    List<Reservierung> getReservierungenForInterval(@Nonnull ZonedDateTime startTime, @Nonnull ZonedDateTime endTime);
}
