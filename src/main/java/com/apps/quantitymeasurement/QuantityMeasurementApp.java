package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true; // Step 5: Reference Check
            if (obj == null || getClass() != obj.getClass()) return false; // Step 5: Null & Type Check
            Feet feet = (Feet) obj;
            return Double.compare(feet.value, value) == 0; // Step 5: Double comparison
        }
    }
}