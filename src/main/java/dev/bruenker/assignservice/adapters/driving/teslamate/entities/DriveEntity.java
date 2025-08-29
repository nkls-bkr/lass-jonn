package dev.bruenker.assignservice.adapters.driving.teslamate.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;

import java.time.LocalDateTime;

import static java.util.Objects.requireNonNull;

@Entity(name = "drives")
@Table(name = "drives")
public class DriveEntity {

    @Nonnull
    @Id
    @Column(name="id")
    private Long id;

    @Nonnull
    @Column(name="start_date")
    private LocalDateTime startDate;

    @Nonnull
    @Column(name="end_date")
    private LocalDateTime endDate;

    @Nonnull
    @Column(name="distance")
    private Double distance;

    @Nonnull
    @OneToOne
    @JoinColumn(name = "start_address_id", referencedColumnName = "id")
    private AddressEntity startAddress;

    @Nonnull
    @OneToOne
    @JoinColumn(name = "end_address_id", referencedColumnName = "id")
    private AddressEntity endAddress;

    // No argument constructor for Hibernate
    public DriveEntity() {
    }

    public DriveEntity(
            @Nonnull final Long id,
            @Nonnull final LocalDateTime startDate,
            @Nonnull final LocalDateTime endDate,
            @Nonnull final Double distance,
            @Nonnull final AddressEntity startAddress,
            @Nonnull final AddressEntity endAddress) {
        this.id = requireNonNull(id, "id");
        this.startDate = requireNonNull(startDate, "startDate");
        this.endDate = requireNonNull(endDate, "endDate");
        this.distance = requireNonNull(distance, "distance");
        this.startAddress = requireNonNull(startAddress, "startAddress");
        this.endAddress = requireNonNull(endAddress, "endAddress");
    }

    @Nonnull
    public Long getId() {
        return id;
    }

    @Nonnull
    public LocalDateTime getStartDate() {
        return startDate;
    }

    @Nonnull
    public LocalDateTime getEndDate() {
        return endDate;
    }

    @Nonnull
    public Double getDistance() {
        return distance;
    }

    @Nonnull
    public AddressEntity getStartAddress() {
        return startAddress;
    }

    @Nonnull
    public AddressEntity getEndAddress() {
        return endAddress;
    }

    @Override
    public String toString() {
        return "DriveEntity{" +
                "id=" + id +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", distance=" + distance +
                ", startAddress=" + startAddress +
                ", endAddress=" + endAddress +
                '}';
    }
}
