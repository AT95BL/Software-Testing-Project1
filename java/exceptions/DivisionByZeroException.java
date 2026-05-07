package exceptions;

/**
 * Exception thrown when an arithmetic division by zero is attempted. [cite: 8]
 */
public class DivisionByZeroException extends Exception {

    /**
     * Constructs a new DivisionByZeroException with null as its detail message.
     */
    public DivisionByZeroException(){ super(); }

    /**
     * Constructs a new DivisionByZeroException with the specified detail message.
     * @param message the detail message.
     */
    public DivisionByZeroException(String message) { super(message); }
}