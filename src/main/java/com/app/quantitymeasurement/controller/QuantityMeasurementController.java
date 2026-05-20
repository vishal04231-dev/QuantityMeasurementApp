package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.dto.QuantityInputDTO;
import com.app.quantitymeasurement.dto.QuantityMeasurementDTO;
import com.app.quantitymeasurement.service.IQuantityMeasurementService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/quantities")
@Tag(
        name = "Quantity Measurement API",
        description = """
                REST APIs for:
                - Comparison
                - Conversion
                - Addition
                - Subtraction
                - Division
                - History Retrieval
                """
)
public class QuantityMeasurementController {

    private final IQuantityMeasurementService service;

    public QuantityMeasurementController(
            IQuantityMeasurementService service
    ) {
        this.service = service;
    }

    // =========================================
    // COMPARE
    // =========================================

    @Operation(
            summary = "Compare two quantities",
            description = "Compares two quantities of the same measurement type"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Comparison successful"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            )
    })
    @PostMapping("/compare")
    public ResponseEntity<QuantityMeasurementDTO> performCompare(
            @Valid @RequestBody QuantityInputDTO input
    ) {

        QuantityMeasurementDTO response =
                service.compare(
                        input.getThisQuantityDTO(),
                        input.getThatQuantityDTO()
                );

        return ResponseEntity.ok(response);
    }

    // =========================================
    // CONVERT
    // =========================================

    @Operation(
            summary = "Convert quantity",
            description = "Converts a quantity to target unit"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Conversion successful"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            )
    })
    @PostMapping("/convert")
    public ResponseEntity<QuantityMeasurementDTO> performConvert(
            @Valid @RequestBody QuantityInputDTO input
    ) {

        if (input.getThatQuantityDTO() == null) {

            throw new IllegalArgumentException(
                    "Target unit is required"
            );
        }

        String targetUnit =
                input.getThatQuantityDTO().getUnit();

        QuantityMeasurementDTO response =
                service.convert(
                        input.getThisQuantityDTO(),
                        targetUnit
                );

        return ResponseEntity.ok(response);
    }

    // =========================================
    // ADD
    // =========================================

    @Operation(
            summary = "Add two quantities",
            description = "Adds two quantities"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Addition successful"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            )
    })
    @PostMapping("/add")
    public ResponseEntity<QuantityMeasurementDTO> performAdd(
            @Valid @RequestBody QuantityInputDTO input
    ) {

        QuantityMeasurementDTO response;

        if (input.getTargetUnit() != null
                && !input.getTargetUnit().isBlank()) {

            response = service.add(
                    input.getThisQuantityDTO(),
                    input.getThatQuantityDTO(),
                    input.getTargetUnit()
            );

        } else {

            response = service.add(
                    input.getThisQuantityDTO(),
                    input.getThatQuantityDTO()
            );
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    // =========================================
    // SUBTRACT
    // =========================================

    @Operation(
            summary = "Subtract two quantities",
            description = "Subtracts two quantities"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Subtraction successful"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            )
    })
    @PostMapping("/subtract")
    public ResponseEntity<QuantityMeasurementDTO> performSubtract(
            @Valid @RequestBody QuantityInputDTO input
    ) {

        QuantityMeasurementDTO response;

        if (input.getTargetUnit() != null
                && !input.getTargetUnit().isBlank()) {

            response = service.subtract(
                    input.getThisQuantityDTO(),
                    input.getThatQuantityDTO(),
                    input.getTargetUnit()
            );

        } else {

            response = service.subtract(
                    input.getThisQuantityDTO(),
                    input.getThatQuantityDTO()
            );
        }

        return ResponseEntity.ok(response);
    }

    // =========================================
    // DIVIDE
    // =========================================

    @Operation(
            summary = "Divide two quantities",
            description = "Divides two quantities"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Division successful"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            )
    })
    @PostMapping("/divide")
    public ResponseEntity<QuantityMeasurementDTO> performDivide(
            @Valid @RequestBody QuantityInputDTO input
    ) {

        QuantityMeasurementDTO response =
                service.divide(
                        input.getThisQuantityDTO(),
                        input.getThatQuantityDTO()
                );

        return ResponseEntity.ok(response);
    }

    // =========================================
    // HISTORY BY OPERATION
    // =========================================

    @Operation(
            summary = "Get history by operation",
            description = "Returns operation history"
    )
    @GetMapping("/history/operation/{operation}")
    public ResponseEntity<List<QuantityMeasurementDTO>>
    getHistoryByOperation(

            @Parameter(description = "Operation type")
            @PathVariable String operation
    ) {

        return ResponseEntity.ok(
                service.getHistoryByOperation(operation)
        );
    }

    // =========================================
    // HISTORY BY TYPE
    // =========================================

    @Operation(
            summary = "Get history by type",
            description = "Returns measurement type history"
    )
    @GetMapping("/history/type/{type}")
    public ResponseEntity<List<QuantityMeasurementDTO>>
    getHistoryByType(

            @Parameter(description = "Measurement type")
            @PathVariable String type
    ) {

        return ResponseEntity.ok(
                service.getHistoryByType(type)
        );
    }

    // =========================================
    // ERROR HISTORY
    // =========================================

    @Operation(
            summary = "Get error history",
            description = "Returns all failed operations"
    )
    @GetMapping("/history/errors")
    public ResponseEntity<List<QuantityMeasurementDTO>>
    getErrorHistory() {

        return ResponseEntity.ok(
                service.getErrorHistory()
        );
    }

    // =========================================
    // OPERATION COUNT
    // =========================================

    @Operation(
            summary = "Get operation count",
            description = "Returns successful operation count"
    )
    @GetMapping("/count/{operation}")
    public ResponseEntity<Long> getCountByOperation(

            @Parameter(description = "Operation type")
            @PathVariable String operation
    ) {

        return ResponseEntity.ok(
                service.getCountByOperation(operation)
        );
    }

    // =========================================
    // HEALTH CHECK
    // =========================================

    @Operation(
            summary = "Health Check",
            description = "API health check endpoint"
    )
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {

        return ResponseEntity.ok(
                "Quantity Measurement API is running successfully!"
        );
    }
}