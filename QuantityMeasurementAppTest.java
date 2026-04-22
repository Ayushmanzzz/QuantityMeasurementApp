package QuantityMeasurementApp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    void testEquality_SameValue() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(1.0);

        assertTrue(f1.equals(f2), "1.0 ft should equal 1.0 ft");
    }

    @Test
    void testEquality_DifferentValue() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(2.0);

        assertFalse(f1.equals(f2), "1.0 ft should not equal 2.0 ft");
    }

    @Test
    void testEquality_NullComparison() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);

        assertFalse(f1.equals(null), "Value should not be equal to null");
    }

    @Test
    void testEquality_NonNumericInput() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        String str = "not a number";

        assertFalse(f1.equals(str), "Value should not equal non-numeric input");
    }

    @Test
    void testEquality_SameReference() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);

        assertTrue(f1.equals(f1), "Object should equal itself");
    }

    @Test
    void testEquality_NegativeValue() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(-1.0);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(-1.0);

        assertTrue(f1.equals(f2), "-1.0 ft should equal -1.0 ft");
    }

    @Test
    void testEquality_PositiveAndNegativeValue() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(-1.0);

        assertFalse(f1.equals(f2), "1.0 ft should not equal -1.0 ft");
    }

    @Test
    void testEquality_ZeroValue() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(0.0);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(0.0);

        assertTrue(f1.equals(f2), "0.0 ft should equal 0.0 ft");
    }

    @Test
    void testEquality_DifferentPrecision() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.000);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(1.0);

        assertTrue(f1.equals(f2), "1.000 ft should equal 1.0 ft");
    }
}