package com.yurii.pavlenko.app;

import java.util.function.Function;

/**
 * Application that utilizes the standard Function interface to determine if a number is even or odd.
 */
public class MysticPredictorApp {

    public static void main(String[] args) {
        // Creating a standalone predictor function using a lambda expression
        // It takes an Integer as input and returns a String as output
        Function<Integer, String> predictor = number -> (number % 2 == 0) ? "Even" : "Odd";

        System.out.println("=== Mystic Number Magic Predictions ===");

        // Testing the encapsulated function via the standard .apply() method
        System.out.println("7 is: " + predictor.apply(7));
        System.out.println("10 is: " + predictor.apply(10));
    }
}