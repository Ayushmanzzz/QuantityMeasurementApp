package QuantityMeasurementApp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    private static final double EPS = 1e-6;

    @Test
    void testFeetPlusFeet() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(2.0, QuantityMeasurementApp.LengthUnit.FEET));

        assertEquals(3.0,
                r.convertTo(QuantityMeasurementApp.LengthUnit.FEET).getValue(),
                EPS);
    }

    @Test
    void testFeetPlusInches() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(12.0, QuantityMeasurementApp.LengthUnit.INCH));

        assertEquals(2.0,
                r.convertTo(QuantityMeasurementApp.LengthUnit.FEET).getValue(),
                EPS);
    }

    @Test
    void testInchPlusFeet() {
        var r = new QuantityMeasurementApp.QuantityLength(12.0, QuantityMeasurementApp.LengthUnit.INCH)
                .add(new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET));

        assertEquals(24.0,
                r.convertTo(QuantityMeasurementApp.LengthUnit.INCH).getValue(),
                EPS);
    }

    @Test
    void testYardPlusFeet() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.YARD)
                .add(new QuantityMeasurementApp.QuantityLength(3.0, QuantityMeasurementApp.LengthUnit.FEET));

        assertEquals(2.0,
                r.convertTo(QuantityMeasurementApp.LengthUnit.YARD).getValue(),
                EPS);
    }

    @Test
    void testCmPlusInch() {
        var r = new QuantityMeasurementApp.QuantityLength(2.54, QuantityMeasurementApp.LengthUnit.CM)
                .add(new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.INCH));

        assertEquals(5.08,
                r.convertTo(QuantityMeasurementApp.LengthUnit.CM).getValue(),
                EPS);
    }

    @Test
    void testZero() {
        var r = new QuantityMeasurementApp.QuantityLength(5.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(0.0, QuantityMeasurementApp.LengthUnit.INCH));

        assertEquals(5.0,
                r.convertTo(QuantityMeasurementApp.LengthUnit.FEET).getValue(),
                EPS);
    }

    @Test
    void testNegative() {
        var r = new QuantityMeasurementApp.QuantityLength(5.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(-2.0, QuantityMeasurementApp.LengthUnit.FEET));

        assertEquals(3.0,
                r.convertTo(QuantityMeasurementApp.LengthUnit.FEET).getValue(),
                EPS);
    }

    @Test
    void testNull() {
        var q = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertThrows(IllegalArgumentException.class, () -> q.add(null));
    }
}