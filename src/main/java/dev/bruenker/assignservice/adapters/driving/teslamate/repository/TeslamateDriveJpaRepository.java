package dev.bruenker.assignservice.adapters.driving.teslamate.repository;

import dev.bruenker.assignservice.adapters.driving.teslamate.entities.DriveEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.List;

public interface TeslamateDriveJpaRepository extends JpaRepository<DriveEntity, Long> {

    List<DriveEntity> findByStartDateAfter(LocalDateTime start);
}