package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    // Test for Equality (UC1 - Main Flow)
    @Test
    public void testFeetEquality_WhenGivenSameValue_ShouldReturnTrue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(feet1, feet2);
    }

    // Test for Inequality
    @Test
    public void testFeetEquality_WhenGivenDifferentValue_ShouldReturnFalse() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(2.0);
        assertNotEquals(feet1, feet2);
    }

    // Test for Null Comparison (Ensures no NullPointerException)
    @Test
    public void testFeetEquality_WhenComparedWithNull_ShouldReturnFalse() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        assertNotEquals(null, feet1);
    }

    // Test for Type Safety (Comparing Feet with a String)
    @Test
    public void testFeetEquality_WhenComparedWithDifferentType_ShouldReturnFalse() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        String notAFoot = "1.0";
        assertNotEquals(feet1, notAFoot);
    }

    // Test for Same Reference (Reflexive property)
    @Test
    public void testFeetEquality_WhenComparedWithSameReference_ShouldReturnTrue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(feet1, feet1);
    }
}