# Magic Calculator: Method Encapsulation (JavaBasics_Task_249_V0.1)

## 📖 Description
Encapsulation applies to actions just as much as it does to data. This project explores **Private Methods**. While the `addNumbers` method is public and serves as the calculator's interface, the `displayInternalResult` method is a "hidden" helper. By making it private, we prevent other parts of the program from triggering internal logging or display mechanisms directly, ensuring that the class maintains strict control over its internal processes.

## 📋 Requirements Compliance
- **Method Access Control**: Implemented a `public` calculation method and a `private` display method.
- **Logic Separation**: The user interacts only with the functional part of the calculator.
- **Security Verification**: Confirmed that private methods are invisible to the `CalculatorApp` class during compilation.
- **Clean API Design**: Demonstrated the "Black Box" principle in OOP.

## 🚀 Architectural Stack
- Java 8+ (Access Modifiers: public vs private methods)

## 🏗️ Implementation Details

- **MagicCalculator**: The Logic provider. Contains the secret internal display mechanism.
- **CalculatorApp**: The Client. Can calculate but cannot trigger internal secret displays.

## 📋 Expected result
If the erroneous line is commented out:
```text
sum = 25
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_249/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── MagicCalculator.java      (Logic with private method)
    │                  └── CalculatorApp.java        (Entry Point)
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class CalculatorApp {

    public static void main(String[] args) {
        MagicCalculator calculator = new MagicCalculator();

        int sum = calculator.addNumbers(10, 15);

        System.out.println("sum = " + sum);

        /* Attempting to call the private "secret" method.
         * The line below will cause a Compilation Error.
         * The compiler will say: 'displayInternalResult(int) has private access in MagicCalculator'
         */

        // calculator.displayInternalResult(sum);
    }
}
```
```java
package com.yurii.pavlenko;

public class MagicCalculator {

    public int addNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    private void displayInternalResult(int calculationResult) {
        System.out.println("Internal result: " + calculationResult);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
