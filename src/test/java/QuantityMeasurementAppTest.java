/**
 * Test class for QuantityMeasurementAppUC1 - Feet and Inches measurement equality validation.
 *
 * This test class validates the equals() method implementation for the Feet class
 * to ensure proper equality comparison between Feet objects based on their values.
 * In a similar manner tests can be created for Inches and other measurement units.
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
}