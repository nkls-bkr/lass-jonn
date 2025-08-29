package dev.bruenker.assignservice.adapters.driving.autoassigner.google;

import dev.bruenker.assignservice.adapters.driving.autoassigner.Reservierung;
import dev.bruenker.assignservice.adapters.driving.autoassigner.ReservierungsProvider;
import dev.bruenker.assignservice.adapters.driving.autoassigner.google.config.GoogleProperties;
import dev.bruenker.assignservice.adapters.driving.autoassigner.google.exception.GoogleReservierungsException;
import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.Events;
import jakarta.annotation.Nonnull;

import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import static java.util.Objects.requireNonNull;

@Component
public class GoogleReservierungsProvider implements ReservierungsProvider {

    @Nonnull
    private final Calendar calendar;

    @Nonnull
    private final GoogleProperties googleProperties;

    public GoogleReservierungsProvider(@Nonnull final Calendar calendar, @Nonnull final GoogleProperties googleProperties) {
        this.calendar = requireNonNull(calendar, "calendar");
        this.googleProperties = requireNonNull(googleProperties, "googleProperties");
    }

    @Nonnull
    public List<Reservierung> getReservierungenForInterval(
            @Nonnull final ZonedDateTime startTime,
            @Nonnull final ZonedDateTime endTime
    ) {
        try {
            final Events events = calendar.events().list(googleProperties.getCalendarId())
                    .setTimeMin(DateTime.parseRfc3339(startTime.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)))
                    .setTimeMax(DateTime.parseRfc3339(endTime.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)))
                    .setOrderBy("startTime")
                    .setSingleEvents(true)
                    .execute();

            return events.getItems().stream()
                    .map(this::createReservierung)
                    .toList();

        } catch (final Exception exception) {
            throw new GoogleReservierungsException(exception);
        }
    }

    @Nonnull
    private Reservierung createReservierung(@Nonnull final Event event) {
        return new Reservierung(
                parseDrivers(event.getSummary()),
                new GoogleEvent(event).getStartDate(),
                new GoogleEvent(event).getEndDate()
        );
    }

    @Nonnull
    private List<String> parseDrivers(@Nonnull final String commaSeparatedFahrer) {
        final String string = commaSeparatedFahrer != null ? commaSeparatedFahrer : "";

        return Arrays.stream(string.replace(" ", "").split(",")).toList();
    }
}