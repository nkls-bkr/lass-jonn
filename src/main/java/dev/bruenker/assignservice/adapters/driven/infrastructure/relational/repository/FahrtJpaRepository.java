package dev.bruenker.assignservice.adapters.driven.infrastructure.relational.repository;

import dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity.FahrtJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

public interface FahrtJpaRepository extends JpaRepository<FahrtJpaEntity, String> {

    @Query("""
        SELECT f FROM FahrtJpaEntity f
        WHERE f.startZeit < :ende
          AND f.endZeit > :start
    """)
    List<FahrtJpaEntity> findeUeberlappendeFahrten(@Param("start") ZonedDateTime start,
                                                   @Param("ende") ZonedDateTime ende);

    @Query("""
    SELECT f FROM FahrtJpaEntity f ORDER BY f.endZeit DESC LIMIT 1
    """
    )
    Optional<FahrtJpaEntity> findFirstByEnd();
}