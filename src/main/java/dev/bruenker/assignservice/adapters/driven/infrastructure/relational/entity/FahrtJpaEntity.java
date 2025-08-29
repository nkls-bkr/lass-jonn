package dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;

import java.time.ZonedDateTime;
import java.util.List;

import static java.util.Objects.requireNonNull;

@Entity
@Table(name = "fahrt")
public class FahrtJpaEntity {

    @Nonnull
    @Id
    @Column(name = "id")
    private String id;

    @Nonnull
    @Column(name = "start_time")
    private ZonedDateTime startZeit;

    @Nonnull
    @Column(name = "end_time")
    private ZonedDateTime endZeit;

    @Nonnull
    @Column(name = "distanz")
    private Double distanz;

    @Nonnull
    @ManyToMany(cascade = {
            CascadeType.DETACH,
            CascadeType.MERGE,
            CascadeType.REFRESH
    }, fetch = FetchType.EAGER)
    @JoinTable(
            name = "fahrt_fahrer",
            joinColumns = @JoinColumn(name = "fahrt_id"),
            inverseJoinColumns = @JoinColumn(name = "fahrer_id")
    )
    private List<FahrerJpaEntity> fahrer;

    // No argument constructor for Hibernate
    public FahrtJpaEntity() {
    }

    public FahrtJpaEntity(
            @Nonnull final String id,
            @Nonnull final ZonedDateTime startZeit,
            @Nonnull final ZonedDateTime endZeit,
            @Nonnull final Double distanz,
            @Nullable final List<FahrerJpaEntity> fahrer) {
        this.id = requireNonNull(id, "id");
        this.startZeit = requireNonNull(startZeit, "startZeit");
        this.endZeit = requireNonNull(endZeit, "endZeit");
        this.distanz = requireNonNull(distanz, "distanz");
        this.fahrer = requireNonNull(fahrer, "firstName");
    }

    @Nonnull
    public String getId() {
        return id;
    }

    @Nonnull
    public ZonedDateTime getStartZeit() {
        return startZeit;
    }

    @Nonnull
    public ZonedDateTime getEndZeit() {
        return endZeit;
    }

    @Nonnull
    public Double getDistanz() {
        return distanz;
    }

    @Nonnull
    public List<FahrerJpaEntity> getFahrer() {
        return fahrer;
    }
}
