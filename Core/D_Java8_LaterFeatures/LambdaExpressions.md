## Lambda Expressions

A Lambda expression in Java is a short way to write an implementation of a functional interface (an interface that has exactly one abstract method).

It was introduced in Java 8 to make code shorter, cleaner, and easier to read.


Suppose an order-processing application needs to calculate a discount. Different business rules might apply different discounts:
- Standard orders receive no discount.
- Eligible orders receive a 10% discount.
- Promotional orders receive a fixed discount.

Instead of hardcoding every calculation into the order-processing service, we can pass the calculation rule as behavior.

```java
amount -> amount * 0.90
```

This expression takes an amount and returns the amount after a 10% discount.

A lambda does not have a standalone Java type. It needs a compatible target functional interface, which we'll study shortly [lambda expression $ functional interface](#functional-interfaces-and-lambdas).


#### Why were lambdas introduced?
Before Java 8, Java developers often used anonymous inner classes to pass behavior to a method. Even a small operation required considerable boilerplate.

Traditional approach: named implementation class

First, define an interface for a pricing rule.
```java
interface PricingRule {
    double calculate(double amount);
}
```
Then implement it:
```java
class TenPercentDiscount implements PricingRule {

    @Override
    public double calculate(double amount) {
        return amount * 0.90;
    }
}
```

Using it:
```java
PricingRule rule = new TenPercentDiscount();

double finalAmount = rule.calculate(5000);

System.out.println(finalAmount); // 4500.0
```
This is valid and useful when the implementation has its own state, dependencies or complex behavior. But creating a separate class for every small calculation can become Repetitive and too much code

Traditional approach: anonymous inner class

We can avoid a separate named class:
```java
PricingRule rule = new PricingRule() {

    @Override
    public double calculate(double amount) {
        return amount * 0.90;
    }
};
```
This still requires the interface name, new, method declaration, @Override, and a class body.


Lambda approach
```java
PricingRule rule = amount -> amount * 0.90;
```
The compiler uses the target interface to determine that the lambda implements calculate(double amount) and returns a double

| Approach        | Code required | Best suited for                                |
|-----------------|---------------|------------------------------------------------|
| Named class     | More          | Reusable, complex or stateful behavior         |
| Anonymous class | Moderate      | One-off implementations needing class features |
| Lambda          | Minimal       | Passing short, focused behavior                |

Lambdas are not a replacement for every class. They are especially useful when the main thing we care about is a single operation

### Lambda syntax
The general syntax is:
```java
(parameters) -> expression
```
Or:
```java
(parameters) -> {
    // Statements
    return result;
}
```
![img.png](LambdaExpression.png)

The parameter receives the input, the arrow separates the input from the behavior, and the body calculates the result

#### No parameters
```java
Runnable auditTask = () -> {
    System.out.println("Starting audit processing");
};

auditTask.run();
```
Empty parentheses are mandatory when there are no parameters

#### One parameter
```java
PricingRule rule = amount -> amount * 0.90;
```
Equivalent forms:
```java
PricingRule rule1 = (amount) -> amount * 0.90;

PricingRule rule2 = (double amount) -> amount * 0.90;
```
Parentheses are optional only when there is exactly one parameter with an inferred type and no parameter modifiers or annotations.

#### Multiple parameters
Define an interface:
```java
interface TaxCalculator {
    double calculate(double amount, double taxRate);
}
```

Use a lambda:
```java
TaxCalculator taxCalculator = (amount, taxRate) -> amount * taxRate;

double tax = taxCalculator.calculate(5000, 0.18);

System.out.println(tax); // 900.0
```
For multiple parameters, parentheses are mandatory.

#### Multiple statements
```java
PricingRule rule = amount -> {
    double discount = amount * 0.10;
    double finalAmount = amount - discount;

    return finalAmount;
};
```
When using braces, an explicit return is required if the target method returns a value and the block completes normally with that value

### Lambda syntax summary

| Situation                 | Syntax                          |
|---------------------------|---------------------------------|
| No parameters             | `() -> action()`               |
| One inferred parameter    | `x -> x * 2`                    |
| One typed parameter      | `(double x) -> x * 2`           |
| Multiple parameters       | `(x, y) -> x + y`               |
| Multiple statements       | `x -> { return x * 2; }`        |
| Explicit parameter types  | `(double x, double y) -> x + y` |

