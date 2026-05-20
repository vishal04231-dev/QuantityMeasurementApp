package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.model.QuantityMeasurementEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface QuantityMeasurementRepository
        extends JpaRepository<QuantityMeasurementEntity, Long> {

    // =========================================
    // FIND BY OPERATION
    // =========================================

    List<QuantityMeasurementEntity> findByOperation(String operation);

    // =========================================
    // FIND BY MEASUREMENT TYPE
    // =========================================

    List<QuantityMeasurementEntity> findByMeasurementType(String measurementType);

    // =========================================
    // FIND RECORDS CREATED AFTER DATE
    // =========================================

    List<QuantityMeasurementEntity> findByCreatedAtAfter(LocalDateTime dateTime);

    // =========================================
    // FIND ERROR RECORDS
    // =========================================

    List<QuantityMeasurementEntity> findByIsErrorTrue();

    // =========================================
    // FIND ERROR RECORDS ORDERED BY LATEST
    // =========================================

    List<QuantityMeasurementEntity> findByIsErrorTrueOrderByCreatedAtDesc();

    // =========================================
    // COUNT SUCCESSFUL OPERATIONS
    // =========================================

    long countByOperationAndIsErrorFalse(String operation);

    // =========================================
    // CUSTOM JPQL QUERY:
    // SUCCESSFUL OPERATIONS ONLY
    // =========================================

    @Query("""
            SELECT e
            FROM QuantityMeasurementEntity e
            WHERE e.operation = :operation
            AND e.isError = false
            ORDER BY e.createdAt DESC
            """)
    List<QuantityMeasurementEntity> findSuccessfulByOperation(
            @Param("operation") String operation
    );

    // =========================================
    // CUSTOM JPQL QUERY:
    // COUNT SUCCESSFUL OPERATIONS
    // =========================================

    @Query("""
            SELECT COUNT(e)
            FROM QuantityMeasurementEntity e
            WHERE e.operation = :operation
            AND e.isError = false
            """)
    long countSuccessfulOperations(
            @Param("operation") String operation
    );

    // =========================================
    // FIND ALL RECORDS ORDERED BY LATEST
    // =========================================

    List<QuantityMeasurementEntity> findAllByOrderByCreatedAtDesc();

    // =========================================
    // FIND BY OPERATION ORDERED BY LATEST
    // =========================================

    List<QuantityMeasurementEntity>
    findByOperationOrderByCreatedAtDesc(String operation);

    // =========================================
    // FIND BY MEASUREMENT TYPE ORDERED
    // =========================================

    List<QuantityMeasurementEntity>
    findByMeasurementTypeOrderByCreatedAtDesc(
            String measurementType
    );
}