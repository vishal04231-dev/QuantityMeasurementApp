package com.app.quantitymeasurement.model;

import com.app.quantitymeasurement.enums.IMeasurable;

import java.util.Objects;
import java.util.function.DoubleBinaryOperator;

public class Quantity<U extends IMeasurable> {

    private static final double EPSILON = 1e-6;

    private final double value;

    private final U unit;

    public Quantity(double value, U unit) {

        if (unit == null) {
            throw new IllegalArgumentException(
                    "Unit cannot be null"
            );
        }

        if (Double.isNaN(value)) {
            throw new IllegalArgumentException(
                    "Invalid numeric value"
            );
        }

        this.value = value;
        this.unit = unit;
    }

    @SuppressWarnings("unchecked")
    public Quantity<U> toConvert(
            IMeasurable targetUnit
    ) {

        if (targetUnit == null) {
            throw new IllegalArgumentException(
                    "Target unit cannot be null"
            );
        }

        double baseValue =
                unit.convertToBaseUnit(value);

        double converted =
                targetUnit.convertFromBaseUnit(baseValue);

        return new Quantity<>(
                converted,
                (U) targetUnit
        );
    }

    private enum ArithmeticOperation {

        ADD((a, b) -> a + b),

        SUBTRACT((a, b) -> a - b),

        DIVIDE((a, b) -> {

            if (Math.abs(b) < EPSILON) {
                throw new ArithmeticException(
                        "Division by zero"
                );
            }

            return a / b;
        });

        private final DoubleBinaryOperator operator;

        ArithmeticOperation(
                DoubleBinaryOperator operator
        ) {
            this.operator = operator;
        }

        double apply(double a, double b) {
            return operator.applyAsDouble(a, b);
        }
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
    }

    private void validate(
            Quantity<?> other,
            IMeasurable target,
            boolean requireTarget
    ) {

        if (other == null) {
            throw new IllegalArgumentException(
                    "Quantity cannot be null"
            );
        }

        if (requireTarget && target == null) {
            throw new IllegalArgumentException(
                    "Target unit cannot be null"
            );
        }

        if (!this.unit.getClass()
                .equals(other.unit.getClass())) {

            throw new IllegalArgumentException(
                    "Different measurement types"
            );
        }
    }

    private double base(
            U unit,
            double value
    ) {
        return unit.convertToBaseUnit(value);
    }

    private double operate(
            Quantity<U> other,
            ArithmeticOperation operation
    ) {

        double first =
                base(this.unit, this.value);

        double second =
                base(other.unit, other.value);

        return operation.apply(first, second);
    }

    @SuppressWarnings("unchecked")
    public Quantity<U> add(
            Quantity<?> other
    ) {
        return add(other, this.unit);
    }

    @SuppressWarnings("unchecked")
    public Quantity<U> add(
            Quantity<?> other,
            IMeasurable targetUnit
    ) {

        this.unit.validateOperationSupport("ADD");

        validate(other, targetUnit, true);

        Quantity<U> typedOther =
                (Quantity<U>) other;

        double resultBase =
                operate(typedOther,
                        ArithmeticOperation.ADD);

        double converted =
                targetUnit.convertFromBaseUnit(resultBase);

        return new Quantity<>(
                converted,
                (U) targetUnit
        );
    }

    @SuppressWarnings("unchecked")
    public Quantity<U> subtract(
            Quantity<?> other
    ) {
        return subtract(other, this.unit);
    }

    @SuppressWarnings("unchecked")
    public Quantity<U> subtract(
            Quantity<?> other,
            IMeasurable targetUnit
    ) {

        this.unit.validateOperationSupport("SUBTRACT");

        validate(other, targetUnit, true);

        Quantity<U> typedOther =
                (Quantity<U>) other;

        double resultBase =
                operate(typedOther,
                        ArithmeticOperation.SUBTRACT);

        double converted =
                targetUnit.convertFromBaseUnit(resultBase);

        return new Quantity<>(
                converted,
                (U) targetUnit
        );
    }

    @SuppressWarnings("unchecked")
    public double divide(
            Quantity<?> other
    ) {

        this.unit.validateOperationSupport("DIVIDE");

        validate(other, null, false);

        Quantity<U> typedOther =
                (Quantity<U>) other;

        return operate(
                typedOther,
                ArithmeticOperation.DIVIDE
        );
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null ||
                getClass() != obj.getClass()) {

            return false;
        }

        Quantity<?> other =
                (Quantity<?>) obj;

        if (!this.unit.getClass()
                .equals(other.unit.getClass())) {

            return false;
        }

        double first =
                this.unit.convertToBaseUnit(this.value);

        double second =
                other.unit.convertToBaseUnit(other.value);

        return Math.abs(first - second) < EPSILON;
    }

    @Override
    public int hashCode() {

        double base =
                unit.convertToBaseUnit(value);

        return Objects.hash(
                Math.round(base / EPSILON)
        );
    }

    @Override
    public String toString() {

        return "Quantity{" +
                "value=" + value +
                ", unit=" + unit +
                '}';
    }
}