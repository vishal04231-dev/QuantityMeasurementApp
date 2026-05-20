package com.app.quantitymeasurement.service.impl;

import com.app.quantitymeasurement.dto.QuantityDTO;
import com.app.quantitymeasurement.dto.QuantityMeasurementDTO;
import com.app.quantitymeasurement.enums.IMeasurable;
import com.app.quantitymeasurement.enumsImpl.LengthUnit;
import com.app.quantitymeasurement.enumsImpl.TemperatureUnit;
import com.app.quantitymeasurement.enumsImpl.VolumeUnit;
import com.app.quantitymeasurement.enumsImpl.WeightUnit;
import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.model.Quantity;
import com.app.quantitymeasurement.model.QuantityMeasurementEntity;
import com.app.quantitymeasurement.repository.QuantityMeasurementRepository;
import com.app.quantitymeasurement.service.IQuantityMeasurementService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for quantity measurement operations.
 * Handles:
 * - Compare
 * - Convert
 * - Add
 * - Subtract
 * - Divide
 * - History retrieval
 * - Error logging
 */
@Service
@Transactional(readOnly = true)
@SuppressWarnings({"rawtypes", "unchecked"})
public class QuantityMeasurementServiceImpl
        implements IQuantityMeasurementService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    QuantityMeasurementServiceImpl.class
            );

    private final QuantityMeasurementRepository repository;

    public QuantityMeasurementServiceImpl(
            QuantityMeasurementRepository repository
    ) {
        this.repository = repository;
    }

    // =========================================
    // COMPARE
    // =========================================

    @Override
    @Transactional
    public QuantityMeasurementDTO compare(
            QuantityDTO dto1,
            QuantityDTO dto2
    ) {

        validateQuantityDTO(dto1);
        validateQuantityDTO(dto2);

        LOGGER.info("Comparing quantities: {} and {}", dto1, dto2);

        try {

            Quantity q1 = createQuantity(dto1);
            Quantity q2 = createQuantity(dto2);

            if (!q1.getUnit().getClass()
                    .equals(q2.getUnit().getClass())) {

                throw new QuantityMeasurementException(
                        "Different measurement types cannot be compared"
                );
            }

            boolean result = q1.equals(q2);

            QuantityMeasurementEntity entity =
                    QuantityMeasurementEntity.builder()
                            .operation("COMPARE")
                            .measurementType(dto1.getMeasurementType())
                            .inputValue1(dto1.getValue())
                            .inputUnit1(dto1.getUnit())
                            .inputValue2(dto2.getValue())
                            .inputUnit2(dto2.getUnit())
                            .resultValue(result ? 1.0 : 0.0)
                            .resultUnit(result
                                    ? "EQUAL"
                                    : "NOT_EQUAL")
                            .isError(false)
                            .build();

            repository.save(entity);

            return QuantityMeasurementDTO.builder()
                    .operation("COMPARE")
                    .measurementType(dto1.getMeasurementType())
                    .resultValue(result ? 1.0 : 0.0)
                    .resultUnit(result
                            ? "EQUAL"
                            : "NOT_EQUAL")
                    .isError(false)
                    .message("Comparison successful")
                    .build();

        } catch (Exception e) {

            LOGGER.error("Compare operation failed", e);

            return createErrorResponse(
                    "COMPARE",
                    dto1.getMeasurementType(),
                    e.getMessage()
            );
        }
    }

    // =========================================
    // CONVERT
    // =========================================

    @Override
    @Transactional
    public QuantityMeasurementDTO convert(
            QuantityDTO dto,
            String targetUnit
    ) {

        validateQuantityDTO(dto);
        validateTargetUnit(targetUnit);

        LOGGER.info(
                "Converting quantity {} to {}",
                dto,
                targetUnit
        );

        try {

            Quantity quantity = createQuantity(dto);

            IMeasurable target =
                    getUnit(
                            dto.getMeasurementType(),
                            targetUnit
                    );

            Quantity result = quantity.toConvert(target);

            QuantityMeasurementEntity entity =
                    QuantityMeasurementEntity.builder()
                            .operation("CONVERT")
                            .measurementType(dto.getMeasurementType())
                            .inputValue1(dto.getValue())
                            .inputUnit1(dto.getUnit())
                            .targetUnit(targetUnit)
                            .resultValue(result.getValue())
                            .resultUnit(result.getUnit().toString())
                            .isError(false)
                            .build();

            repository.save(entity);

            return QuantityMeasurementDTO.builder()
                    .operation("CONVERT")
                    .measurementType(dto.getMeasurementType())
                    .resultValue(result.getValue())
                    .resultUnit(result.getUnit().toString())
                    .isError(false)
                    .message("Conversion successful")
                    .build();

        } catch (Exception e) {

            LOGGER.error("Conversion failed", e);

            return createErrorResponse(
                    "CONVERT",
                    dto.getMeasurementType(),
                    e.getMessage()
            );
        }
    }

    // =========================================
    // ADD
    // =========================================

    @Override
    @Transactional
    public QuantityMeasurementDTO add(
            QuantityDTO dto1,
            QuantityDTO dto2
    ) {

        validateQuantityDTO(dto1);
        validateQuantityDTO(dto2);

        return add(dto1, dto2, dto1.getUnit());
    }

    @Override
    @Transactional
    public QuantityMeasurementDTO add(
            QuantityDTO dto1,
            QuantityDTO dto2,
            String targetUnit
    ) {

        validateQuantityDTO(dto1);
        validateQuantityDTO(dto2);
        validateTargetUnit(targetUnit);

        try {

            Quantity q1 = createQuantity(dto1);
            Quantity q2 = createQuantity(dto2);

            IMeasurable target =
                    getUnit(
                            dto1.getMeasurementType(),
                            targetUnit
                    );

            Quantity result = q1.add(q2, target);

            QuantityMeasurementEntity entity =
                    QuantityMeasurementEntity.builder()
                            .operation("ADD")
                            .measurementType(dto1.getMeasurementType())
                            .inputValue1(dto1.getValue())
                            .inputUnit1(dto1.getUnit())
                            .inputValue2(dto2.getValue())
                            .inputUnit2(dto2.getUnit())
                            .targetUnit(targetUnit)
                            .resultValue(result.getValue())
                            .resultUnit(result.getUnit().toString())
                            .isError(false)
                            .build();

            repository.save(entity);

            return QuantityMeasurementDTO.builder()
                    .operation("ADD")
                    .measurementType(dto1.getMeasurementType())
                    .resultValue(result.getValue())
                    .resultUnit(result.getUnit().toString())
                    .isError(false)
                    .message("Addition successful")
                    .build();

        } catch (Exception e) {

            LOGGER.error("Addition failed", e);

            return createErrorResponse(
                    "ADD",
                    dto1.getMeasurementType(),
                    e.getMessage()
            );
        }
    }

    // =========================================
    // SUBTRACT
    // =========================================

    @Override
    @Transactional
    public QuantityMeasurementDTO subtract(
            QuantityDTO dto1,
            QuantityDTO dto2
    ) {

        validateQuantityDTO(dto1);
        validateQuantityDTO(dto2);

        return subtract(dto1, dto2, dto1.getUnit());
    }

    @Override
    @Transactional
    public QuantityMeasurementDTO subtract(
            QuantityDTO dto1,
            QuantityDTO dto2,
            String targetUnit
    ) {

        validateQuantityDTO(dto1);
        validateQuantityDTO(dto2);
        validateTargetUnit(targetUnit);

        try {

            Quantity q1 = createQuantity(dto1);
            Quantity q2 = createQuantity(dto2);

            IMeasurable target =
                    getUnit(
                            dto1.getMeasurementType(),
                            targetUnit
                    );

            Quantity result = q1.subtract(q2, target);

            QuantityMeasurementEntity entity =
                    QuantityMeasurementEntity.builder()
                            .operation("SUBTRACT")
                            .measurementType(dto1.getMeasurementType())
                            .inputValue1(dto1.getValue())
                            .inputUnit1(dto1.getUnit())
                            .inputValue2(dto2.getValue())
                            .inputUnit2(dto2.getUnit())
                            .targetUnit(targetUnit)
                            .resultValue(result.getValue())
                            .resultUnit(result.getUnit().toString())
                            .isError(false)
                            .build();

            repository.save(entity);

            return QuantityMeasurementDTO.builder()
                    .operation("SUBTRACT")
                    .measurementType(dto1.getMeasurementType())
                    .resultValue(result.getValue())
                    .resultUnit(result.getUnit().toString())
                    .isError(false)
                    .message("Subtraction successful")
                    .build();

        } catch (Exception e) {

            LOGGER.error("Subtraction failed", e);

            return createErrorResponse(
                    "SUBTRACT",
                    dto1.getMeasurementType(),
                    e.getMessage()
            );
        }
    }

    // =========================================
    // DIVIDE
    // =========================================

    @Override
    @Transactional
    public QuantityMeasurementDTO divide(
            QuantityDTO dto1,
            QuantityDTO dto2
    ) {

        validateQuantityDTO(dto1);
        validateQuantityDTO(dto2);

        try {

            Quantity q1 = createQuantity(dto1);
            Quantity q2 = createQuantity(dto2);

            double result = q1.divide(q2);

            QuantityMeasurementEntity entity =
                    QuantityMeasurementEntity.builder()
                            .operation("DIVIDE")
                            .measurementType(dto1.getMeasurementType())
                            .inputValue1(dto1.getValue())
                            .inputUnit1(dto1.getUnit())
                            .inputValue2(dto2.getValue())
                            .inputUnit2(dto2.getUnit())
                            .resultValue(result)
                            .resultUnit("SCALAR")
                            .isError(false)
                            .build();

            repository.save(entity);

            return QuantityMeasurementDTO.builder()
                    .operation("DIVIDE")
                    .measurementType(dto1.getMeasurementType())
                    .resultValue(result)
                    .resultUnit("SCALAR")
                    .isError(false)
                    .message("Division successful")
                    .build();

        } catch (Exception e) {

            LOGGER.error("Division failed", e);

            return createErrorResponse(
                    "DIVIDE",
                    dto1.getMeasurementType(),
                    e.getMessage()
            );
        }
    }

    // =========================================
    // HISTORY METHODS
    // =========================================

    @Override
    public List<QuantityMeasurementDTO>
    getHistoryByOperation(String operation) {

        validateText(operation, "Operation");

        return repository
                .findByOperationOrderByCreatedAtDesc(
                        operation.toUpperCase()
                )
                .stream()
                .map(QuantityMeasurementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuantityMeasurementDTO>
    getHistoryByType(String measurementType) {

        validateText(measurementType, "Measurement type");

        return repository
                .findByMeasurementTypeOrderByCreatedAtDesc(
                        measurementType.toUpperCase()
                )
                .stream()
                .map(QuantityMeasurementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuantityMeasurementDTO> getErrorHistory() {

        return repository
                .findByIsErrorTrueOrderByCreatedAtDesc()
                .stream()
                .map(QuantityMeasurementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public long getCountByOperation(String operation) {

        validateText(operation, "Operation");

        return repository.countSuccessfulOperations(
                operation.toUpperCase()
        );
    }

    // =========================================
    // HELPER METHODS
    // =========================================

    private Quantity createQuantity(QuantityDTO dto) {

        IMeasurable unit =
                getUnit(
                        dto.getMeasurementType(),
                        dto.getUnit()
                );

        return new Quantity(dto.getValue(), unit);
    }

    private IMeasurable getUnit(
            String measurementType,
            String unitName
    ) {

        try {

            switch (measurementType.toUpperCase()) {

                case "LENGTH":
                    return LengthUnit.valueOf(
                            unitName.toUpperCase()
                    );

                case "WEIGHT":
                    return WeightUnit.valueOf(
                            unitName.toUpperCase()
                    );

                case "VOLUME":
                    return VolumeUnit.valueOf(
                            unitName.toUpperCase()
                    );

                case "TEMPERATURE":
                    return TemperatureUnit.valueOf(
                            unitName.toUpperCase()
                    );

                default:
                    throw new QuantityMeasurementException(
                            "Unknown measurement type: "
                                    + measurementType
                    );
            }

        } catch (IllegalArgumentException e) {

            throw new QuantityMeasurementException(
                    "Invalid unit: " + unitName
            );
        }
    }

    private void validateQuantityDTO(QuantityDTO dto) {

        if (dto == null) {

            throw new IllegalArgumentException(
                    "Quantity DTO cannot be null"
            );
        }
    }

    private void validateTargetUnit(String targetUnit) {

        validateText(targetUnit, "Target unit");
    }

    private void validateText(
            String value,
            String fieldName
    ) {

        if (value == null || value.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    fieldName + " cannot be null or empty"
            );
        }
    }

    // =========================================
    // ERROR RESPONSE
    // =========================================

    private QuantityMeasurementDTO createErrorResponse(
            String operation,
            String measurementType,
            String errorMessage
    ) {

        QuantityMeasurementEntity entity =
                QuantityMeasurementEntity.builder()
                        .operation(operation)
                        .measurementType(measurementType)
                        .inputValue1(0.0)
                        .inputUnit1("UNKNOWN")
                        .resultValue(0.0)
                        .resultUnit("ERROR")
                        .isError(true)
                        .errorMessage(
                                errorMessage != null
                                        ? errorMessage.substring(
                                        0,
                                        Math.min(
                                                errorMessage.length(),
                                                1000
                                        )
                                )
                                        : "Unknown error"
                        )
                        .build();

        repository.save(entity);

        return QuantityMeasurementDTO.builder()
                .operation(operation)
                .measurementType(measurementType)
                .isError(true)
                .errorMessage(errorMessage)
                .message(errorMessage)
                .build();
    }
}