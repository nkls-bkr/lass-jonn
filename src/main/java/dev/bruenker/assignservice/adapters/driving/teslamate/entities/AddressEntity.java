package dev.bruenker.assignservice.adapters.driving.teslamate.entities;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import static java.util.Objects.requireNonNull;

@Entity
@Table(name = "addresses")
public class AddressEntity {

    @Id
    @Nonnull
    @Column(name="id")
    private Long id;

    @Nullable
    @Column(name="name")
    private String name;

    @Nullable
    @Column(name="house_number")
    private String houseNumber;

    @Nullable
    @Column(name="road")
    private String street;

    @Nullable
    @Column(name="city")
    private String city;

    //No argument constructor for Hibernate
    public AddressEntity() {
    }

    public AddressEntity(
            @Nonnull final Long id,
            @Nullable final String name,
            @Nullable final String houseNumber,
            @Nonnull final String street,
            @Nonnull final String city
    ) {
        this.id = requireNonNull(id, "id");
        this.name = name;
        this.houseNumber = houseNumber;
        this.street = requireNonNull(street, "street");
        this.city = requireNonNull(city, "city");
    }

    @Nonnull
    public Long getId() {
        return id;
    }

    @Nullable
    public String getName() {
        return name;
    }

    @Nullable
    public String getHouseNumber() {
        return houseNumber;
    }

    @Nullable
    public String getStreet() {
        return street;
    }

    @Nullable
    public String getCity() {
        return city;
    }
}
