package com.app.quantitymeasurement.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;

import org.springframework.validation.FieldError;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    GlobalExceptionHandler.class
            );

    // =========================================
    // QUANTITY MEASUREMENT EXCEPTION
    // =========================================

    @ExceptionHandler(QuantityMeasurementException.class)
    public ResponseEntity<Map<String, Object>>
    handleQuantityException(

            QuantityMeasurementException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("QuantityMeasurementException", ex);

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Quantity Measurement Error",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    // =========================================
    // ILLEGAL ARGUMENT
    // =========================================

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>>
    handleIllegalArgument(

            IllegalArgumentException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("IllegalArgumentException", ex);

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Invalid Input",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    // =========================================
    // UNSUPPORTED OPERATION
    // =========================================

    @ExceptionHandler(UnsupportedOperationException.class)
    public ResponseEntity<Map<String, Object>>
    handleUnsupportedOperation(

            UnsupportedOperationException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("UnsupportedOperationException", ex);

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Operation Not Supported",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    // =========================================
    // VALIDATION ERROR
    // =========================================

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>>
    handleValidation(

            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("Validation Exception", ex);

        Map<String, String> fieldErrors =
                new HashMap<>();

        for (FieldError error :
                ex.getBindingResult().getFieldErrors()) {

            fieldErrors.put(
                    error.getField(),
                    error.getDefaultMessage()
            );
        }

        String errors =
                ex.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(error ->
                                error.getField()
                                        + ": "
                                        + error.getDefaultMessage()
                        )
                        .collect(Collectors.joining(", "));

        Map<String, Object> body =
                new LinkedHashMap<>();

        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("error", "Validation Failed");
        body.put("message", errors);
        body.put("fieldErrors", fieldErrors);
        body.put("path", request.getRequestURI());

        return ResponseEntity.badRequest()
                .body(body);
    }

    // =========================================
    // CONSTRAINT VIOLATION
    // =========================================

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>>
    handleConstraintViolation(

            ConstraintViolationException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("ConstraintViolationException", ex);

        String errors =
                ex.getConstraintViolations()
                        .stream()
                        .map(violation ->
                                violation.getPropertyPath()
                                        + ": "
                                        + violation.getMessage()
                        )
                        .collect(Collectors.joining(", "));

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Constraint Violation",
                errors,
                request.getRequestURI()
        );
    }

    // =========================================
    // INVALID JSON
    // =========================================

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>>
    handleHttpMessageNotReadable(

            HttpMessageNotReadableException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("Malformed JSON Request", ex);

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Malformed JSON Request",
                "Request body contains invalid JSON",
                request.getRequestURI()
        );
    }

    // =========================================
    // TYPE MISMATCH
    // =========================================

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>>
    handleMethodArgumentTypeMismatch(

            MethodArgumentTypeMismatchException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("MethodArgumentTypeMismatchException", ex);

        String message =
                String.format(
                        "Parameter '%s' should be of type %s",
                        ex.getName(),
                        ex.getRequiredType() != null
                                ? ex.getRequiredType().getSimpleName()
                                : "Unknown"
                );

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Type Mismatch",
                message,
                request.getRequestURI()
        );
    }

    // =========================================
    // ARITHMETIC EXCEPTION
    // =========================================

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<Map<String, Object>>
    handleArithmetic(

            ArithmeticException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("ArithmeticException", ex);

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Arithmetic Error",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    // =========================================
    // DATABASE EXCEPTION
    // =========================================

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<Map<String, Object>>
    handleDatabaseException(

            DatabaseException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("DatabaseException", ex);

        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Database Error",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    // =========================================
    // NULL POINTER
    // =========================================

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<Map<String, Object>>
    handleNullPointer(

            NullPointerException ex,
            HttpServletRequest request
    ) {

        LOGGER.error("NullPointerException", ex);

        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Null Value Encountered",
                "A required value was null",
                request.getRequestURI()
        );
    }

    // =========================================
    // GLOBAL EXCEPTION
    // =========================================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>>
    handleGlobalException(

            Exception ex,
            HttpServletRequest request
    ) {

        LOGGER.error("Unhandled Exception", ex);

        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                "An unexpected error occurred",
                request.getRequestURI()
        );
    }

    // =========================================
    // COMMON ERROR RESPONSE BUILDER
    // =========================================

    private ResponseEntity<Map<String, Object>>
    buildErrorResponse(

            HttpStatus status,
            String error,
            String message,
            String path
    ) {

        Map<String, Object> body =
                new LinkedHashMap<>();

        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", error);
        body.put("message", message);
        body.put("path", path);

        return ResponseEntity.status(status)
                .body(body);
    }
}