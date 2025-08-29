package dev.bruenker.assignservice.domain.fahrt.model;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

import java.util.Objects;
import java.util.UUID;

import static java.util.Objects.requireNonNull;

public class Fahrer {
    @Nonnull
    private UUID id;

    @Nonnull
    private String vorname;

    @Nonnull
    private String nachname;

    public Fahrer(
            @Nonnull final UUID id,
            @Nonnull final String vorname,
            @Nonnull final String nachname
    ) {
        this.id = requireNonNull(id, "id");
        this.vorname = requireNonNull(vorname, "vorname");
        this.nachname = requireNonNull(nachname, "nachname");
    }

    @Nonnull
    public UUID getId() {
        return id;
    }

    public void setId(@Nonnull final UUID id) {
        this.id = requireNonNull(id, "id");
    }

    @Nonnull
    public String getVorname() {
        return vorname;
    }

    public void setVorname(@Nonnull final String vorname) {
        this.vorname = requireNonNull(vorname, "vorname");
    }

    @Nonnull
    public String getNachname() {
        return nachname;
    }

    public void setNachname(@Nonnull final String nachname) {
        this.nachname = requireNonNull(nachname, "nachname");
    }

    @Override
    public boolean equals(@Nullable final Object otherObject) {
        if (this == otherObject) return true;
        if (otherObject == null || getClass() != otherObject.getClass()) return false;
        final Fahrer fahrer = (Fahrer) otherObject;
        return Objects.equals(id, fahrer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
