package com.transport.transportcompany.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "client")
@NoArgsConstructor
@Getter
@Setter
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "first_name", nullable = false)
    @Nationalized
    @NotBlank(message = "First name cannot be blank.")
    @Size(max = 30, message = "First name has to stay withing 30 characters.")
    private String  firstName;

    @Column(name = "last_name", nullable = false)
    @Nationalized
    @NotBlank(message = "Last name cannot be blank.")
    @Size(max = 30, message = "Last name has to stay withing 30 characters.")
    private String lastName;

    @ManyToMany(mappedBy = "clients")
    private Set<TransportationService> transportationServices;
}
