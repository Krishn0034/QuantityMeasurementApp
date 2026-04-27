package com.apps.quantitymeasurement;

import java.util.Objects;

public class QuantityMeasurementApp {

    public enum LengthUnit {
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),
        CENTIMETERS(0.393701);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    public static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            validate(value, unit);
            this.value = value;
            this.unit = unit;
        }

        private void validate(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Value must be a finite number");
            }
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
        }

        private double convertToBaseUnit() {
            return value * unit.getConversionFactor();
        }

        public Length add(Length that) {
            if (that == null) {
                throw new IllegalArgumentException("Operand cannot be null");
            }
            double sumInBaseUnit = this.convertToBaseUnit() + that.convertToBaseUnit();
            double finalValue = sumInBaseUnit / this.unit.getConversionFactor();
            return new Length(finalValue, this.unit);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Length that = (Length) obj;
            return Math.abs(that.convertToBaseUnit() - this.convertToBaseUnit()) < 1e-3;
        }

        @Override
        public int hashCode() {
            return Objects.hash(convertToBaseUnit());
        }

        @Override
        public String toString() {
            return String.format("%.2f %s", value, unit);
        }
    }

    public static void main(String[] args) {
        System.out.println("UC6: Length Addition API Active.");
    }
}