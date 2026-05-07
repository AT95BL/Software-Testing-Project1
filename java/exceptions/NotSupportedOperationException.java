package exceptions;

/**
 * Exception thrown when a requested operation or operator is not supported by the calculator. [cite: 9, 15, 19]
 */
public class NotSupportedOperationException extends Exception {

    /**
     * Constructs a new NotSupportedOperationException with null as its detail message.
     */
    public NotSupportedOperationException(){ super(); }

    /**
     * Constructs a new NotSupportedOperationException with the specified detail message.
     * @param message the detail message.
     */
    public NotSupportedOperationException(String message) { super(message); }
}