package dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

import static java.util.Objects.requireNonNull;

@Entity
@Table(name = "fahrer")
public class FahrerJpaEntity {
    @Id
    @Nonnull
    @Column(name="id")
    private UUID id;

    @Nonnull
    @Column(name="vorname")
    private String vorname;

    @Nonnull
    @Column(name="nachname")
    private String nachname;

    // No argument constructor for Hibernate
    public FahrerJpaEntity() {
    }

    public FahrerJpaEntity(
            @Nonnull final UUID id,
            @Nonnull final String vorname,
            @Nonnull final String nachname) {
        this.id = requireNonNull(id, "id");
        this.vorname = requireNonNull(vorname, "vorname");
        this.nachname = requireNonNull(nachname, "nachname");
    }

    public void setId(@Nonnull final UUID id) {
        this.id = requireNonNull(id, "id");
    }

    @Nonnull
    public UUID getId() {
        return id;
    }

    @Nonnull
    public String getVorname() {
        return vorname;
    }

    @Nonnull
    public String getNachname() {
        return nachname;
    }
}
