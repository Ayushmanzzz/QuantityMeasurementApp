package QuantityMeasurementApp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    private static final double EPS = 1e-6;

    @Test
    void testFeetToInches() {
        var q = new QuantityMeasurementApp.QuantityLength(1.0, LengthUnit.FEET);
        assertEquals(12.0, q.convertTo(LengthUnit.INCH).getValue(), EPS);
    }

    @Test
    void testEquality() {
        var a = new QuantityMeasurementApp.QuantityLength(1.0, LengthUnit.FEET);
        var b = new QuantityMeasurementApp.QuantityLength(12.0, LengthUnit.INCH);
        assertTrue(a.equals(b));
    }

    @Test
    void testAdd_DefaultUnit() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(12.0, LengthUnit.INCH));

        assertEquals(2.0, r.getValue(), EPS);
    }

    @Test
    void testAdd_TargetUnit_Yard() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(12.0, LengthUnit.INCH),
                        LengthUnit.YARD);

        assertEquals(0.6666, r.getValue(), 1e-3);
    }

    @Test
    void testCmToInch() {
        var q = new QuantityMeasurementApp.QuantityLength(2.54, LengthUnit.CM);
        assertEquals(1.0, q.convertTo(LengthUnit.INCH).getValue(), EPS);
    }

    @Test
    void testNullUnit() {
        assertThrows(IllegalArgumentException.class, () ->
                new QuantityMeasurementApp.QuantityLength(1.0, null));
    }

    @Test
    void testInvalidValue() {
        assertThrows(IllegalArgumentException.class, () ->
                new QuantityMeasurementApp.QuantityLength(Double.NaN, LengthUnit.FEET));
    }
}