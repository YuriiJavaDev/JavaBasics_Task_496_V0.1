# Mystic Number Predictor: The Function Interface (JavaBasics_Task_496_V0.1)

## 📖 Description
Functional programming in Java standardizes common behavioral patterns using predefined functional interfaces. This project explores the **`Function<Integer, String>` interface**, which captures the concept of a routine that transforms an input of one type into an output of another. We simulate a mystic artifact that evaluates whether an integer possesses "Even" or "Odd" properties. By assigning a lambda expression to a `Function` variable, we encapsulate this conditional logic cleanly and execute it dynamically via the `.apply()` method.

## 📋 Requirements Compliance
- **Standard Functional Interface**: Explicitly declared a `Function<Integer, String>` container.
- **Conditional Lambda Logic**: Evaluated numerical parity using the modulo operator inside the lambda body.
- **Decoupled Execution**: Triggered the transformation rule on test data using the formal `.apply()` contract.

## 🚀 Architectural Stack
- Java 17+ (Functional Interfaces, Lambda Expressions)

## 🏗️ Implementation Details
- **MysticPredictorApp**: Core execution runtime creating and testing the mathematical predictor function.

## 📋 Expected result
```text
=== Mystic Number Magic Predictions ===
7 is: Odd
10 is: Even
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_496/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── MysticPredictorApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.function.Function;

public class MysticPredictorApp {

    public static void main(String[] args) {

        Function<Integer, String> predictor = number -> (number % 2 == 0) ? "Even" : "Odd";

        System.out.println("=== Mystic Number Magic Predictions ===");
        System.out.println("7 is: " + predictor.apply(7));
        System.out.println("10 is: " + predictor.apply(10));
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
