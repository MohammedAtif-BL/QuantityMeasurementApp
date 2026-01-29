/**
 * QuantityMeasurementApp - UC2: Inches measurement equality
 *
 * This class is responsible for checking the equality of two numerical values
 * measured in inches in the Quantity Measurement Application.
 *
 */

package com.bridgelabz.qmapp;

import java.util.Objects;

public class QuantityMeasurementApp {
    // Inner class to represent Feet measurement
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        /**
         * Override equals() method to compare two Feet objects based on their value
         *
         * <p>Important Checks:</p>
         * 1. Reference Check: If both references point to the same object, return true
         * 2. Null Check: If the compared object is null, return false
         * 3. Type Check: If the compared object is not of type Feet, return false
         * 4. Value Comparison: Use Double.compare() to compare the double values for equality
         *
         * @param obj The object to compare with
         * @return true if both Feet objects have the same value, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Feet feet = (Feet) obj;
            return Double.compare(this.value, feet.value) == 0;
        }
    }

    // Inner class to represent Inches measurement
    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        /**
         * Override equals() method to compare two Inches objects based on their value
         *
         * <p>Important Checks:</p>
         * 1. Reference Check: If both references point to the same object, return true
         * 2. Null Check: If the compared object is null, return false
         * 3. Type Check: If the compared object is not of type Inches, return false
         * 4. Value Comparison: Use Double.compare() to compare the double values for equality
         *
         * @param object The object to compare with
         * @return true if both Inches objects have the same value, false otherwise
         */
        @Override
        public boolean equals(Object object) {
            if (this == object) return true;
            if (object == null || getClass() != object.getClass()) return false;
            Inches inches = (Inches) object;
            return Double.compare(this.value, inches.value) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(value);
        }
    }

    // Define a static method to demonstrate Feet equality check
    public static void demonstrateFeetEquality() {
        // Create two Feet objects with the same value
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        // Logic to check equality and print result
        if (feet1.equals(feet2)) {
            System.out.println("The two feet measurements are equal.");
        } else {
            System.out.println("The two feet measurements are not equal.");
        }
    }

    // Defining a static method to demonstrate Inches equality check
    public static void demonstrateInchesEquality() {
        // Create two Inches objects with the same value
        Inches inches1 = new Inches(1.0);
        Inches inches2 = new Inches(1.0);

        // Logic to check equality and print result
        if (inches1.equals(inches2)) {
            System.out.println("The two inches measurements are equal.");
        } else {
            System.out.println("The two inches measurements are not equal.");
        }
    }

    // Main method to demonstrate Inches equality check
    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
    }
}
