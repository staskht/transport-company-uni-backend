package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.TransportationService;
import com.transport.transportcompany.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@NoRepositoryBean
public interface TransportationServiceRepository<E extends TransportationService>
        extends JpaRepository<E, UUID> {
    Optional<E> findByIdAndCompanyId(UUID id, UUID companyId);

    @Query("""
    SELECT CASE WHEN COUNT(ts) > 0 THEN true ELSE false END
    FROM TransportationService ts, Vehicle v
    WHERE ts.id = :transportationServiceId
    AND v.id = :vehicleId
    AND NOT EXISTS (
        SELECT q.id
        FROM TransportationService t
        JOIN t.qualifications q
        WHERE t.id = ts.id
        AND q NOT MEMBER OF v.vehicleType.qualifications
    )
    """)
    boolean isVehicleQualifiedForTransportationService(
            @Param("transportationServiceId") UUID transportationServiceId,
            @Param("vehicleId") UUID vehicleId
    );

    @Query("""
    SELECT CASE WHEN COUNT(ts) > 0 THEN true ELSE false END
    FROM TransportationService ts, Employee e
    WHERE ts.id = :transportationServiceId
    AND e.id = :employeeId
    AND NOT EXISTS (
        SELECT q.id
        FROM TransportationService t
        JOIN t.qualifications q
        WHERE t.id = ts.id
        AND q NOT MEMBER OF e.qualifications
    )
    """)
    boolean isEmployeeQualifiedForTransportationService(
            @Param("transportationServiceId") UUID transportationServiceId,
            @Param("employeeId") UUID employeeId
    );
}
