package com.apps.quantitymeasurement;

import java.util.Objects;

public class QuantityMeasurementApp {

    public enum LengthUnit {
        FEET(12.0), INCHES(1.0), YARDS(36.0), CENTIMETERS(0.393701);

        private final double conversionFactor;
        LengthUnit(double conversionFactor) { this.conversionFactor = conversionFactor; }
        public double getConversionFactor() { return conversionFactor; }
    }

    public static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid value");
            if (unit == null) throw new IllegalArgumentException("Unit cannot be null");
            this.value = value;
            this.unit = unit;
        }

        private double convertToBaseUnit() {
            return value * unit.getConversionFactor();
        }

        /**
         * UC6: Addition defaulting to the first operand's unit.
         */
        public Length add(Length that) {
            return add(that, this.unit);
        }

        /**
         * UC7: Overloaded addition with explicit target unit specification.
         */
        public Length add(Length that, LengthUnit targetUnit) {
            if (that == null) throw new IllegalArgumentException("Operand cannot be null");
            if (targetUnit == null) throw new IllegalArgumentException("Target unit cannot be null");

            double sumInBaseUnit = this.convertToBaseUnit() + that.convertToBaseUnit();
            double finalValue = sumInBaseUnit / targetUnit.getConversionFactor();

            return new Length(finalValue, targetUnit);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Length that = (Length) obj;
            // Using 1e-3 epsilon to handle cross-unit conversion precision
            return Math.abs(that.convertToBaseUnit() - this.convertToBaseUnit()) < 1e-3;
        }

        @Override
        public int hashCode() { return Objects.hash(convertToBaseUnit()); }

        @Override
        public String toString() { return String.format("%.2f %s", value, unit); }
    }
}