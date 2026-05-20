package com.app.quantitymeasurement.exception;

public class QuantityMeasurementException
        extends RuntimeException {

    private static final long serialVersionUID = 1L;

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public QuantityMeasurementException(
            String message
    ) {

        super(message);
    }

    // =========================================
    // CONSTRUCTOR WITH CAUSE
    // =========================================

    public QuantityMeasurementException(
            String message,
            Throwable cause
    ) {

        super(message, cause);
    }
}