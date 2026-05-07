package calculator;

import exceptions.*;
/**
 * Basic calculator class for fundamental arithmetic operations.
 */
public class Calculator {
    private Double currentValue = 0.0; // Initial value is 0 [cite: 5]

    /**
     * Default constructor for the class.
     */
    public Calculator() {
        super();
    }

    /**
     * Returns the current value stored in the calculator.
     * @return current numeric value as Double.
     */
    public Double getCurrentValue() { return currentValue; }

    /**
     * Sets the current value in the calculator.
     * @param currentValue the new value to be stored.
     */
    public void setCurrentValue(Double currentValue) { this.currentValue = currentValue; }

    /**
     * Performs basic arithmetic operations (+, -, *, /).
     * @param value The second operand.
     * @param operator The operation to perform.
     * @throws DivisionByZeroException If dividing by zero.
     * @throws NotSupportedOperationException If operator is invalid.
     */
    public void calculate(Double value, char operator) throws DivisionByZeroException, NotSupportedOperationException {
        if (operator == '+') {
            currentValue += value;
        } else if (operator == '-') {
            currentValue -= value;
        } else if (operator == '*') {
            currentValue *= value;
        } else if (operator == '/') {
            if (value == 0) throw new DivisionByZeroException("Division by zero!");
            currentValue /= value;
        } else {
            throw new NotSupportedOperationException("Operator not supported!");
        }
    }
}