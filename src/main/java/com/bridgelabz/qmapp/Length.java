/**
 * A generic class for representing and comparing lengths in different units.
 *
 * <p>This class encapsulates a length value along with its unit of measurement.
 * It supports conversion to a base unit (inches) for comparison purposes.
 *
 * <p>The class uses an enum {@link LengthUnit} to define supported length units
 * and their conversion factors relative to the base unit.
 *
 * <p>Two Length objects are considered equal if their values are equivalent
 * when converted to the base unit.
 *
 * @author Developer
 * @version 1.0
 *
 * @see LengthUnit
 */

package com.bridgelabz.qmapp;

public class Length {
    // Instance variables
    private double value;
    private LengthUnit unit;

    // Enum to represent different length units and their conversion factors
    // with the base unit being inches. This means all the conversion factors
    // are defined in terms of inches.
    public enum LengthUnit {
        FEET(12.0),
        INCHES(1.0);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // Constructor to initialize length value and unit
    public Length(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    // Convert the length value to the base unit (inches)
    private double convertToBaseUnit() {
        return value * unit.getConversionFactor();
    }

    // Compare two Length objects for equality based on their values in the base unit
    public boolean compare(Length thatLength) {
        return Double.compare(this.convertToBaseUnit(), thatLength.convertToBaseUnit()) == 0;
    }

    // Equals method is overridden to firstly check if the two objects are the same reference.
    // If not, it checks if the other object is null or of a different class.
    // Finally, calls the compare method to determine equality based on converted values.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Length length = (Length) o;
        return this.compare(length);
    }

    // Main method for standalone testing
    public static void main(String[] args) {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        System.out.println("Are lengths equal? " + length1.equals(length2)); // Should print true
    }
}

