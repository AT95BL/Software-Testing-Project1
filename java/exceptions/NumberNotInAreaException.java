package exceptions;

/**
 * Exception thrown when a numeric value is outside the allowed range for a specific calculation. [cite: 14, 18]
 * For example, used when calculating factorials outside [0, 10] or checking characteristics of numbers less than 1. [cite: 13, 18]
 */
public class NumberNotInAreaException extends Exception {

    /**
     * Constructs a new NumberNotInAreaException with null as its detail message.
     */
    public NumberNotInAreaException(){ super(); }

    /**
     * Constructs a new NumberNotInAreaException with the specified detail message.
     * @param message the detail message.
     */
    public NumberNotInAreaException(String message) { super(message); }
}