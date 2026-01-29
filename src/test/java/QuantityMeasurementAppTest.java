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


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.bridgelabz.qmapp.QuantityMeasurementApp.Feet;
import com.bridgelabz.qmapp.QuantityMeasurementApp.Inches;

public class QuantityMeasurementAppTest {
    @Test
    public void testFeetEquality_SameValue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);
        assertTrue(feet1.equals(feet2), "The two feet measurements should be equal.");
    }

    @Test
    public void testFeetEquality_DifferentValue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(2.0);
        assertFalse(feet1.equals(feet2), "The two feet measurements should not be equal.");
    }

    @Test
    public void testFeetEquality_NullComparison() {
        Feet feet = new Feet(1.0);
        assertFalse(feet.equals(null), "Feet measurement should not be equal to null.");
    }

    @Test
    public void testFeetEquality_DifferentClass() {
        Feet feet = new Feet(1.0);
        assertFalse(feet.equals(new Object()), "Feet measurement should not be equal to an object of a different class.");
    }

    @Test
    public void testFeetEquality_SameReference() {
        Feet feet = new Feet(1.0);
        assertTrue(feet.equals(feet), "The same feet measurement should be equal to itself.");
    }

    @Test
    public void testInchesEquality_SameValue() {
        Inches inches1 = new Inches(1.0);
        Inches inches2 = new Inches(1.0);
        assertTrue(inches1.equals(inches2), "The two inches measurements should be equal.");
    }

    @Test
    public void testInchesEquality_DifferentValue() {
        Inches inches1 = new Inches(1.0);
        Inches inches2 = new Inches(2.0);
        assertFalse(inches1.equals(inches2), "The two inches measurements should not be equal.");
    }

    @Test
    public void testInchesEquality_NullComparison() {
        Inches inches = new Inches(1.0);
        assertFalse(inches.equals(null), "Inches measurement should not be equal to null.");
    }

    @Test
    public void testInchesEquality_DifferentClass() {
        Inches inches = new Inches(1.0);
        String notInches = "Not an Inches object";
        assertFalse(inches.equals(notInches), "Inches measurement should not be equal to an object of a different class.");
    }

    @Test
    public void testInchesEquality_SameReference() {
        Inches inches = new Inches(1.0);
        assertTrue(inches.equals(inches), "The same inches measurement should be equal to itself.");
    }
}
