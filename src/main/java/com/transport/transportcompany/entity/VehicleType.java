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
@Table(name = "vehicle_type")
@NoArgsConstructor
@Getter
@Setter
public class VehicleType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "vehicle_type_name", nullable = false)
    @Nationalized
    @NotBlank(message = "Type name cannot be blank.")
    @Size(max = 20, message = "Type name has to stay withing 20 characters.")
    private String vehicleTypeName;

    @OneToMany(mappedBy = "vehicleType", fetch = FetchType.LAZY)
    private Set<Vehicle> vehicles;

    @ManyToMany(mappedBy = "vehicleTypes")
    private Set<Qualification> qualifications;
}
