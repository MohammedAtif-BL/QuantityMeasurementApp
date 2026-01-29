/**
 * QuantityMeasurementAppUC4 - Use Case 4: Extended Unit Support
 *
 * This class extends the Quantity Measurement Application (UC3) by introducing
 * support for additional length units: yards and centimeters.
 *
 * <p>UC4 enhances the previous implementation by:
 * <ul>
 *   <li>Adding yard (yd) as a supported unit of length measurement</li>
 *   <li>Adding centimeter (cm) as a supported unit of length measurement</li>
 *   <li>Enabling conversion between all supported length units including feet, inches, yards, and centimeters</li>
 *   <li>Maintaining backward compatibility with existing unit conversions from UC3</li>
 * </ul>
 *
 * <p><b>Supported Units:</b>
 * <ul>
 *   <li>Feet (ft)</li>
 *   <li>Inches (in)</li>
 *   <li>Yards (yd)</li>
 *   <li>Centimeters (cm)</li>
 * </ul>
 *
 * @version 4.0
 * @author Development Team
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

    // Create a static method to takein method parameters and demonstrate
    // equality check
    public static void demonstrateLengthComparison(
            double value1, Length.LengthUnit unit1,
            double value2, Length.LengthUnit unit2) {
        // Create two Length objects with the provided values and units
        Length length1 = new Length(value1, unit1);
        Length length2 = new Length(value2, unit2);
        // Call the generic method to check equality
        demonstrateLengthEquality(length1, length2);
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
    }

}
