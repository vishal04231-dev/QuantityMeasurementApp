package com.app.quantitymeasurement.dto;

import com.app.quantitymeasurement.model.QuantityMeasurementEntity;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(
        name = "QuantityMeasurementDTO",
        description = "DTO for quantity measurement response"
)
public class QuantityMeasurementDTO {

    // =========================================
    // ID
    // =========================================

    @Schema(
            description = "Database ID",
            example = "1"
    )
    private Long id;

    // =========================================
    // OPERATION DETAILS
    // =========================================

    @Schema(
            description = "Operation performed",
            example = "ADD"
    )
    private String operation;

    @Schema(
            description = "Measurement type",
            example = "LENGTH"
    )
    private String measurementType;

    // =========================================
    // INPUT VALUES
    // =========================================

    @Schema(
            description = "First input value",
            example = "10.0"
    )
    private Double inputValue1;

    @Schema(
            description = "First input unit",
            example = "FEET"
    )
    private String inputUnit1;

    @Schema(
            description = "Second input value",
            example = "5.0"
    )
    private Double inputValue2;

    @Schema(
            description = "Second input unit",
            example = "INCH"
    )
    private String inputUnit2;

    // =========================================
    // TARGET / RESULT
    // =========================================

    @Schema(
            description = "Target conversion unit",
            example = "METER"
    )
    private String targetUnit;

    @Schema(
            description = "Result value",
            example = "3.2"
    )
    private Double resultValue;

    @Schema(
            description = "Result unit",
            example = "METER"
    )
    private String resultUnit;

    // =========================================
    // ERROR DETAILS
    // =========================================

    @Builder.Default
    @Schema(
            description = "Indicates whether operation failed",
            example = "false"
    )
    private Boolean isError = false;

    @Schema(
            description = "Error message if operation failed",
            example = "Invalid unit"
    )
    private String errorMessage;

    @Schema(
            description = "Response message",
            example = "Operation successful"
    )
    private String message;

    // =========================================
    // TIMESTAMPS
    // =========================================

    @Schema(
            description = "Creation timestamp"
    )
    private LocalDateTime createdAt;

    @Schema(
            description = "Last updated timestamp"
    )
    private LocalDateTime updatedAt;

    // =========================================
    // ENTITY -> DTO
    // =========================================

    public static QuantityMeasurementDTO fromEntity(
            QuantityMeasurementEntity entity
    ) {

        if (entity == null) {
            return null;
        }

        return QuantityMeasurementDTO.builder()
                .id(entity.getId())
                .operation(entity.getOperation())
                .measurementType(entity.getMeasurementType())
                .inputValue1(entity.getInputValue1())
                .inputUnit1(entity.getInputUnit1())
                .inputValue2(entity.getInputValue2())
                .inputUnit2(entity.getInputUnit2())
                .targetUnit(entity.getTargetUnit())
                .resultValue(entity.getResultValue())
                .resultUnit(entity.getResultUnit())
                .isError(entity.getIsError())
                .errorMessage(entity.getErrorMessage())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .message(
                        Boolean.TRUE.equals(entity.getIsError())
                                ? entity.getErrorMessage()
                                : "Operation successful"
                )
                .build();
    }

    // =========================================
    // DTO -> ENTITY
    // =========================================

    public QuantityMeasurementEntity toEntity() {

        return QuantityMeasurementEntity.builder()
                .id(this.id)
                .operation(this.operation)
                .measurementType(this.measurementType)
                .inputValue1(this.inputValue1)
                .inputUnit1(this.inputUnit1)
                .inputValue2(this.inputValue2)
                .inputUnit2(this.inputUnit2)
                .targetUnit(this.targetUnit)
                .resultValue(this.resultValue)
                .resultUnit(this.resultUnit)
                .isError(
                        this.isError != null
                                ? this.isError
                                : false
                )
                .errorMessage(this.errorMessage)
                .build();
    }

    // =========================================
    // ENTITY LIST -> DTO LIST
    // =========================================

    public static List<QuantityMeasurementDTO>
    fromEntityList(

            List<QuantityMeasurementEntity> entities
    ) {

        if (entities == null || entities.isEmpty()) {

            return List.of();
        }

        return entities.stream()
                .map(QuantityMeasurementDTO::fromEntity)
                .collect(Collectors.toList());
    }
}