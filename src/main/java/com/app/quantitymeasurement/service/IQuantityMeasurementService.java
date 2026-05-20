package com.app.quantitymeasurement.service;

import com.app.quantitymeasurement.dto.QuantityDTO;
import com.app.quantitymeasurement.dto.QuantityMeasurementDTO;

import java.util.List;

public interface IQuantityMeasurementService {

    // Compare two quantities
    QuantityMeasurementDTO compare(
            QuantityDTO sourceQuantity,
            QuantityDTO targetQuantity
    );

    // Convert quantity into target unit
    QuantityMeasurementDTO convert(
            QuantityDTO sourceQuantity,
            String targetUnit
    );

    // Add quantities
    QuantityMeasurementDTO add(
            QuantityDTO quantity1,
            QuantityDTO quantity2
    );

    // Add quantities with target unit conversion
    QuantityMeasurementDTO add(
            QuantityDTO quantity1,
            QuantityDTO quantity2,
            String targetUnit
    );

    // Subtract quantities
    QuantityMeasurementDTO subtract(
            QuantityDTO quantity1,
            QuantityDTO quantity2
    );

    // Subtract quantities with target unit conversion
    QuantityMeasurementDTO subtract(
            QuantityDTO quantity1,
            QuantityDTO quantity2,
            String targetUnit
    );

    // Divide quantities
    QuantityMeasurementDTO divide(
            QuantityDTO quantity1,
            QuantityDTO quantity2
    );

    // Fetch history by operation
    List<QuantityMeasurementDTO> getHistoryByOperation(
            String operation
    );

    // Fetch history by measurement type
    List<QuantityMeasurementDTO> getHistoryByType(
            String measurementType
    );

    // Fetch all error history
    List<QuantityMeasurementDTO> getErrorHistory();

    // Count successful operations
    long getCountByOperation(
            String operation
    );
}