package com.app.quantitymeasurement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(
        name = "QuantityInputDTO",
        description = "DTO for quantity operation request"
)
public class QuantityInputDTO {

    // =========================================
    // FIRST QUANTITY
    // =========================================

    @Valid
    @NotNull(message = "First quantity is required")
    @Schema(
            description = "Primary quantity object"
    )
    private QuantityDTO thisQuantityDTO;

    // =========================================
    // SECOND QUANTITY
    // =========================================

    @Valid
    @Schema(
            description = """
                    Secondary quantity object.
                    Required for:
                    compare, add, subtract, divide
                    """
    )
    private QuantityDTO thatQuantityDTO;

    // =========================================
    // TARGET UNIT
    // =========================================

    @Schema(
            description = """
                    Target unit for conversion/add/subtract operations
                    """,
            example = "METER"
    )
    private String targetUnit;
}