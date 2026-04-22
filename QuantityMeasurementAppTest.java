package QuantityMeasurementApp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    private static final double EPS = 1e-6;

    @Test
    void testAdd_ToFeet() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(12.0, QuantityMeasurementApp.LengthUnit.INCH),
                        QuantityMeasurementApp.LengthUnit.FEET);

        assertEquals(2.0, r.getValue(), EPS);
    }

    @Test
    void testAdd_ToInches() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(12.0, QuantityMeasurementApp.LengthUnit.INCH),
                        QuantityMeasurementApp.LengthUnit.INCH);

        assertEquals(24.0, r.getValue(), EPS);
    }

    @Test
    void testAdd_ToYards() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(12.0, QuantityMeasurementApp.LengthUnit.INCH),
                        QuantityMeasurementApp.LengthUnit.YARD);

        assertEquals(0.666666, r.getValue(), 1e-3);
    }

    @Test
    void testAdd_YardAndFeet_ToYard() {
        var r = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.YARD)
                .add(new QuantityMeasurementApp.QuantityLength(3.0, QuantityMeasurementApp.LengthUnit.FEET),
                        QuantityMeasurementApp.LengthUnit.YARD);

        assertEquals(2.0, r.getValue(), EPS);
    }

    @Test
    void testAdd_CmAndInch_ToCm() {
        var r = new QuantityMeasurementApp.QuantityLength(2.54, QuantityMeasurementApp.LengthUnit.CM)
                .add(new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.INCH),
                        QuantityMeasurementApp.LengthUnit.CM);

        assertEquals(5.08, r.getValue(), 1e-2);
    }

    @Test
    void testAdd_WithZero() {
        var r = new QuantityMeasurementApp.QuantityLength(5.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(0.0, QuantityMeasurementApp.LengthUnit.INCH),
                        QuantityMeasurementApp.LengthUnit.YARD);

        assertEquals(1.6666, r.getValue(), 1e-3);
    }

    @Test
    void testAdd_Negative() {
        var r = new QuantityMeasurementApp.QuantityLength(5.0, QuantityMeasurementApp.LengthUnit.FEET)
                .add(new QuantityMeasurementApp.QuantityLength(-2.0, QuantityMeasurementApp.LengthUnit.FEET),
                        QuantityMeasurementApp.LengthUnit.INCH);

        assertEquals(36.0, r.getValue(), EPS);
    }

    @Test
    void testAdd_Commutativity() {
        var a = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        var b = new QuantityMeasurementApp.QuantityLength(12.0, QuantityMeasurementApp.LengthUnit.INCH);

        var r1 = a.add(b, QuantityMeasurementApp.LengthUnit.YARD);
        var r2 = b.add(a, QuantityMeasurementApp.LengthUnit.YARD);

        assertEquals(r1.getValue(), r2.getValue(), EPS);
    }

    @Test
    void testAdd_NullTarget() {
        var a = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        var b = new QuantityMeasurementApp.QuantityLength(1.0, QuantityMeasurementApp.LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class, () -> a.add(b, null));
    }
}