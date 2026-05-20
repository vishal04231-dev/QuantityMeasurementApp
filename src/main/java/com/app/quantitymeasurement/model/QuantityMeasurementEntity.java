package com.app.quantitymeasurement.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "quantity_measurement_entity",
        indexes = {
                @Index(name = "idx_operation", columnList = "operation"),
                @Index(name = "idx_measurement_type", columnList = "measurement_type"),
                @Index(name = "idx_created_at", columnList = "created_at"),
                @Index(name = "idx_is_error", columnList = "is_error")
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuantityMeasurementEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================================
    // OPERATION DETAILS
    // =========================================

    @Column(name = "operation", nullable = false, length = 50)
    private String operation;

    @Column(name = "measurement_type", nullable = false, length = 50)
    private String measurementType;

    // =========================================
    // INPUT 1
    // =========================================

    @Column(name = "input_value1", nullable = false)
    private Double inputValue1;

    @Column(name = "input_unit1", nullable = false, length = 50)
    private String inputUnit1;

    // =========================================
    // INPUT 2
    // =========================================

    @Column(name = "input_value2")
    private Double inputValue2;

    @Column(name = "input_unit2", length = 50)
    private String inputUnit2;

    // =========================================
    // TARGET / RESULT
    // =========================================

    @Column(name = "target_unit", length = 50)
    private String targetUnit;

    @Column(name = "result_value")
    private Double resultValue;

    @Column(name = "result_unit", length = 50)
    private String resultUnit;

    // =========================================
    // ERROR HANDLING
    // =========================================

    @Column(name = "is_error", nullable = false)
    private Boolean isError = Boolean.FALSE;

    @Column(name = "error_message", length = 1000)
    private String errorMessage;

    // =========================================
    // AUDIT FIELDS
    // =========================================

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // =========================================
    // JPA CALLBACKS
    // =========================================

    @PrePersist
    protected void onCreate() {

        LocalDateTime now = LocalDateTime.now();

        this.createdAt = now;
        this.updatedAt = now;

        if (this.isError == null) {
            this.isError = Boolean.FALSE;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}