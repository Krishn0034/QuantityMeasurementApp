package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testAddition_SameUnit_FeetPlusFeet() {
        QuantityMeasurementApp.Length length1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length length2 = new QuantityMeasurementApp.Length(2.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length expected = new QuantityMeasurementApp.Length(3.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertEquals(expected, length1.add(length2));
    }

    @Test
    public void testAddition_SameUnit_InchPlusInch() {
        QuantityMeasurementApp.Length length1 = new QuantityMeasurementApp.Length(6.0, QuantityMeasurementApp.LengthUnit.INCHES);
        QuantityMeasurementApp.Length length2 = new QuantityMeasurementApp.Length(6.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES), length1.add(length2));
    }

    @Test
    public void testAddition_CrossUnit_FeetPlusInches() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(new QuantityMeasurementApp.Length(2.0, QuantityMeasurementApp.LengthUnit.FEET), feet.add(inches));
    }

    @Test
    public void testAddition_CrossUnit_InchesPlusFeet() {
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertEquals(new QuantityMeasurementApp.Length(24.0, QuantityMeasurementApp.LengthUnit.INCHES), inches.add(feet));
    }

    @Test
    public void testAddition_CrossUnit_CentimeterPlusInch() {
        QuantityMeasurementApp.Length cm = new QuantityMeasurementApp.Length(2.54, QuantityMeasurementApp.LengthUnit.CENTIMETERS);
        QuantityMeasurementApp.Length inch = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);
        // Result should be approximately 5.08 cm
        QuantityMeasurementApp.Length expected = new QuantityMeasurementApp.Length(5.08, QuantityMeasurementApp.LengthUnit.CENTIMETERS);
        assertEquals(expected, cm.add(inch));
    }

    @Test
    public void testAddition_WithZeroValue() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(5.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length zero = new QuantityMeasurementApp.Length(0.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(feet, feet.add(zero));
    }

    @Test
    public void testAddition_NegativeValues() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(5.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length negative = new QuantityMeasurementApp.Length(-2.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertEquals(new QuantityMeasurementApp.Length(3.0, QuantityMeasurementApp.LengthUnit.FEET), feet.add(negative));
    }

    @Test
    public void testAddition_NullOperand_ThrowsException() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertThrows(IllegalArgumentException.class, () -> feet.add(null));
    }
}