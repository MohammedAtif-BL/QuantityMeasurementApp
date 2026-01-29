/**
 * Test class for QuantityMeasurementApp - Feet, Inches, Yards, Centimeters
 * measurement equality validation.
 *
 * This test class validates the equals() method implementation for the Feet class
 * to ensure proper equality comparison between Feet objects based on their values.
 * In a similar manner tests are created for Inches, Yards, Centimeters and other
 * measurement units. Also included are cross-unit comparison tests to validate
 * equality between different measurement units (e.g., Feet vs Inches).
 *
 * Unit Testing Best Practices
 *    - One assertion per test (ideally)
 *    - Descriptive test names following given-when-then pattern
 *    - Clear failure messages for debugging
 *
 * Key Concepts Tested:
 *
 * 1. Equality Contract (equals() method)
 *    - Reflexive: a.equals(a) must return true
 *    - Symmetric: if a.equals(b) then b.equals(a)
 *    - Transitive: if a.equals(b) and b.equals(c) then a.equals(c)
 *    - Consistent: multiple calls return the same result
 *    - Null handling: a.equals(null) must return false
 *
 * 2. Type Safety
 *    - Objects should only be equal to objects of the same type
 *    - Prevents ClassCastException and logic errors
 *
 * 3. Value-Based Equality
 *    - Two objects with same values should be considered equal
 *    - Different values should result in inequality
 *
 * 4. Null Safety
 *    - Proper null checks prevent NullPointerException
 *    - Object comparison should handle null gracefully
 *
 */

/*
 * Use Case 5: Conversion from one unit to another
 * This test class validates the conversion functionality between different units of measurement.
 *
 * The Quantity Measurement Application now supports conversions between various units
 * within the same measurement category.
 *
 * <p>
 * Please ensure the original functionalities of comparison are intact while adding
 * conversion features.
 * Supported conversions include:
 * - Length conversions (mm, cm, m, km, inch, feet, yard, mile)
 * - Weight conversions (mg, gm, kg, tonne, pound, ounce)
 * - Volume conversions (ml, litre, gallon, pint)
 * - Temperature conversions (Celsius, Fahrenheit)
 */

import com.bridgelabz.qmapp.Length;
import com.bridgelabz.qmapp.QuantityMeasurementApp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class QuantityMeasurementAppTest {
    @Test
    public void testFeetEquality() {
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);
        QuantityMeasurementApp.demonstrateLengthEquality(feet1, feet2);
        assertEquals(QuantityMeasurementApp.demonstrateLengthEquality(feet1, feet2), true);
    }

    @Test
    public void testInchesEquality() {
        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(1.0, Length.LengthUnit.INCHES);
        assertEquals(QuantityMeasurementApp.demonstrateLengthEquality(inches1, inches2), true);
    }

    @Test
    public void testFeetInchesComparison() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        assertEquals(QuantityMeasurementApp.demonstrateLengthEquality(feet, inches), true);
    }

    @Test
    public void testFeetInequality() {
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(2.0, Length.LengthUnit.FEET);
        assertEquals(QuantityMeasurementApp.demonstrateLengthEquality(feet1, feet2), false);
    }

    @Test
    public void testInchesInequality() {
        Length inches1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(24.0, Length.LengthUnit.INCHES);
        assertEquals(QuantityMeasurementApp.demonstrateLengthEquality(inches1, inches2), false);
    }

    @Test
    public void testCrossUnitInequality() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(11.0, Length.LengthUnit.INCHES);
        assertEquals(QuantityMeasurementApp.demonstrateLengthEquality(feet, inches), false);
    }

    @Test
    public void testMultipleFeetComparison() {
        Length feet1 = new Length(2.0, Length.LengthUnit.FEET);
        Length inches = new Length(24.0, Length.LengthUnit.INCHES);
        assertEquals(QuantityMeasurementApp.demonstrateLengthEquality(feet1, inches), true);
    }

    @Test
    public void yardEquals36Inches() {
        Length a = new Length(1.0, Length.LengthUnit.YARDS);
        Length b = new Length(36.0, Length.LengthUnit.INCHES);
        assertTrue(a.equals(b));
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
    }

    @Test
    public void centimeterEquals39Point3701Inches() {
        Length a = new Length(100.0, Length.LengthUnit.CENTIMETERS);
        Length b = new Length(39.3701, Length.LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
    }

    @Test
    public void threeFeetEqualsOneYard() {
        Length a = new Length(3.0, Length.LengthUnit.FEET);
        Length b = new Length(1.0, Length.LengthUnit.YARDS);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
    }

    @Test
    public void thirtyPoint48CmEqualsOneFoot() {
        Length a = new Length(30.48, Length.LengthUnit.CENTIMETERS);
        Length b = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
    }

    @Test
    public void yardNotEqualToInches() {
        Length a = new Length(2.0, Length.LengthUnit.YARDS);
        Length b = new Length(36.0, Length.LengthUnit.INCHES);
        assertFalse(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
    }

    @Test
    public void referenceEqualitySameObject() {
        Length a = new Length(2.0, Length.LengthUnit.FEET);
        Length b = a;
        assertSame(a, b);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
    }

    @Test
    public void equalsReturnsFalseForNull() {
        Length a = new Length(1.0, Length.LengthUnit.INCHES);
        Object obj = null;
        assertFalse(a.equals(obj));
    }

    @Test
    public void reflexiveSymmetricAndTransitiveProperty() {
        Length a = new Length(36.0, Length.LengthUnit.INCHES);
        Length b = new Length(1.0, Length.LengthUnit.YARDS);
        Length c = new Length(3.0, Length.LengthUnit.FEET);
        // reflexive
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, a));
        // symmetric
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(b, a));
        // transitive
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(b, c));
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, c));
    }

    @Test
    public void differentValuesSameUnitNotEqual() {
        Length a = new Length(2.0, Length.LengthUnit.INCHES);
        Length b = new Length(3.0, Length.LengthUnit.INCHES);
        assertFalse(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
    }

    @Test
    public void crossUnitEqualityDemonstrateMethod() {
        Length a = new Length(100.0, Length.LengthUnit.CENTIMETERS);
        Length b = new Length(39.3701, Length.LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(a, b));
    }

    @Test
    public void convertFeetToInches() {
        Length lengthInInches = QuantityMeasurementApp.demonstrateLengthConversion(
                3.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES);
        Length expectedLength = new Length(36.0, Length.LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(lengthInInches, expectedLength));
    }

    @Test
    public void convertYardsToInchesUsingOverloadedMethod() {
        Length lengthInYards = new Length(2.0, Length.LengthUnit.YARDS);
        Length lengthInInches = QuantityMeasurementApp.demonstrateLengthConversion(
                lengthInYards, Length.LengthUnit.INCHES);
        Length expectedLength = new Length(72.0, Length.LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(lengthInInches, expectedLength));
    }

}


