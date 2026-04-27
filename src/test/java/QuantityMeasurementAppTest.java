package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testLength() {
        // Use LengthUnit directly, NOT QuantityMeasurementApp.LengthUnit
        Object LengthUnit;
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, LengthUnit.FEET);
        assertNotNull(feet);
    }

    @Test
    public void testWeightEquality_KilogramsToGrams() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight grams = new QuantityWeight(1000.0, WeightUnit.GRAM);
        assertEquals(kg, grams);
    }

    @Test
    public void testWeightConversion_PoundToKilogram() {
        QuantityWeight pound = new QuantityWeight(1.0, WeightUnit.POUND);
        QuantityWeight result = pound.convertTo(WeightUnit.KILOGRAM);
        // 1 lb ≈ 0.453592 kg
        assertEquals(new QuantityWeight(0.453592, WeightUnit.KILOGRAM), result);
    }

    @Test
    public void testWeightAddition_MixedUnits() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight gram = new QuantityWeight(500.0, WeightUnit.GRAM);
        // 1kg + 0.5kg = 1.5kg
        QuantityWeight result = kg.add(gram, WeightUnit.KILOGRAM);
        assertEquals(new QuantityWeight(1.5, WeightUnit.KILOGRAM), result);
    }

    @Test
    public void testWeightIncompatibilityWithLength() {
        QuantityWeight kg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        Object LengthUnit = new Object();
        QuantityMeasurementApp.Length feet;
        feet = new QuantityMeasurementApp.Length(1.0, LengthUnit.FEET);
        // Weight class != Length class, so they are not equal
        assertNotEquals(kg, feet);
    }
}