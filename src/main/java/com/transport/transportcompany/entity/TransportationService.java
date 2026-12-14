package com.transport.transportcompany.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "transportation_service")
@NoArgsConstructor
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class TransportationService {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Nationalized
    @NotBlank
    @Size(max = 50)
    @Column(name = "starting_point", nullable = false, length = 50)
    private String startingPoint;

    @Nationalized
    @NotBlank
    @Size(max = 50)
    @Column(name = "end_point", nullable = false, length = 50)
    private String endPoint;

    @NotNull
    @Column(name = "date_of_departure", nullable = false)
    private LocalDate dateOfDeparture;

    @Column(name = "date_of_arrival")
    private LocalDate dateOfArrival;

    @NotNull
    @Positive
    @Digits(integer = 10, fraction = 2)
    @Column(name = "expected_income", nullable = false,
            precision = 10, scale = 2)
    private BigDecimal expectedIncome;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "transportation_service_client",
            joinColumns = @JoinColumn(name = "transportation_service_id"),
            inverseJoinColumns = @JoinColumn(name = "client_id")
    )
    private Set<Client> clients;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "transportation_service_qualification",
            joinColumns = @JoinColumn(name = "transportation_service_id"),
            inverseJoinColumns = @JoinColumn(name = "qualification_id")
    )
    private Set<Qualification> qualifications;
}
