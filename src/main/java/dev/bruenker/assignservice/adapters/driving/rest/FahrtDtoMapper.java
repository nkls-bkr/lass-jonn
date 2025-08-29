package dev.bruenker.assignservice.adapters.driving.rest;

import dev.bruenker.assignservice.domain.fahrt.model.Fahrt;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Component;

@Component
public class FahrtDtoMapper {

    @Nullable
    public FahrtDto fromModel(@Nullable final Fahrt fahrt) {
        if (fahrt == null) {
            return null;
        }

        return new FahrtDto(
                        fahrt.getId().toString(),
                        fahrt.getStartZeit(),
                        fahrt.getEndZeit(),
                        fahrt.getDistanzInKm()
                );
    }
}
