package dev.bruenker.assignservice.adapters.driving.rest;

import dev.bruenker.assignservice.adapters.driving.rest.request.FahrtErstellRequest;
import dev.bruenker.assignservice.domain.fahrt.service.FahrtDomainService;
import dev.bruenker.assignservice.application.driving.commands.FahrtAnlegenCommand;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrt;
import jakarta.annotation.Nonnull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static java.util.Objects.requireNonNull;

@RestController
@RequestMapping("/v1/fahrt")
public class FahrtController {

    @Nonnull
    private final FahrtDomainService fahrtDomainService;

    @Nonnull
    private final FahrtDtoMapper fahrtDtoMapper;

    public FahrtController(
            @Nonnull final FahrtDomainService fahrtDomainService,
            @Nonnull final FahrtDtoMapper fahrtDtoMapper
    ) {
        this.fahrtDomainService = requireNonNull(fahrtDomainService, "fahrtService");
        this.fahrtDtoMapper = fahrtDtoMapper;
    }

    @PostMapping
    public ResponseEntity<FahrtDto> postFahrt(
            @Nonnull @RequestBody final FahrtErstellRequest fahrtErstellRequest
    ) {
        final Fahrt fahrt = fahrtDomainService.fahrtAnlegen(new FahrtAnlegenCommand(
                fahrtErstellRequest.startDatum(),
                fahrtErstellRequest.endDatum(),
                fahrtErstellRequest.distanz()
        ));

        return ResponseEntity.status(HttpStatus.CREATED).body(fahrtDtoMapper.fromModel(fahrt));
    }
}
