package com.app.quantitymeasurement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(
        name = "QuantityDTO",
        description = "DTO for quantity measurement input"
)
public class QuantityDTO {

    // =========================================
    // VALUE
    // =========================================

    @NotNull(message = "Value cannot be null")
    @Positive(message = "Value must be greater than zero")
    @Schema(
            description = "Numeric quantity value",
            example = "10.5"
    )
    private Double value;

    // =========================================
    // UNIT
    // =========================================

    @NotBlank(message = "Unit cannot be empty")
    @Schema(
            description = "Measurement unit",
            example = "FEET"
    )
    private String unit;

    // =========================================
    // MEASUREMENT TYPE
    // =========================================

    @NotBlank(message = "Measurement type cannot be empty")
    @Pattern(
            regexp = "^(LENGTH|WEIGHT|VOLUME|TEMPERATURE)$",
            message = """
                    Measurement type must be:
                    LENGTH, WEIGHT, VOLUME, or TEMPERATURE
                    """
    )
    @Schema(
            description = """
                    Supported measurement type:
                    LENGTH, WEIGHT, VOLUME, TEMPERATURE
                    """,
            example = "LENGTH"
    )
    private String measurementType;

    // =========================================
    // ERROR HANDLING
    // =========================================

    @Builder.Default
    @Schema(
            description = "Indicates whether error occurred",
            example = "false"
    )
    private Boolean hasError = false;

    @Schema(
            description = "Error message if operation fails",
            example = "Invalid unit"
    )
    private String errorMessage;

    // =========================================
    // SUCCESS CONSTRUCTOR
    // =========================================

    public QuantityDTO(
            Double value,
            String unit,
            String measurementType
    ) {

        this.value = value;
        this.unit = unit;
        this.measurementType = measurementType;
        this.hasError = false;
        this.errorMessage = null;
    }

    // =========================================
    // ERROR CONSTRUCTOR
    // =========================================

    public QuantityDTO(String errorMessage) {

        this.value = 0.0;
        this.unit = "UNKNOWN";
        this.measurementType = "UNKNOWN";
        this.hasError = true;
        this.errorMessage = errorMessage;
    }
}