### Expression body vs block body
```java
PricingRule rule1 = amount -> amount * 0.90;

PricingRule rule2 = amount -> {
    return amount * 0.90;
};
```
Both are valid and equivalent for this example.

The following is invalid:
```java
// Compilation error
PricingRule rule = amount -> {
    amount * 0.90;
};
```
A calculation alone is not a valid Java statement here, and the block does not return the required value.



### Functional interfaces and lambdas
A lambda expression can be used only with a functional interface. A functional interface is an interface that has exactly one abstract method

```java
@FunctionalInterface
interface PricingRule {
    double calculate(double amount);
}
```
The @FunctionalInterface annotation is optional, but recommended. It tells the compiler to check that the interface remains functional.

```java
PricingRule rule = amount -> amount * 0.90;

double result = rule.calculate(10000);
System.out.println(result); // 9000.0
```

The relationship is:

| Interface declaration            | Lambda                                    |
|----------------------------------|-------------------------------------------|
| `double calculate(double amount)` | `amount -> ...`                           |
| Input type `double`              | Inferred from the interface               |
| Return type `double`             | Must be compatible with the lambda result |
| Method name `calculate`          | Called through `rule.calculate(...)`      |

A functional interface can also contain default methods, static methods, and private helper methods. These do not count as abstract methods.

```java
@FunctionalInterface
interface PricingRule {
    double calculate(double amount);

    default double calculateSavings(double amount) {
        return amount - calculate(amount);
    }

    static boolean isValidAmount(double amount) {
        return amount >= 0;
    }
}
```
If we add a second independent abstract method, the interface can no longer be used as a lambda target

```java
// Not a functional interface
interface OrderProcessor {
    void validate();
    void process();
}
```
remember that the lambda provides the implementation of the single abstract method.

### Type inference and target typing
Consider:
```java
PricingRule rule = amount -> amount * 0.90;
```
he compiler knows from PricingRule that:
1. amount must be a double.
2. The body must produce a value compatible with double.
3. The operation must match calculate(double).

This is called target typing: the context in which the lambda appears determines its functional interface type.

The following is invalid:
```java
// Compilation error: no target functional interface
var rule = amount -> amount * 0.90;
```
The main problem is Java doesn't know what type of lambda expression this is supposed to be.

A lambda expression needs a functional interface as its target type.

Here, we are using var, but Java cannot automatically guess the functional interface from the lambda expression.

**_Same lambda, different target interfaces_**

```java
@FunctionalInterface
interface AmountRule {
    double apply(double amount);
}

@FunctionalInterface
interface PriceCalculator {
    double calculate(double amount);
}

AmountRule rule = amount -> amount * 0.90;
PriceCalculator calculator = amount -> amount * 0.90;
```
Both lambdas are valid because each matches its own target interface. However, an AmountRule object cannot automatically be assigned to a PriceCalculator variable just because the method signatures match.

**_Overloaded methods can cause ambiguity_**
```java
static void apply(AmountRule rule) { }

static void apply(PriceCalculator calculator) { }

// Compilation error: ambiguous overload
// apply(amount -> amount * 0.90);
```
We can resolve this by supplying a typed variable or an explicit cast:
```java
AmountRule rule = amount -> amount * 0.90;
apply(rule);

// Alternatively:
apply((AmountRule) (amount -> amount * 0.90));
```

### Variable scope in lambda expressions
A lambda can access:
- Its own parameters.
- Local variables in the enclosing method, subject to capture rules.
- Instance fields and methods of the enclosing object.
- Static fields and methods accessible from its context.

#### Lambda parameters and local variables
```java
PricingRule rule = amount -> {
    double discount = amount * 0.10;
    return amount - discount;
};
```
Here, amount and discount are available inside the lambda body. discount cannot be accessed outside it.

#### Accessing an enclosing local variable
```java
static PricingRule createDiscountRule() {
    double discountRate = 0.10;

    return amount -> amount - amount * discountRate;
}
```
This is valid. The lambda uses a local variable from the enclosing method. This is called variable capture.

```java
PricingRule rule = createDiscountRule();

System.out.println(rule.calculate(5000)); // 4500.0
```
Even after createDiscountRule() has returned, the returned lambda can use the captured value.

