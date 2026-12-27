## Functional Interfaces
A Functional Interface is an interface that contains exactly one abstract method. It is mainly used to support Lambda Expressions and Method References in Java 8 and later.

For example, suppose an application needs to validate whether an order qualifies for free delivery.
```java
@FunctionalInterface
interface DeliveryEligibility {

    boolean isEligible(double orderAmount);
}
```

We can implement it using a lambda:
```java
DeliveryEligibility freeDelivery = orderAmount -> orderAmount >= 999;

System.out.println(freeDelivery.isEligible(1200)); // true
System.out.println(freeDelivery.isEligible(500));  // false
```

The interface defines the contract, and the lambda supplies the implementation.
![img.png](FunctionalInterference.png)
Java provides many ready-made functional interfaces in the java.util.function package, so we don't have to create a new interface for every operation.

### The @FunctionalInterface annotation
The annotation instructs the compiler to verify that an interface satisfies functional interface rules

```java
@FunctionalInterface
interface PaymentValidator {

    boolean isValid(double amount);
}
```
This is valid.

```java
@FunctionalInterface
interface PaymentValidator {

    boolean isValid(double amount);

    void process(double amount); // Compilation error
}
```
The second independent abstract method violates the functional interface contract

#### Is the annotation mandatory?
No. An interface with a single qualifying abstract method can be used as a functional interface even without the annotation.

However, use the annotation when designing custom functional interfaces because it prevents accidental changes that would break lambda usage.

Can a functional interface contain multiple methods?

Yes. It can contain:
- One qualifying abstract method.
- Any number of default methods.
- Any number of static methods.
- Private helper methods, supported in interfaces since Java 9.

```java
@FunctionalInterface
interface OrderValidator {

    // 1. Single abstract method
    boolean validate(double amount);

    // 2. Default method
    default boolean isPositive(double amount) {
        return amount > 0;
    }

    // 3. Another default method
    default boolean validateOrder(double amount) {
        return isPositive(amount) && validate(amount);
    }

    // 4. Static method
    static boolean isValidAmount(double amount) {
        return amount >= 0;
    }

    // 5. Another static method
    static String getValidatorName() {
        return "Order Validator";
    }

    // 6. Private helper method (Java 9+)
    private boolean isWithinLimit(double amount) {
        return amount <= 10000;
    }

    // 7. Default method using private helper method
    default boolean isWithinOrderLimit(double amount) {
        return isWithinLimit(amount);
    }
}

public class Main {
    public static void main(String[] args) {

        // Implementing using Lambda Expression
        OrderValidator validator = amount -> amount >= 100;

        System.out.println(validator.validate(500));
        System.out.println(validator.isPositive(500));
        System.out.println(validator.validateOrder(500));

        System.out.println(OrderValidator.isValidAmount(500));
        System.out.println(OrderValidator.getValidatorName());

        System.out.println(validator.isWithinOrderLimit(500));
    }
}
```
O/p:
```text
true
true
true
true
Order Validator
true
```
So, the above example is a functional interface

### Single Abstract Method (SAM) rules
SAM stands for Single Abstract Method.

| Interface contents                                  | Functional interface? |
|-----------------------------------------------------|-----------------------|
| One abstract method                                 | Yes                   |
| One abstract + one default method                   | Yes                   |
| One abstract + multiple static methods               | Yes                   |
| Two independent abstract methods                    | No                    |
| Only default and static methods                     | No                    |
| One abstract method + `equals(Object)` declaration  | Yes                   |
| One abstract method inherited from a parent         | Yes                   |


Inherited abstract methods
```java
interface Validator {

    boolean validate(double amount);
}

@FunctionalInterface
interface PaymentValidator extends Validator {

    default void printStatus() {
        System.out.println("Validation completed");
    }
}
```
PaymentValidator is functional because it inherits only one qualifying abstract method.
```java
PaymentValidator validator = amount -> amount > 0;

System.out.println(validator.validate(500)); // true
```

Methods from Object
```java
@FunctionalInterface
interface OrderCheck {

    boolean check(double amount);

    boolean equals(Object other);
}
```
This is valid because equals(Object) corresponds to a public method of Object

One abstract method check(amount)+ `equals(Object)` declaration -> Functional interface

### Built-in functional interfaces overview
Before studying each interface lets understand the five primary categories.

| Interface              | Input                   | Output    | Abstract method |
|------------------------|-------------------------|-----------|-----------------|
| `Predicate<T>`         | One value               | `boolean` | `test()`        |
| `Function<T, R>`       | One value               | Result    | `apply()`       |
| `Consumer<T>`          | One value               | `void`    | `accept()`      |
| `Supplier<T>`          | None                    | Value     | `get()`         |
| `UnaryOperator<T>`     | One value               | Same type | `apply()`       |
| `BinaryOperator<T>`    | Two values of same type | Same type | `apply()`       |
| `BiPredicate<T, U>`    | Two values              | `boolean` | `test()`        |
| `BiFunction<T, U, R>`   | Two values              | Result    | `apply()`       |
| `BiConsumer<T, U>`      | Two values              | `void`    | `accept()`      |

