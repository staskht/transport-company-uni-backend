package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.Qualification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Set;
import java.util.UUID;

public interface QualificationRepository extends JpaRepository<Qualification, Long> {
    @Query("""
    SELECT CASE WHEN COUNT(q) > 0 THEN true ELSE false END
    FROM Qualification q
    JOIN q.vehicleTypes vt
    WHERE vt.id = :vehicleTypeId
    AND NOT EXISTS (
        SELECT e.id
        FROM Employee e
        JOIN e.qualifications eq
        WHERE e.id = :employeeId
        AND eq.id = q.id
    )
    """)
    boolean hasMissingQualifications(
            @Param("vehicleTypeId") long vehicleTypeId,
            @Param("employeeId") UUID employeeId);
}
