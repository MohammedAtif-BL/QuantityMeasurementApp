/**
 * QuantityMeasurementAppUC3 - Unified Quantity Measurement System
 *
 * This class addresses the DRY (Don't Repeat Yourself) principle violations
 * present in the previous implementation where separate Feet and Inches classes
 * contained nearly identical code with:
 * - Identical constructor patterns
 * - Duplicate equals() method implementations
 * - Redundant validation logic
 *
 * UC3 introduces a unified approach to handle multiple units of length measurement
 * by consolidating common functionality and eliminating code duplication.
 * This refactoring promotes code reusability, maintainability, and scalability
 * for adding new measurement units without repeating boilerplate code.
 *
 * @author Development Team
 * @version 3.0
 */

package com.bridgelabz.qmapp;

public class QuantityMeasurementApp {
    // Create a generic method to demonstrate Length equality check
    public static boolean demonstrateLengthEquality(Length length1, Length length2) {
        // Define boolean variable to hold equality result
        boolean areEqual = length1.equals(length2);

        // Logic to check equality and print result
        if (areEqual) {
            System.out.println("The two length measurements are equal.");
        } else {
            System.out.println("The two length measurements are not equal.");
        }
        return areEqual;
    }

    // Create a static method to demonstrate Feet equality check
    public static void demonstrateFeetEquality() {
        // Create two Feet objects with the same value
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);

        // Call the generic method to check equality
        demonstrateLengthEquality(feet1, feet2);
    }

    // Create a static method to demonstrate Inches equality check
    public static void demonstrateInchesEquality() {
        // Create two Inches objects with the same value
        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(1.0, Length.LengthUnit.INCHES);

        // Call the generic method to check equality
        demonstrateLengthEquality(inches1, inches2);
    }

    // Create a static method to demonstrate Feet and Inches comparison
    public static void demonstrateFeetInchesComparison() {
        // Create a Feet object and an Inches object
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);

        // Call the generic method to check equality
        demonstrateLengthEquality(feet, inches);
    }

    // Main method to demonstrate Feet and Inches equality checks
    // and comparison checks between Feet and Inches
    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
        demonstrateFeetInchesComparison();
    }
}