![img.png](PrimaryInterfaceCategory.png)

### `Predicate<T>` — validation and filtering
A Predicate accepts one argument and returns a boolean result.
```java
@FunctionalInterface
public interface Predicate<T> {

    boolean test(T value);
}
```
- T represents the input type.
- test() executes the condition.
- The return type is always boolean.

example
```java
import java.util.function.Predicate;

Predicate<Integer> freeDeliveryEligible = amount -> amount >= 999;

System.out.println(freeDeliveryEligible.test(1500)); // true
System.out.println(freeDeliveryEligible.test(750));  // false
```

Using a domain object
```java
class Order {
    private final String orderId;
    private final double amount;
    private final boolean paid;

    Order(String orderId, double amount, boolean paid) {
        this.orderId = orderId;
        this.amount = amount;
        this.paid = paid;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public String getOrderId() {
        return orderId;
    }
}
```
```java
Predicate<Order> highValueOrder = order -> order.getAmount() >= 10000;

Predicate<Order> paidOrder = Order::isPaid;
```
The second expression is a method reference, which we'll study it in [Method reference](MethodReferences.md)

#### Predicate methods in java
| Method      | Purpose                             | Example                    |
|-------------|-------------------------------------|----------------------------|
| `test()`    | Evaluate a condition                | `rule.test(order)`         |
| `and()`     | Both conditions must be true        | `rule1.and(rule2)`         |
| `or()`      | At least one condition must be true | `rule1.or(rule2)`          |
| `negate()`  | Reverse the result                  | `rule1.negate()`           |
| `isEqual()` | Create an equality predicate        | `Predicate.isEqual("PAID")` |
| `not()`     | Negate a predicate, Java 11+          | `Predicate.not(rule1)`     |

#### Short-circuit evaluation
and() and or() evaluate the second predicate only when necessary.
```java
Predicate<Order> nonNull = order -> order != null;

Predicate<Order> paidOrder = order -> order.isPaid();

Predicate<Order> safePaidOrder = nonNull.and(paidOrder);

System.out.println(safePaidOrder.test(null)); // false
```
Because the first predicate returns false, the second predicate is not evaluated.
This prevents a null dereference in this example.

### `Function<T, R>` — transformation
A Function accepts one input and returns a result, potentially of a different type.

```java
@FunctionalInterface
public interface Function<T, R> {

    R apply(T value);
}
```

```text
Generic type	Meaning
T	       Input type
R	       Return type
```

Remember example:
```java
class Order {
    private final String orderId;
    private final double amount;
    private final boolean paid;

    Order(String orderId, double amount, boolean paid) {
        this.orderId = orderId;
        this.amount = amount;
        this.paid = paid;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public String getOrderId() {
        return orderId;
    }
}
```
```java
Function<Order, String> extractOrderId = order -> order.getOrderId();

Order order = new Order("ORD-1001", 5000, true);

String orderId = extractOrderId.apply(order);

System.out.println(orderId); // ORD-1001
```
The input is an Order, but the output is a String

#### Function methods:
| Method       | Purpose                               |
|--------------|---------------------------------------|
| `apply()`    | Execute the transformation          |
| `andThen()`  | Execute this function, then another   |
| `compose()`  | Execute another function first        |
| `identity()` | Return the input unchanged           |

_** andThen() – Execute this function, then another**_

The andThen() method allows us to chain two functions.

The first function executes, and its result becomes the input for the second function.

Example: Suppose we need to apply a discount and then calculate tax.
```java
Function<Double, Double> discount = amount -> amount * 0.90;

Function<Double, Double> tax = amount -> amount * 1.18;

Function<Double, Double> finalPrice = discount.andThen(tax);

System.out.println(finalPrice.apply(1000.0)); // 1062.0
```
![img.png](andThenExample.png)

_**compose() – Execute another function first_**

The compose() method also allows us to chain two functions.

But the execution order is reversed compared to andThen().
```java
Function<Double, Double> finalPrice = discount.compose(tax);
```
This performs calculation of tax first then discount

The order matters when operations do not commute. For example, a fixed discount and percentage tax can produce different results depending on which is applied first.

That's why we should do 
```java
Function<Double, Double> finalPrice = tax.compose(discount);
```

_**identity() – Return the input unchanged**_

The identity() method returns a function that simply returns whatever input it receives.

```java
Function<String, String> unchanged = Function.identity();

System.out.println(unchanged.apply("ORD-1001"));
// ORD-1001
```
This is useful in collectors when the original object should be retained as a map value.

