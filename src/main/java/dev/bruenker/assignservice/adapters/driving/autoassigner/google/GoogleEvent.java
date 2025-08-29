package dev.bruenker.assignservice.adapters.driving.autoassigner.google;

import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventDateTime;
import jakarta.annotation.Nonnull;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import static java.util.Objects.requireNonNull;

public class GoogleEvent {

    @Nonnull
    private final Event event;

    public GoogleEvent(@Nonnull final Event event) {
        this.event = requireNonNull(event);
    }

    @Nonnull
    public ZonedDateTime getEndDate() {
        if (isWholeDayEvent()) {
            return dateTimeToZonedDateTime(event.getEnd().getDate(), "UTC");
        }

        return dateTimeToZonedDateTime(event.getEnd().getDateTime(), event.getEnd().getTimeZone());
    }

    @Nonnull
    public ZonedDateTime getStartDate() {
        if (isWholeDayEvent()) {
            return dateTimeToZonedDateTime(event.getStart().getDate(), "UTC");
        }


        return dateTimeToZonedDateTime(event.getStart().getDateTime(), event.getStart().getTimeZone());
    }

    @Nonnull
    private ZonedDateTime dateTimeToZonedDateTime(@Nonnull final DateTime dateTime, @Nonnull final String timeZone) {
        return ZonedDateTime.ofInstant(Instant.ofEpochMilli(dateTime.getValue()), ZoneId.of(timeZone));
    }

    private boolean isWholeDayEvent() {
        final EventDateTime start = event.getStart();
        final EventDateTime end = event.getEnd();

        // An all-day event will have a 'date' property in both start and end,
        // and will not have a 'dateTime' property.
        return start != null && start.getDate() != null && start.getDateTime() == null &&
                end != null && end.getDate() != null && end.getDateTime() == null;
    }
}
