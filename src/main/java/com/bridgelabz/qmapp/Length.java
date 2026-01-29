/**
 * A generic class for representing and comparing lengths in different units.
 *
 * <p>This class encapsulates a length value along with its unit of measurement.
 * All conversions and comparisons use inches as the base unit. Values converted
 * to the base unit are rounded to two decimal places for deterministic equality checks.
 *
 * <p>Equality semantics:
 * Two {@code Length} instances are considered equal if their values,
 * when converted to the base unit (inches) and rounded to two decimal places,
 * are numerically identical.
 *
 * <p>Supported units are declared in the nested {@link LengthUnit} enum with
 * conversion factors relative to inches (FEET, INCHES, YARDS, CENTIMETERS).
 *
 * <p>Instance conversion method (added):
 * <pre>
 * /**
 *  * Convert this length to the specified target unit.
 *  *
 *  * @param targetUnit the unit to convert this length into
 *  * @return a new {@code Length} representing the same physical length in {@code targetUnit}
 *  *\/
 * public Length convertTo(LengthUnit targetUnit)
 * </pre>
 * The conversion method behavior:
 * - Converts this instance to the base unit (inches).
 * - Converts from inches into {@code targetUnit}.
 * - Returns a new {@code Length} with the converted numeric value
 *   rounded to two decimal places.
 *
 * <p>Thread-safety and mutability:
 * Instances are used as value objects. The conversion method returns new
 * instances rather than mutating the receiver, so callers can treat objects
 * as effectively immutable.
 *
 * @author Developer
 * @version 1.0
 * @see LengthUnit
 */

package com.bridgelabz.qmapp;

public class Length {
    // Instance variables
    private double value;
    private LengthUnit unit;

    /**
     * Nested enumeration representing different length units and their conversion factors.
     * The base unit for conversion is inches. Thus, each unit's conversion factor is defined
     * relative to inches.
     *
     * <p>Each unit stores a conversion factor relative to inches (the base unit).
     * This design simplifies unit conversions by always converting through a common base unit.
     *
     * <p>Example: 1 FOOT = 12.0 inches, 1 YARD = 36.0 inches, 1 CENTIMETER = 0.393701 inches
     */
    public enum LengthUnit {
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),
        CENTIMETERS(0.393701);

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

    /**
     * Converts this length value to the base unit (inches) with rounding.
     *
     * <p><b>Private Utility Method:</b> This method is used internally for all conversions
     * and comparisons. It ensures consistent rounding to two decimal places across all operations.
     *
     * @return the length value in inches, rounded to two decimal places
     */
    private double convertToBaseUnit() {
        // Conversion to base unit (inches) and round-off handling to two decimal places
        double baseValue = value * unit.getConversionFactor();
        return Math.round(baseValue * 100.0) / 100.0;
    }

    /**
     * Compares two {@code Length} objects for equality based on their base unit values.
     *
     * <p><b>Private Helper Method:</b> Encapsulates the core comparison logic by converting
     * both lengths to the base unit and performing a numerical comparison.
     *
     * @param thatLength the {@code Length} object to compare with
     * @return {@code true} if both lengths represent the same physical distance in inches, {@code false} otherwise
     */
    private boolean compare(Length thatLength) {
        return Double.compare(this.convertToBaseUnit(), thatLength.convertToBaseUnit()) == 0;
    }

    /**
     * Checks equality between this {@code Length} and another object.
     *
     * <p><b>Overridden Method:</b> Implements the {@link Object#equals(Object)} contract.
     * Performs reference equality check first, then type validation, and finally delegates
     * to the {@link #compare(Length)} method for value-based comparison.
     *
     * <p><b>Algorithm:</b>
     * <ol>
     *   <li>Check if both references point to the same object (early optimization)</li>
     *   <li>Validate that the other object is not null and is of type {@code Length}</li>
     *   <li>Cast to {@code Length} and invoke {@link #compare(Length)}</li>
     * </ol>
     *
     * @param o the object to compare with this {@code Length}
     * @return {@code true} if both represent the same length in the base unit (inches), {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Length length = (Length) o;
        return this.compare(length);
    }

    /**
     * Convert this length to the specified target unit.
     *
     * <p><b>Public API Method:</b> Provides the primary interface for unit conversion.
     * This method implements the conversion pipeline: base unit conversion, target unit conversion,
     * and rounding to maintain precision consistency.
     *
     * <p><b>Conversion Pipeline:</b>
     * <ol>
     *   <li>Validate that {@code targetUnit} is not null (throws {@link IllegalArgumentException} if null)</li>
     *   <li>Convert this instance to the base unit (inches) using {@link #convertToBaseUnit()}</li>
     *   <li>Convert from inches to the target unit by dividing by the target unit's conversion factor</li>
     *   <li>Round the result to two decimal places</li>
     *   <li>Return a new {@code Length} instance with the converted value</li>
     * </ol>
     *
     * <p><b>Immutability Guarantee:</b> This method never modifies the receiver; it always returns
     * a new {@code Length} instance, ensuring that the original object remains unchanged.
     *
     * @param targetUnit the unit to convert this length into; must not be null
     * @return a new {@code Length} representing the same physical length in {@code targetUnit},
     *         with the numeric value rounded to two decimal places
     * @throws IllegalArgumentException if {@code targetUnit} is null
     *
     * @see LengthUnit
     */
    public Length convertTo(LengthUnit targetUnit) {
        // Check for null target unit and throw exception
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        // Convert current value to base unit (inches)
        double valueInInches = this.convertToBaseUnit();
        // Convert from inches to target unit
        double convertedValue = valueInInches / targetUnit.getConversionFactor();
        // Round off to two decimal places
        convertedValue = Math.round(convertedValue * 100.0) / 100.0;
        return new Length(convertedValue, targetUnit);
    }

    /**
     * Returns a string representation of this {@code Length}.
     *
     * <p><b>Overridden Method:</b> Provides a human-readable format for logging and debugging.
     * The format is "{value} {unit}" where the value is formatted to two decimal places.
     *
     * <p><b>Format:</b> {@code "%.2f %s"} (e.g., "12.00 INCHES", "3.50 FEET")
     *
     * @return a formatted string representation of this length
     */
    @Override
    public String toString() {
        return String.format("%.2f %s", value, unit.name());
    }

    // Main method for standalone testing
    public static void main(String[] args) {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        System.out.println("Are lengths equal? " + length1.equals(length2)); // Should print true

        Length length3 = new Length(1.0, LengthUnit.YARDS);
        Length length4 = new Length(36.0, LengthUnit.INCHES);
        System.out.println("Are lengths equal? " + length3.equals(length4)); // Should print true

        Length length5 = new Length(100.0, LengthUnit.CENTIMETERS);
        Length length6 = new Length(39.3701, LengthUnit.INCHES);
        System.out.println("Are lengths equal? " + length5.equals(length6)); // Should print true

        // Conversion example
        Length lengthInFeet = new Length(3.0, LengthUnit.FEET);
        Length lengthInInches = lengthInFeet.convertTo(LengthUnit.INCHES);
        System.out.println("3.0 Feet in Inches: " + lengthInInches); // Should print 36.00 Inches
    }
}

