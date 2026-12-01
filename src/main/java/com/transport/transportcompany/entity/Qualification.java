package com.transport.transportcompany.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.util.Set;

@Entity
@Table(name = "qualification")
@NoArgsConstructor
@Getter
@Setter
public class Qualification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    @Nationalized
    @NotBlank(message = "Code cannot be blank.")
    @Size(max = 10, message = "Code has to stay withing 10 characters.")
    private String code;

    @ManyToMany(mappedBy = "qualifications")
    private Set<Employee> employees;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "vehicle_type_qualification",
            joinColumns = @JoinColumn(name = "qualification_id"),
            inverseJoinColumns = @JoinColumn(name = "vehicle_type_id")
    )
    private Set<VehicleType> vehicleTypes;

    @ManyToMany(mappedBy = "qualifications")
    private Set<TransportationService> transportationServices;
}