#### Variable shadowing
Unlike an anonymous inner class, a lambda does not introduce a new scope in which we can redeclare an enclosing local variable or parameter.

```java
static PricingRule createRule(double amount) {

    // Compilation error: amount is already defined
    // return amount -> amount * 0.90;

    return value -> value * 0.90;
}
```

Why is this wrong?
- The method already has a parameter named amount.
- The lambda is also trying to create a parameter named amount.
- Java doesn't allow this because a lambda shares the surrounding method's scope.

A lambda can have its own local variables, but it cannot redeclare a local variable that is already in scope in the enclosing method.

How do we fix it?

Just by giving  the lambda parameter a different name:
```java
static PricingRule createRule(double amount) {

    return value -> value * 0.90;
}
```
Here:
- amount belongs to the method.
- value belongs to the lambda.
- Different names mean no conflict.

**_What about class fields?_**

Fields are different!

A field is a variable declared inside a class but outside its methods.

For example:
```java
class DiscountService {
    private double rate = 0.10;

    PricingRule createRule() {
        return rate -> rate * (1 - this.rate);
    }
}
```
This is perfectly valid. Why?

Because Java allows a lambda parameter to have the same name as a class field.

Let's understand this line:
```java
return rate -> rate * (1 - this.rate);
```
There are two different rate variables:
- rate → The lambda parameter (the value passed into the lambda).
- this.rate → The class field (the value stored in the object).

For example, if we pass 100 into the lambda:
- Lambda's rate = 100
- this.rate = 0.10

### Capturing variables and effectively final

#### What is an effectively final variable?
A local variable is effectively final when it is not reassigned after initialization, even though it is not explicitly declared with final.
```java
double discountRate = 0.10;

PricingRule rule = amount -> amount * (1 - discountRate);
```
This is valid because discountRate is effectively final.

The following is also valid:
```java
final double discountRate = 0.10;

PricingRule rule = amount -> amount * (1 - discountRate);
```

What is not allowed?
```java
double discountRate = 0.10;

PricingRule rule = amount -> amount * (1 - discountRate);

discountRate = 0.20; // Compilation error
```
The compiler rejects the capture because discountRate is reassigned. It does not matter whether the reassignment occurs before or after the lambda is invoked

```java
double discountRate = 0.10;
discountRate = 0.20;

// Compilation error: not effectively final
// PricingRule rule = amount -> amount * (1 - discountRate);
```

#### Why does Java impose this restriction?
Java imposes this restriction mainly to ensure that a lambda can safely use a local variable even after the method that created it has finished executing.

Let's understand why.

Local variables belong to a method, consider this example:
```java
static PricingRule createRule() {
    double discountRate = 0.10;

    return amount -> amount * (1 - discountRate);
}
```
What happens?
- createRule() creates discountRate.
- It creates a lambda that uses discountRate.
- The method returns the lambda.
- The method finishes executing.
- The returned lambda might be executed later.

The problem is that the local variable belongs to the method invocation, but the lambda can live longer than that method.

Java solves this by capturing the local variable's value.

Why must the variable be effectively final?

Imagine Java allowed this:
```java
double discountRate = 0.10;

PricingRule rule = amount -> amount * (1 - discountRate);

discountRate = 0.20;
```
Now think about this question:

When the lambda executes, which discount rate should it use?
- The original value: 0.10?
- The updated value: 0.20?

This could create confusion about which value the lambda should use.

Java avoids this ambiguity by requiring captured local variables to be final or effectively final.

That means once the lambda captures the variable, its value cannot be reassigned.


### Returning a lambda from a method
A method can also create and return behavior.
```java
static PricingRule createPercentageDiscount(double rate) {
    if (rate < 0 || rate > 1) {
        throw new IllegalArgumentException(
                "Rate must be between 0 and 1");
    }

    return amount -> amount * (1 - rate);
}
```
```java
PricingRule seasonalDiscount = createPercentageDiscount(0.15);
PricingRule loyaltyDiscount = createPercentageDiscount(0.05);

System.out.println(seasonalDiscount.calculate(10000)); // 8500.0
System.out.println(loyaltyDiscount.calculate(10000));  // 9500.0
```
Each returned rule uses the rate captured during its creation.

A method that accepts or returns a function-like value is commonly called a higher-order function.
