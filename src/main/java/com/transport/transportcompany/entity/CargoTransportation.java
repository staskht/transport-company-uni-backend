package com.transport.transportcompany.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;

@Entity
@Table(name = "cargo_transportation")
@NoArgsConstructor
@Getter
@Setter
@PrimaryKeyJoinColumn(name = "transportation_service_id")
public class CargoTransportation extends TransportationService {

    @Nationalized
    @NotBlank
    @Size(max = 100)
    @Column(name = "cargo_description", nullable = false, length = 100)
    private String cargoDescription;

    @NotNull
    @Positive
    @Digits(integer = 6, fraction = 3)
    @Column(name = "cargo_weight", nullable = false,
            precision = 9, scale = 3)
    private BigDecimal cargoWeight;
}
