package dev.bruenker.assignservice.adapters.driven.infrastructure.relational.repository;

import dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity.FahrtJpaEntity;
import dev.bruenker.assignservice.adapters.driven.infrastructure.relational.mapper.FahrtMapper;
import dev.bruenker.assignservice.application.driven.fahrt.port.FahrtRepositoryPort;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrt;
import jakarta.annotation.Nonnull;
import org.springframework.stereotype.Repository;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static java.util.Objects.requireNonNull;

@Repository
public class FahrtRepositoryImpl implements FahrtRepositoryPort {

    @Nonnull
    final FahrtJpaRepository fahrtJpaRepository;

    @Nonnull
    final FahrtMapper fahrtMapper;

    public FahrtRepositoryImpl(
            @Nonnull final FahrtJpaRepository fahrtJpaRepository,
            @Nonnull final FahrtMapper fahrtMapper
    ) {
        this.fahrtJpaRepository = requireNonNull(fahrtJpaRepository, "fahrerRepository");
        this.fahrtMapper = requireNonNull(fahrtMapper, "fahrtMapper");
    }

    @Nonnull
    @Override
    public Fahrt save(@Nonnull final Fahrt fahrt) {
        final FahrtJpaEntity fahrtJpaEntity = fahrtMapper.toJpaEntity(fahrt);

        return fahrtMapper.toModel(fahrtJpaRepository.save(fahrtJpaEntity));
    }

    @Nonnull
    @Override
    public List<Fahrt> holeUeberlappendeFahrten(@Nonnull final ZonedDateTime startZeit, @Nonnull final ZonedDateTime endZeit) {
        final List<FahrtJpaEntity> fahrtJpaEntities = fahrtJpaRepository.findeUeberlappendeFahrten(startZeit, endZeit);

        return fahrtJpaEntities.stream().map(fahrtMapper::toModel).toList();
    }

    @Nonnull
    @Override
    public List<Fahrt> saveAll(@Nonnull final List<Fahrt> fahrten) {
        final List<FahrtJpaEntity> fahrtJpaEntities = fahrtJpaRepository.saveAll(fahrten.stream().map(fahrtMapper::toJpaEntity).toList());

        return fahrtJpaEntities.stream().map(fahrtMapper::toModel).toList();
    }

    @Override
    public void removeById(@Nonnull final UUID id) {
        requireNonNull(id, "id");

        fahrtJpaRepository.deleteById(id.toString());
    }

    @Nonnull
    @Override
    public Optional<Fahrt> findById(@Nonnull final UUID id) {
        requireNonNull(id, "id");

        return fahrtJpaRepository.findById(id.toString()).map(fahrtMapper::toModel);
    }

    @Nonnull
    @Override
    public List<Fahrt> findAllById(@Nonnull List<UUID> ids) {
        requireNonNull(ids, "ids");

        return fahrtJpaRepository.findAllById(ids.stream().map(UUID::toString).toList()).stream()
                .map(fahrtMapper::toModel)
                .toList();
    }

    @Override
    public Optional<Fahrt> findLetzteFahrt() {
        return fahrtJpaRepository.findFirstByEnd().map(fahrtMapper::toModel);
    }
}
