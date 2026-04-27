import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testLengthUnit_ConversionLogic() {
        assertEquals(36.0, LengthUnit.YARDS.convertToBaseUnit(1.0), 1e-6);
        assertEquals(1.0, LengthUnit.FEET.convertFromBaseUnit(12.0), 1e-6);
    }

    @Test
    public void testRefactoredEquality() {
        QuantityMeasurementApp.Length yard = new QuantityMeasurementApp.Length(1.0, LengthUnit.YARDS);
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(3.0, LengthUnit.FEET);
        assertEquals(yard, feet);
    }

    @Test
    public void testRefactoredAddition() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(1.0, LengthUnit.FEET);
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(12.0, LengthUnit.INCHES);
        assertEquals(new QuantityMeasurementApp.Length(2.0, LengthUnit.FEET), feet.add(inches));
    }
}