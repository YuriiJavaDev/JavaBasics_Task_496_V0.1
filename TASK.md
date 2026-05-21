### You are an ancient mystic creating an artifact that can instantly determine the nature of any number: whether it bears "Even" or "Odd" magic. This artifact must be able to accept any integer and return a corresponding prediction in text form.

#### - You must create a special "predictor function" (Function<Integer, String>) using a lambda expression. Within this expression, you will establish a wise rule: if a number is divisible by two without a remainder, it is "Even"; otherwise, it is "Odd."

#### - Then, to demonstrate the power of your artifact, test it on the numbers 7 and 10, displaying each prediction on the screen. Let the world witness your number magic!

```java
import java.util.function.Function;

public class MysticPredictorApp {
    public static void main(String[] args) {
        // Create a predictor function using a lambda expression.
        
        // Test the function on the numbers 7 and 10 and print the predictions
        System.out.println(predictor.apply(7)); // Expected: Odd
        System.out.println(predictor.apply(10)); // Expected: Even
    }
}
```
