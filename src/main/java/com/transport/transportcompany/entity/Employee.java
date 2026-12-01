package com.transport.transportcompany.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "employee")
@NoArgsConstructor
@Getter
@Setter
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(name = "first_name", nullable = false)
    @Nationalized
    @NotBlank(message = "First name cannot be blank.")
    @Size(max = 20, message = "First name has to stay withing 20 characters.")
    private String  firstName;

    @Column(name = "last_name", nullable = false)
    @Nationalized
    @NotBlank(message = "Last name cannot be blank.")
    @Size(max = 20, message = "Last name has to stay withing 20 characters.")
    private String lastName;

    @Column(name = "personal_identification_number", nullable = false)
    @Nationalized
    @NotBlank(message = "Personal Id number cannot be blank.")
    @Size(max = 20, message = "Personal Id number has to stay withing 20 characters.")
    private String personalIdentificationNumber;

    @NotNull
    @Column(name = "date_of_employment", nullable = false)
    private LocalDate dateOfEmployment;

    @NotNull
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal salary;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "employee_qualification",
            joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn(name = "qualification_id")
    )
    private Set<Qualification> qualifications;

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
    private Set<TransportationService> transportationServices;
}
