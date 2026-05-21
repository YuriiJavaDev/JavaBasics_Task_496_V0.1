## Lambda expressions: syntax, scopes.

### 1. Introduction

Let's be honest: writing anonymous classes for the sake of one or two lines of code is like hiring a huge truck to transport a single bun from the bakery to the store.

For example, if you wanted to sort a list of strings by length, before Java 8 you had to write it like this:

```java
List<String> list = Arrays.asList("apple", "banana", "kiwi");
    Collections.sort(list, new Comparator<String>() {
        @Override
        public int compare(String a, String b) {
            return a.length() - b.length();
        }
    });
```

The task seems simple, but the code takes up half the screen. It's especially annoying when there are many such operations: the code becomes "noisy," and the essence of the task is lost. Programmers cried, suffered, and then came up with lambda expressions. We've already covered them a bit, but now we'll review and deepen our knowledge.

#### What is a Lambda Expression

**A lambda expression** is a compact notation for implementing a functional interface, that is, an interface with a single abstract method (e.g., Comparator, Runnable, Consumer, and many others).

Simply put, a lambda expression allows you to write a function on the fly, right where you need it, without declaring a separate class or method.

**General Syntax:**

```java
(parameters) -> { body }
```

**Examples:**

- (a, b) -> a + b — function for adding two numbers
- x -> x * x — function for squaring a number
- () -> System.out.println("Hello!") — function without parameters

**Association with Functional Interfaces:**

A lambda expression can always be assigned to a variable of a functional interface type or passed as an argument to a method that expects such an interface.

### 2. Lambda Expression Syntax

**Without Parameters**

```java
Runnable r = () -> System.out.println("Hello, world!");
r.run(); // Prints: Hello, world!
```

**Single Parameter**

If there is only one parameter, the parentheses can be omitted:

```java
Consumer<String> print = s -> System.out.println(s);
print.accept("Java is awesome!");
```

**Multiple Parameters**

Parentheses are required:

```java
Comparator<String> cmp = (a, b) -> a.length() - b.length();
```

**Single Expression Body**

If the body consists of a single expression, curly braces and return are not required:

```java
Function<Integer, Integer> square = x -> x * x;
System.out.println(square.apply(5)); // 25
```

**Block Body**

If you need multiple statements, use curly braces and return (if there's a return value):

```java
    Function<Integer, Integer> abs = x -> {
        if (x < 0) {
            return -x;
        }
        return x;
    };
    System.out.println(abs.apply(-3)); // 3
```

**Parameter Types**

Most often, parameter types can be omitted—the compiler will guess them from the context. But if you prefer, you can explicitly:

```java
Comparator<String> cmp = (String a, String b) -> a.length() - b.length();
```

**Lambda without a return value**

If the interface returns void, simply write the statements:

```java
list.forEach(s -> System.out.println("Element: " + s));
```

#### Table: Lambda expression syntax variations

| **What to do** | **Example** | **Comment** |
| --- | --- | --- |
| No parameters | `() -> System.out.println("Hi")` | For example, for Runnable |
| One parameter | `x -> x * x` | No parentheses required |
| Multiple parameters | `(a, b) -> a + b` | Parentheses required |
| One expression | `x -> x + 1` | No return statement or curly braces |
| Code block | `x -> { int y = x + 1; return y * 2; }` | With return if there is a result |

### 3. Usage: Where and How to Use Lambda Expressions

Lambda expressions are most often used when you need to pass "behavior"—a function—as an argument. This has been a real revolution for collections, streams (Stream API), events, and much more.

#### Sorting a List

**Before Java 8:**

```java
    list.sort(new Comparator<String>() {
        @Override
        public int compare(String a, String b) {
            return a.length() - b.length();
        }
    });
```

**With a lambda expression:**

```java
list.sort((a, b) -> a.length() - b.length());
```

#### Creating a Thread

```java
Thread t = new Thread(() -> System.out.println("Thread started!"));
    t.start();
```

#### Processing Collections

```java
list.forEach(s -> System.out.println(s.toUpperCase()));
```

#### Filtering a List

```java
List<String> longWords = list.stream()
    .filter(s -> s.length() > 5)
    .collect(Collectors.toList());
```

#### Example: Developing Our Tutorial

Let's say we have a list of users:

```java
List<String> users = Arrays.asList("Alice", "Bob", "Charlie");
```

Display all users whose names are longer than 4 characters:

```java
users.stream()
    .filter(name -> name.length() > 4)
    .forEach(name -> System.out.println("User: " + name));
```

### 4. Variable Scope in Lambda Expressions

Lambda expressions can use variables from the enclosing method, but there are some nuances!

#### Variables and Lambdas

A lambda in Java can only "capture" variables that don't change after initialization. If a variable is declared final, everything is obvious. But even if final isn't specified, the compiler automatically checks whether the value changes. If not, it considers it "as if it were final" and safely allows it into the lambda.

**Example:**

```java
    int minLength = 4; // the value doesn't change anywhere
    users.forEach(name -> {
        if (name.length() > minLength) {
            System.out.println(name);
        }
    });
```

This works because minLength remains the same number.

But if you try to reassign minLength after using it in a lambda, you'll get a compilation error:

```java
    int minLength = 4;
    users.forEach(name -> {
        if (name.length() > minLength) {
            System.out.println(name);
        }
    });
    minLength = 10; // Error! The lambda has already "fixed" the value.
```

The rule is essentially very simple: **a variable passed to a lambda must be immutable.**

#### Difference from Anonymous Classes

In anonymous classes and lambda expressions, variables from an outer method work the same way: they are only final/effectively final.

**BUT!**

In a lambda expression, this refers to the outer object (the current class instance), while in an anonymous class, it refers to the instance of the anonymous class. This is important if you access fields or methods of the current class inside the lambda.

**Example:**

```java
public class Example {
    String name = "Outer class";
    
    void demo() {
        Runnable r1 = new Runnable() {
            
            String name = "Anonymous class";
            
            @Override
            public void run() {
                System.out.println(this.name); // "Anonymous class"
            }
        };
        
        Runnable r2 = () -> System.out.println(this.name); // "Outer class"
        
        r1.run();
        r2.run();
    }
}
```

### 5. Common Mistakes When Working with Lambda Expressions

**Mistake №1: Using a non-final/ineffectively final variable.** If you decide to modify a variable after using it in a lambda, the compiler will immediately warn you. This is done for safety: otherwise, it would be unclear what value the variable should use.

**Mistake №2: Confusion with this.** In a lambda expression, this is the outer class, and in an anonymous class, it is the anonymous class itself. If you try to call a method of the outer class from a lambda, everything will work, but not from an anonymous class (if you were relying on the context of the outer class).

**Mistake №3: Lambda without context.** A lambda expression can't be used by itself—it must either be assigned to a variable of a functional interface or passed to something that expects that interface. Trying to simply write x -> x + 1 without context will cause an error.

**Mistake №4: Overly complex lambda.** If a lambda expression becomes longer than 3-5 lines, it becomes difficult to read. In such cases, it's better to move the logic into a separate method.
