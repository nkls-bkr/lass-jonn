package dev.bruenker.assignservice.adapters.driven.infrastructure.relational.mapper;

import dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity.FahrerJpaEntity;
import dev.bruenker.assignservice.domain.fahrt.model.Fahrer;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Component;

@Component
public class FahrerMapper {

    @Nullable
    public FahrerJpaEntity toEntity(@Nullable final Fahrer fahrer) {
        if (fahrer == null) {
            return null;
        }

        return new FahrerJpaEntity(
                fahrer.getId(),
                fahrer.getVorname(),
                fahrer.getNachname()
        );
    }

    @Nullable
    public Fahrer toModel(@Nullable final FahrerJpaEntity fahrerJpaEntity) {
        if (fahrerJpaEntity == null) {
            return null;
        }

        return new Fahrer(
                fahrerJpaEntity.getId(),
                fahrerJpaEntity.getVorname(),
                fahrerJpaEntity.getNachname()
        );
    }
}
