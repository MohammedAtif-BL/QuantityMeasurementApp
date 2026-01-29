/**
 * UC5 - QuantityMeasurementApp - UC5 - Extended Unit Support with Conversion
 *
 * <p>Extends UC4 to provide unit-to-unit conversion for values within the same measurement
 * category (for example, length-to-length conversions such as feet-to-inches or
 * yards-to-inches). This class builds on the validation and equality checks from UC4
 * and adds explicit conversion logic so callers can obtain a numeric result in the
 * requested target unit.</p>
 *
 * <p>Responsibilities:
 * <ul>
 *   <li>Validate that source and target units belong to the same measurement category
 *       (e.g., both are length units).</li>
 *   <li>Perform conversion by normalizing the source value to a canonical/base unit
 *       and then converting to the target unit.</li>
 *   <li>Return a numeric result with a defined precision (implementation-defined,
 *       typically a fixed decimal/rounded value).</li>
 *   <li>Throw an IllegalArgumentException for null inputs or incompatible unit pairs.</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * // Convert 3 feet to inches => 36.0
 * // Convert 2 yards to inches => 72.0
 * </pre>
 * </p>
 *
 * <p>Notes:
 * <ul>
 *   <li>Only conversions within the same category are allowed; cross-category conversion
 *       (e.g., length-to-weight or length-to-time) is not supported.</li>
 *   <li>Supported units include (but are not limited to) feet, inches, yards and other
 *       length units provided by UC4.</li>
 * </ul>
 * </p>
 *
 * @since 1.0
 * @version 1.0
 * @author Development Team
 */

package com.bridgelabz.qmapp;

public class QuantityMeasurementApp {
    /**
     * Demonstrate length equality between two QuantityLength instances.
     *
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return true if the two lengths are equal, false otherwise
     */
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

    /**
     * Demonstrate length equality between two QuantityLength instances.
     *
     * @param value1 the first QuantityLength instance
     * @param value2 the second QuantityLength instance
     * @return true if the two lengths are equal, false otherwise
     */
    public static boolean demonstrateLengthComparison(
            double value1, Length.LengthUnit unit1,
            double value2, Length.LengthUnit unit2) {
        // Create two Length objects with the provided values and units
        Length length1 = new Length(value1, unit1);
        Length length2 = new Length(value2, unit2);
        // Call the generic method to check equality
        return demonstrateLengthEquality(length1, length2);
    }

    /**
     * Demonstrate length conversion from one unit to another.
     *
     * @param value the length value to convert
     * @param fromUnit the unit of the length value
     * @param toUnit the target unit to convert to
     * @return a new QuantityLength instance representing the converted length
     */
    public static Length demonstrateLengthConversion(
            double value, Length.LengthUnit fromUnit, Length.LengthUnit toUnit) {
        Length originalLength = new Length(value, fromUnit);
        return originalLength.convertTo(toUnit);
    }

    /**
     * Demonstrate length conversion from one QuantityLength instance to another unit.
     * Method overload is used. Method Overloading means having multiple methods
     * with the same name but different parameter lists within the same class.
     *
     * @param length the QuantityLength instance to convert
     * @param toUnit the target unit to convert to
     * @return a new QuantityLength instance representing the converted length
     */
    public static Length demonstrateLengthConversion(Length length, Length.LengthUnit toUnit) {
        return length.convertTo(toUnit);
    }

    // Main method to demonstrate extended unit support
    public static void main(String[] args) {
        // Demonstrate Feet and Inches comparison
        demonstrateLengthComparison(1.0, Length.LengthUnit.FEET,
                12.0, Length.LengthUnit.INCHES);
        // Demonstrate Yards and Inches comparison
        demonstrateLengthComparison(1.0, Length.LengthUnit.YARDS,
                36.0, Length.LengthUnit.INCHES);

        // Demonstrate Centimeters and Inches comparison
        demonstrateLengthComparison(100.0, Length.LengthUnit.CENTIMETERS,
                39.3701, Length.LengthUnit.INCHES);

        // Demonstrate Feet and Yards comparison
        demonstrateLengthComparison(3.0, Length.LengthUnit.FEET,
                1.0, Length.LengthUnit.YARDS);

        // Demonstrate Centimeters and Feet comparison
        demonstrateLengthComparison(30.48, Length.LengthUnit.CENTIMETERS,
                1.0, Length.LengthUnit.FEET);

        // Demonstrate Length Conversion
        Length convertedLength = demonstrateLengthConversion(3.0,
                Length.LengthUnit.FEET, Length.LengthUnit.INCHES);
        System.out.println("Converted Length: " + convertedLength); // Should print 36.00 INCHES

        // Another Conversion Example
        Length lengthInYards = new Length(2.0, Length.LengthUnit.YARDS);
        Length lengthInInches = demonstrateLengthConversion(lengthInYards, Length.LengthUnit.INCHES);
        System.out.println("2.0 Yards is equal to " + lengthInInches); // Should print 72.00 Inches
    }

}

