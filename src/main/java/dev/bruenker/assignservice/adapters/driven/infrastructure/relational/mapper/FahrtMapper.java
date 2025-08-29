package dev.bruenker.assignservice.adapters.driven.infrastructure.relational.mapper;

import dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity.FahrtJpaEntity;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrt;
import jakarta.annotation.Nonnull;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.stream.Collectors;

import static java.util.Objects.requireNonNull;

@Component
public class FahrtMapper {

    @Nonnull
    private final FahrerMapper fahrerMapper;

    public FahrtMapper(@Nonnull final FahrerMapper fahrerMapper) {
        this.fahrerMapper = requireNonNull(fahrerMapper, "fahrerMapper");
    }

    @Nonnull
    public Fahrt toModel(@Nonnull final FahrtJpaEntity fahrtJpaEntity) {
        requireNonNull(fahrtJpaEntity, "fahrtJpaEntity");

        return new Fahrt(
                UUID.fromString(fahrtJpaEntity.getId()),
                fahrtJpaEntity.getStartZeit(),
                fahrtJpaEntity.getEndZeit(),
                fahrtJpaEntity.getDistanz(),
                fahrtJpaEntity.getFahrer().stream().map(fahrerMapper::toModel).collect(Collectors.toSet())
        );
    }

    @Nonnull
    public FahrtJpaEntity toJpaEntity(@Nonnull final Fahrt fahrt) {
        requireNonNull(fahrt, "fahrt");

        return new FahrtJpaEntity(
                fahrt.getId().toString(),
                fahrt.getStartZeit(),
                fahrt.getEndZeit(),
                fahrt.getDistanzInKm(),
                fahrt.getFahrer().stream().map(fahrerMapper::toEntity).toList()
        );
    }
}
