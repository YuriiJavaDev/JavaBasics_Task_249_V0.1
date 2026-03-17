package com.yurii.pavlenko;

/**
 * Testing the boundaries of public and private methods.
 */
public class CalculatorApp {

    public static void main(String[] args) {
        MagicCalculator calculator = new MagicCalculator();

        // Using the public API
        int sum = calculator.addNumbers(10, 15);

        // Displaying the sum ourselves
        System.out.println("sum = " + sum);

        /* Attempting to call the private "secret" method.
         * The line below will cause a Compilation Error.
         * The compiler will say: 'displayInternalResult(int) has private access in MagicCalculator'
         */

        // calculator.displayInternalResult(sum);
    }
}