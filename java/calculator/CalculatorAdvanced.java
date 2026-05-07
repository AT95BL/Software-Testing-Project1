package calculator;

import exceptions.*;

/**
 * Advanced calculator with powers, factorials, and number property checks.
 */
public class CalculatorAdvanced extends Calculator {

    /**
     * Default constructor for the class.
     */
    public CalculatorAdvanced() {
        super();
    }

    /**
     * Calculates power (0-9) or factorial (!).
     * @param action Digit '0'-'9' for power or '!' for factorial.
     * @throws NotSupportedOperationException If the action character is not recognized.
     * @throws NumberNotInAreaException If the value for factorial is outside [0, 10].
     */
    public void calculateAdvanced(char action) throws NotSupportedOperationException, NumberNotInAreaException {
        int val = (int) Math.floor(getCurrentValue());

        if (action == '!') {
            if (val < 0 || val > 10) throw new NumberNotInAreaException("Factorial range [0, 10]");
            long result = 1;
            for (int i = 1; i <= val; i++) result *= i;
            setCurrentValue((double) result);
        } else if (action >= '0' && action <= '9') {
            int exponent = action - '0';
            double result = 1.0;
            for (int i = 0; i < exponent; i++) result *= getCurrentValue();
            setCurrentValue(result);
        } else {
            throw new NotSupportedOperationException("Action not supported!");
        }
    }

    /**
     * Checks for Armstrong (A) or Perfect (P) number properties.
     * @param value The character 'A' (Armstrong) or 'P' (Perfect).
     * @return True if the property is met, false otherwise.
     * @throws NumberNotInAreaException If the number is less than 1.
     * @throws NotSupportedOperationException If an invalid character is passed.
     */
    public Boolean hasCharacteristic(char value) throws NumberNotInAreaException, NotSupportedOperationException {
        int num = (int) Math.floor(getCurrentValue());
        if (num < 1) throw new NumberNotInAreaException("Number must be >= 1");

        if (value == 'A') {
            return isArmstrong(num);
        } else if (value == 'P') {
            return isPerfect(num);
        } else {
            throw new NotSupportedOperationException("Characteristic not supported!");
        }
    }

    private boolean isArmstrong(int n) {
        int temp = n, sum = 0, digits = String.valueOf(n).length();
        while (temp > 0) {
            int d = temp % 10;
            int p = 1;
            for(int i=0; i<digits; i++) p *= d;
            sum += p;
            temp /= 10;
        }
        return sum == n;
    }

    private boolean isPerfect(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) sum += i;
        }
        return sum == n;
    }
}
