package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testFeetToFeetEquality_SameValue() {
        QuantityMeasurementApp.Length feet1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length feet2 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertEquals(feet1, feet2);
    }

    @Test
    public void testInchToInchEquality_SameValue() {
        QuantityMeasurementApp.Length inch1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);
        QuantityMeasurementApp.Length inch2 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(inch1, inch2);
    }

    @Test
    public void testFeetToInchEquality_EquivalentValue() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length inch = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(feet, inch);
    }

    @Test
    public void testInchToFeetEquality_EquivalentValue() {
        QuantityMeasurementApp.Length inch = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertEquals(inch, feet);
    }

    @Test
    public void testEquality_DifferentValue() {
        QuantityMeasurementApp.Length feet1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length feet2 = new QuantityMeasurementApp.Length(2.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertNotEquals(feet1, feet2);
    }

    @Test
    public void testEquality_NullComparison() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertNotEquals(null, feet);
    }

    @Test
    public void testEquality_SameReference() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertEquals(feet, feet);
    }
}