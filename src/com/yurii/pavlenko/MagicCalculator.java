package com.yurii.pavlenko;

/**
 * A calculator with hidden internal display mechanisms.
 */
public class MagicCalculator {

    /**
     * Public API: Everyone can use this to add two integers.
     */
    public int addNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    /**
     * Private internal method: Only this class can call it.
     */
    private void displayInternalResult(int calculationResult) {
        System.out.println("Internal result: " + calculationResult);
    }
}