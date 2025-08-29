package dev.bruenker.assignservice.adapters.driven.infrastructure.relational.repository;

import dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity.FahrerJpaEntity;
import jakarta.annotation.Nonnull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FahrerJpaRepository extends JpaRepository<FahrerJpaEntity, UUID> {
    @Nonnull
    Optional<FahrerJpaEntity> findByVorname(@Nonnull String vorname);
}
