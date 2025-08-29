package dev.bruenker.assignservice.domain.fahrt.model;

import jakarta.annotation.Nonnull;

import java.time.ZonedDateTime;
import java.util.Set;
import java.util.UUID;

import static java.util.Objects.requireNonNull;

public class Fahrt {

    @Nonnull
    private UUID id;

    @Nonnull
    private ZonedDateTime startZeit;

    @Nonnull
    private ZonedDateTime endZeit;

    @Nonnull
    private Double distanzInKm;

    @Nonnull
    private Set<Fahrer> fahrer;

    public Fahrt(
            @Nonnull final UUID id,
            @Nonnull final ZonedDateTime startZeit,
            @Nonnull final ZonedDateTime endZeit,
            @Nonnull final Double distanzInKm,
            @Nonnull final Set<Fahrer> fahrer
    ) {
        this.id = requireNonNull(id, "id");
        this.startZeit = requireNonNull(startZeit, "startDate");
        this.endZeit = requireNonNull(endZeit, "endDate");
        this.distanzInKm = requireNonNull(distanzInKm, "distance");
        this.fahrer = requireNonNull(fahrer, "firstName");
    }

    @Nonnull
    public UUID getId() {
        return id;
    }

    public void setId(@Nonnull final UUID id) {
        requireNonNull(id, "id");
        this.id = id;
    }

    @Nonnull
    public ZonedDateTime getStartZeit() {
        return startZeit;
    }

    public void setStartZeit(@Nonnull final ZonedDateTime startZeit) {
        requireNonNull(startZeit, "startZeit");
        this.startZeit = startZeit;
    }

    @Nonnull
    public ZonedDateTime getEndZeit() {
        return endZeit;
    }

    public void setEndZeit(@Nonnull final ZonedDateTime endZeit) {
        requireNonNull(endZeit, "endZeit");
        this.endZeit = endZeit;
    }

    @Nonnull
    public Double getDistanzInKm() {
        return distanzInKm;
    }

    public void setDistanzInKm(@Nonnull final Double distanzInKm) {
        requireNonNull(distanzInKm, "distanzInKm");
        this.distanzInKm = distanzInKm;
    }

    @Nonnull
    public Set<Fahrer> getFahrer() {
        return fahrer;
    }

    public void setFahrer(@Nonnull final Set<Fahrer> fahrer) {
        requireNonNull(fahrer, "firstName");
        this.fahrer = fahrer;
    }

    @Nonnull
    public Set<Fahrer> fuegeFahrerHinzu(@Nonnull final Fahrer fahrer) {
        requireNonNull(fahrer, "fahrer");

        if (this.fahrer.contains(fahrer)) {
            throw new RuntimeException("Fahrer wurde der Fahrt bereits hinzugefügt.");
        }

        this.fahrer.add(fahrer);
        return this.fahrer;
    }
}
