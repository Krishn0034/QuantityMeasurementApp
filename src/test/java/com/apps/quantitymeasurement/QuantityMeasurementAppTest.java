package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    // --- FEET TESTS (UC1) ---
    @Test
    public void testFeetEquality_SameValue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(feet1, feet2);
    }

    @Test
    public void testFeetEquality_DifferentValue() {
        assertNotEquals(new QuantityMeasurementApp.Feet(1.0), new QuantityMeasurementApp.Feet(2.0));
    }

    // --- INCHES TESTS (UC2) ---
    @Test
    public void testInchesEquality_SameValue() {
        QuantityMeasurementApp.Inches inch1 = new QuantityMeasurementApp.Inches(1.0);
        QuantityMeasurementApp.Inches inch2 = new QuantityMeasurementApp.Inches(1.0);
        assertEquals(inch1, inch2);
    }

    @Test
    public void testInchesEquality_DifferentValue() {
        QuantityMeasurementApp.Inches inch1 = new QuantityMeasurementApp.Inches(1.0);
        QuantityMeasurementApp.Inches inch2 = new QuantityMeasurementApp.Inches(2.0);
        assertNotEquals(inch1, inch2);
    }

    @Test
    public void testInchesEquality_NullComparison() {
        assertNotEquals(null, new QuantityMeasurementApp.Inches(1.0));
    }

    @Test
    public void testInchesEquality_DifferentClass() {
        QuantityMeasurementApp.Inches inch = new QuantityMeasurementApp.Inches(1.0);
        QuantityMeasurementApp.Feet foot = new QuantityMeasurementApp.Feet(1.0);
        assertNotEquals(inch, foot);
    }

    @Test
    public void testInchesEquality_SameReference() {
        QuantityMeasurementApp.Inches inch = new QuantityMeasurementApp.Inches(1.0);
        assertEquals(inch, inch);
    }
}