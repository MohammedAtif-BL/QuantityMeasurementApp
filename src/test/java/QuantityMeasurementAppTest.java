/**
 * Test class for QuantityMeasurementAppUC1 - Feet measurement equality validation.
 *
 * This test class validates the equals() method implementation for the Feet class
 * to ensure proper equality comparison between Feet objects based on their values.
 *
 * Test Cases:
 *
 * 1. testFeetEquality_SameValue()
 *    - Verifies that two Feet objects with identical values are considered equal.
 *    - Tests: equals() returns true when comparing Feet(1.0) with Feet(1.0)
 *
 * 2. testFeetEquality_DifferentValue()
 *    - Verifies that two Feet objects with different values are not equal.
 *    - Tests: equals() returns false when comparing Feet(1.0) with Feet(2.0)
 *
 * 3. testFeetEquality_NullComparison()
 *    - Verifies that a Feet object is not equal to null.
 *    - Tests: equals() returns false when comparing a Feet object with null
 *    - Ensures null safety in equality comparison
 *
 * 4. testFeetEquality_DifferentClass()
 *    - Verifies that a Feet object is not equal to objects of different types.
 *    - Tests: equals() returns false when comparing Feet(1.0) with a String object
 *    - Ensures type safety in equality comparison
 *
 * 5. testFeetEquality_SameReference()
 *    - Verifies that a Feet object is equal to itself (reflexive property).
 *    - Tests: equals() returns true when comparing a Feet object with itself
 *    - Validates the reflexive nature of the equals() contract
 */

import com.bridgelabz.qmapp.QuantityMeasurementApp.Feet;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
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
 * 5. Unit Testing Best Practices
 *    - One assertion per test (ideally)
 *    - Descriptive test names following given-when-then pattern
 *    - Clear failure messages for debugging
 */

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
}
