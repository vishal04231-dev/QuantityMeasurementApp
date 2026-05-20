package com.app.quantitymeasurement.exception;

import org.springframework.http.HttpStatus;

public class DatabaseException
        extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final HttpStatus status;

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public DatabaseException(
            String message
    ) {

        super(message);
        this.status =
                HttpStatus.INTERNAL_SERVER_ERROR;
    }

    // =========================================
    // CONSTRUCTOR WITH CAUSE
    // =========================================

    public DatabaseException(
            String message,
            Throwable cause
    ) {

        super(message, cause);
        this.status =
                HttpStatus.INTERNAL_SERVER_ERROR;
    }

    // =========================================
    // CONSTRUCTOR WITH STATUS
    // =========================================

    public DatabaseException(
            String message,
            HttpStatus status
    ) {

        super(message);
        this.status = status;
    }

    // =========================================
    // GETTER
    // =========================================

    public HttpStatus getStatus() {

        return status;
    }
}