Real applications: DTO conversion, data transformation, extracting fields, calculation pipelines and mapping database results.

### `Consumer<T>` — perform an action
A Consumer accepts one argument and returns no value.

```java
@FunctionalInterface
public interface Consumer<T> {

    void accept(T value);
}
```
Example:
```java
Consumer<Order> auditLogger = order ->
        System.out.println(
                "Processing order: " + order.getOrderId()
        );

Order order = new Order("ORD-1001", 5000, true);

auditLogger.accept(order);
```
Output:
```text
Processing order: ORD-1001
```

Example: Multiple actions
```java
Consumer<Order> auditLogger = order ->
        System.out.println("Audit: " + order.getOrderId());

Consumer<Order> notification = order ->
        System.out.println("Notify: " + order.getOrderId());

Consumer<Order> processActions = auditLogger.andThen(notification);

processActions.accept(order);
```
Output:
```text
Audit: ORD-1001
Notify: ORD-1001
```

#### Consumer methods
| Method      | Purpose                            |
|-------------|------------------------------------|
| `accept()`  | Execute the action                 |
| `andThen()` | Execute another consumer afterward |

If the first consumer throws an exception, the second consumer is not executed.

### `Supplier<T>` — produce a value
A Supplier takes no arguments and returns a value.

```java
@FunctionalInterface
public interface Supplier<T> {

    T get();
}
```

Example: Generate a transaction identifier
```java
Supplier<String> transactionIdGenerator = () -> UUID.randomUUID().toString();

String firstId = transactionIdGenerator.get();
String secondId = transactionIdGenerator.get();

System.out.println(firstId);
System.out.println(secondId);
```
O/p something like:
```text
a3f8c21d-7b42-4e91-9c65-2f8d12345678
b7d2e941-3c56-4a82-8f13-9a6b98765432
```

### Custom functional interfaces
A custom functional interface is an interface created by developers to represent a specific business operation using a single abstract method.

Java provides built-in functional interfaces such as:
- `Predicate<T>`
- `Function<T, R>`
- `Consumer<T>`
- `Supplier<T>`

However, sometimes these standard interfaces don't express our business contract clearly, require more parameters, or need checked exceptions.

In such cases, we create custom functional interfaces.

#### When should we use custom functional interfaces?
Use a custom interface when:
- Standard interfaces don't clearly express our business requirement.
- We need multiple input parameters.
- We need to handle checked exceptions in the abstract method.
- We want meaningful business-specific method names.
- We want a reusable business contract.

Example: Pricing policy

Step 1: Create a custom functional interface
```java
@FunctionalInterface
interface PricingPolicy {

    BigDecimal calculate(
            BigDecimal amount,
            int quantity,
            boolean premiumCustomer
    );
}
```
Here:
- PricingPolicy is our custom functional interface.
- calculate() is the only abstract method.
- It accepts three input parameters.
- It returns a BigDecimal.

Step 2: Implement using Lambda Expression
```java
PricingPolicy policy = (amount, quantity, premium) -> {
    BigDecimal total = amount.multiply(
            BigDecimal.valueOf(quantity)
    );

    if (premium) {
        return total.multiply(new BigDecimal("0.90"));
    }

    return total;
};

BigDecimal result = policy.calculate(new BigDecimal("1000"), 3, true);

System.out.println(result); // 2700.00
```
Step 3: Execute the functional interface
```java
BigDecimal result = policy.calculate(
        new BigDecimal("1000"),
        3,
        true
);

System.out.println(result);
```
O/p: `2700.00`

How it works:
- Amount = 1000
- Quantity = 3
- Premium customer = true
- Original total = 1000 × 3 = 3000
- Premium discount = 10%
- Final amount = 3000 × 0.90 = 2700

#### Custom functional interface with checked exceptions
This is another important reason to create custom functional interfaces.

Suppose we want to read a file. Java's file-reading operations can throw checked exceptions such as IOException.

A standard Function<T, R> does not declare checked exceptions in its apply() method.

We can create our own functional interface.

Step 1: Create the interface
```java
@FunctionalInterface
interface FileProcessor {

    String process(String filePath) throws IOException;
}
```

Step 2: Implement using Lambda Expression
```java
FileProcessor processor = filePath -> {
    return Files.readString(Path.of(filePath));
};
```

Step 3: Execute it
```java
try {
    String content = processor.process("data.txt");

    System.out.println(content);

} catch (IOException e) {
    System.out.println("Unable to read file");
}
```

Why custom interface?

Because our abstract method explicitly declares:
```java
throws IOException
```
This allows the lambda implementation to perform operations that throw checked exceptions.

Note: `Function<T, R>` itself cannot declare checked exceptions in apply(). We can use a custom interface when we want checked exceptions to be part of the functional contract.
