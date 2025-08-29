package dev.bruenker.assignservice.adapters.driven.infrastructure.relational.repository;

import dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity.FahrerJpaEntity;
import dev.bruenker.assignservice.adapters.driven.infrastructure.relational.mapper.FahrerMapper;
import dev.bruenker.assignservice.application.driven.fahrt.port.FahrerRepositoryPort;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrer;
import jakarta.annotation.Nonnull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static java.util.Objects.requireNonNull;

@Repository
public class FahrerRepositoryPortImpl implements FahrerRepositoryPort {

    @Nonnull
    final FahrerJpaRepository fahrerJpaRepository;

    @Nonnull
    final FahrerMapper fahrerMapper;

    public FahrerRepositoryPortImpl(
            @Nonnull final FahrerJpaRepository fahrerJpaRepository,
            @Nonnull final FahrerMapper fahrerMapper
    ) {
        this.fahrerJpaRepository = requireNonNull(fahrerJpaRepository, "fahrerRepository");
        this.fahrerMapper = requireNonNull(fahrerMapper, "fahrerMapper");
    }

    @Nonnull
    @Override
    public Optional<Fahrer> findById(@Nonnull final UUID id) {
        requireNonNull(id, "id");

        final Optional<FahrerJpaEntity> foundFahrerEntity = fahrerJpaRepository.findById(id);

        return foundFahrerEntity.map(fahrerMapper::toModel);
    }

    @Nonnull
    @Override
    public Optional<Fahrer> findByVorname(@Nonnull final String vorname) {
        final Optional<FahrerJpaEntity> foundEntity = fahrerJpaRepository.findByVorname(vorname);

        return foundEntity.map(fahrerMapper::toModel);
    }

    @Nonnull
    @Override
    public List<Fahrer> findAll() {
        final List<FahrerJpaEntity> foundFahrerEntities = fahrerJpaRepository.findAll();

        return foundFahrerEntities.stream().map(fahrerMapper::toModel).toList();
    }

    @Nonnull
    @Override
    public Fahrer save(@Nonnull final Fahrer fahrer) {
        requireNonNull(fahrer, "driver");

        final FahrerJpaEntity fahrerJpaEntityToSave = fahrerMapper.toEntity(fahrer);

        final FahrerJpaEntity savedFahrerJpaEntity = fahrerJpaRepository.save(fahrerJpaEntityToSave);

        return fahrerMapper.toModel(savedFahrerJpaEntity);
    }
}
