package com.app.quantitymeasurement.enums;

public interface IMeasurable {

    // Conversion factor relative to base unit
    double getConversionFactor();

    // Convert to base unit
    double convertToBaseUnit(double value);

    // Convert from base unit
    double convertFromBaseUnit(double value);

    // Measurement category
    String getMeasurementType();

    // Validate arithmetic operation support
    default void validateOperationSupport(
            String operation
    ) {

        if (!supportsArithmetic()) {

            throw new UnsupportedOperationException(
                    operation + " operation not supported"
            );
        }
    }

    // Whether arithmetic operations are supported
    default boolean supportsArithmetic() {
        return true;
    }
}