package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    public enum LengthUnit {
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),         // 1 Yard = 3 Feet = 36 Inches
        CENTIMETERS(0.393701); // 1 Cm = 0.393701 Inches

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
            this.value = value;
            this.unit = unit;
        }

        private double convertToBaseUnit() {
            return value * unit.getConversionFactor();
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Length that = (Length) obj;

            // Using a small epsilon for floating point comparison due to CM decimals
            return Math.abs(that.convertToBaseUnit() - this.convertToBaseUnit()) < 0.00001;
        }
    }

    public static void main(String[] args) {
        System.out.println("UC4 Extended Unit Support Loaded.");
    }
}