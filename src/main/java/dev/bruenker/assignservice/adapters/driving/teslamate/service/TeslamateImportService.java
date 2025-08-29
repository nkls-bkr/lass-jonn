package dev.bruenker.assignservice.adapters.driving.teslamate.service;

import dev.bruenker.assignservice.adapters.driving.teslamate.entities.DriveEntity;
import dev.bruenker.assignservice.adapters.driving.teslamate.repository.TeslamateDriveJpaRepository;
import dev.bruenker.assignservice.application.driving.FahrtAnlegenUseCase;
import dev.bruenker.assignservice.application.driving.commands.FahrtAnlegenCommand;
import dev.bruenker.assignservice.domain.fahrt.service.FahrtDomainService;
import jakarta.annotation.Nonnull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static java.util.Objects.requireNonNull;

@Service
public class TeslamateImportService {

    private static final Logger LOGGER = LoggerFactory.getLogger(TeslamateImportService.class);

    @Nonnull
    private final FahrtAnlegenUseCase fahrtAnlegenUseCase;

    @Nonnull
    private final TeslamateDriveJpaRepository teslamateDriveJpaRepository;

    @Nonnull
    private final FahrtDomainService fahrtDomainService;

    public TeslamateImportService(
            @Nonnull final FahrtAnlegenUseCase fahrtAnlegenUseCase,
            @Nonnull final TeslamateDriveJpaRepository teslamateDriveJpaRepository,
            @Nonnull final FahrtDomainService fahrtDomainService
    ) {
        this.fahrtAnlegenUseCase = requireNonNull(fahrtAnlegenUseCase, "fahrtAnlegenUseCase");
        this.teslamateDriveJpaRepository = requireNonNull(teslamateDriveJpaRepository, "teslamateDriveJpaRepository");
        this.fahrtDomainService = requireNonNull(fahrtDomainService, "fahrtDomainService");
    }

    @Scheduled(initialDelay = 1000, fixedDelay = 10000000)
    public void importDrives() {
        LOGGER.info("Starte mit dem Import der Fahrten aus Teslamate.");
        final ZonedDateTime endOfLastDrive = fahrtDomainService.holeLetzteFahrt().getEndZeit();

        final List<DriveEntity> drives = teslamateDriveJpaRepository.findByStartDateAfter(endOfLastDrive.toLocalDateTime());

        drives.forEach(driveEntity -> fahrtAnlegenUseCase.fahrtAnlegen(new FahrtAnlegenCommand(
                ZonedDateTime.of(driveEntity.getStartDate(), ZoneId.of("UTC")),
                ZonedDateTime.of(driveEntity.getEndDate(), ZoneId.of("UTC")),
                driveEntity.getDistance()
        )));

        LOGGER.info("Import abgeschlossen.");
    }
}
