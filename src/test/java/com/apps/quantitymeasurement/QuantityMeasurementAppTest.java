package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    // --- UC5: Conversion Tests ---
    @Test
    public void testConversion_FeetToInches() {
        double result = QuantityMeasurementApp.convert(1.0, QuantityMeasurementApp.LengthUnit.FEET, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(12.0, result, 1e-6);
    }

    @Test
    public void testConversion_InvalidValue_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            QuantityMeasurementApp.convert(Double.NaN, QuantityMeasurementApp.LengthUnit.FEET, QuantityMeasurementApp.LengthUnit.INCHES);
        });
    }

    // --- UC6: Basic Addition (Default Unit) ---
    @Test
    public void testAddition_FeetPlusInches_ReturnsFeet() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);
        // Result defaults to 'feet' (2.0)
        assertEquals(new QuantityMeasurementApp.Length(2.0, QuantityMeasurementApp.LengthUnit.FEET), feet.add(inches));
    }

    // --- UC7: Overloaded Addition (Explicit Target Unit) ---
    @Test
    public void testAddition_ExplicitTargetUnit_Yards() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);

        // 1 ft + 12 in = 2 ft. Target is Yards. 2/3 = 0.666...
        QuantityMeasurementApp.Length result = feet.add(inches, QuantityMeasurementApp.LengthUnit.YARDS);

        // Using math expression to match internal precision
        QuantityMeasurementApp.Length expected = new QuantityMeasurementApp.Length(2.0/3.0, QuantityMeasurementApp.LengthUnit.YARDS);
        assertEquals(expected, result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Inches() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);

        // 1 ft + 12 in = 24 inches
        QuantityMeasurementApp.Length result = feet.add(inches, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(new QuantityMeasurementApp.Length(24.0, QuantityMeasurementApp.LengthUnit.INCHES), result);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Centimeters() {
        QuantityMeasurementApp.Length inch1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);
        QuantityMeasurementApp.Length inch2 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);

        // 2 inches = 5.08 cm (based on factor 0.393701)
        QuantityMeasurementApp.Length result = inch1.add(inch2, QuantityMeasurementApp.LengthUnit.CENTIMETERS);

        QuantityMeasurementApp.Length expected = new QuantityMeasurementApp.Length(2.0 / 0.393701, QuantityMeasurementApp.LengthUnit.CENTIMETERS);
        assertEquals(expected, result);
    }

    @Test
    public void testAddition_Commutativity_WithTargetUnit() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length yards = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.YARDS);

        // A + B should equal B + A regardless of target unit
        assertEquals(feet.add(yards, QuantityMeasurementApp.LengthUnit.INCHES),
                yards.add(feet, QuantityMeasurementApp.LengthUnit.INCHES));
    }

    @Test
    public void testAddition_WithZero_TargetUnitYards() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(3.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length zero = new QuantityMeasurementApp.Length(0.0, QuantityMeasurementApp.LengthUnit.INCHES);

        // 3 feet + 0 = 1 yard
        assertEquals(new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.YARDS),
                feet.add(zero, QuantityMeasurementApp.LengthUnit.YARDS));
    }

    @Test
    public void testAddition_NullTargetUnit_ThrowsException() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);

        assertThrows(IllegalArgumentException.class, () -> feet.add(inches, null));
    }
}