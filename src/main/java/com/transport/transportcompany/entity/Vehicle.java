package com.transport.transportcompany.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "vehicle")
@NoArgsConstructor
@Getter
@Setter
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "employee_id", nullable = true, unique = true)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_type_id", nullable = false)
    private VehicleType vehicleType;

    @Column(name = "registration_number", nullable = false)
    @Nationalized
    @NotBlank(message = "Registration number cannot be blank.")
    @Size(max = 10, message = "Registration number has to stay withing 10 characters.")
    @Pattern(
            regexp = ".*\\S.*",
            message = "Registration number cannot be blank."
    )
    private String registrationNumber;

    @OneToMany(mappedBy = "vehicle", fetch = FetchType.LAZY)
    private Set<TransportationService> transportationServices;
}
