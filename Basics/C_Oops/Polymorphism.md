## Polymorphism
Polymorphism is the ability of an object to take on many forms. Polymorphism is an important feature of Java OOPs concept and it allows us to perform multiple operations by using the single name of any method (interface)

The word Polymorphism comes from two words:
- Poly = Many
- Morphism = Forms

Therefore, polymorphism means one thing having multiple forms

In Java, polymorphism allows the same method name or reference to behave differently depending on the context.

It helps us write flexible, reusable, and extensible applications.

### Types of polymorphism in Java
Java primarily supports two types of polymorphism
![img.png](PolymorphismTypes.png)

| Compile-Time Polymorphism | Runtime Polymorphism |
|---|---|
| Achieved through method overloading | Achieved through method overriding |
| Also called static polymorphism | Also called dynamic polymorphism |
| Method selection happens at compile time | Overridden method selection happens at runtime |
| Based on method signature and argument types | Based on actual object type |
| Inheritance is not required | Inheritance or interface implementation is required |

#### Compile-time polymorphism (Method Overloading)
Compile-time polymorphism means that Java determines which overloaded method to call during compilation.

It is primarily achieved through method overloading.
What is method overloading?
Method overloading means defining multiple methods with the same name but different parameter lists within a class (or an inherited method set).

Methods can differ by:
1. Number of parameters.
2. Types of parameters.
3. Order of parameter types.

Example 1: Different number of parameters

Imagine an e-commerce application where we calculate the total order amount.
```java
public class OrderService {

    public void calculateTotal(double price) {

        System.out.println("Total: " + price);
    }

    public void calculateTotal(double price, int quantity) {

        double total = price * quantity;

        System.out.println("Total: " + total);
    }
}
```
Main class: 
```java
public class Main {

    public static void main(String[] args) {

        OrderService service = new OrderService();

        service.calculateTotal(500);
        service.calculateTotal(500, 3);
    }
}
```
O/p:
```text
Total: 500.0
Total: 1500.0
```
How does Java decide which method to call?
- calculateTotal(500) → one-parameter method.
- calculateTotal(500, 3) → two-parameter method.

Java identifies the appropriate overloaded method at compile time.

Example 2: Different parameter types
```java
public class PaymentService {

    public void processPayment(int amount) {

        System.out.println("Processing integer amount");
    }

    public void processPayment(double amount) {

        System.out.println("Processing decimal amount");
    }

    public void processPayment(String transactionId) {

        System.out.println("Processing transaction: " + transactionId);
    }
}
```
Usage:
```java
PaymentService service = new PaymentService();

service.processPayment(500);

service.processPayment(500.75);

service.processPayment("TXN101");
```

Output:
```text
Processing integer amount
Processing decimal amount
Processing transaction: TXN101
```
The method name is the same, but the parameter types are different.

Example 3: Different order of parameters
```java
public class ReportService {

    public void generateReport(String reportType, int year) {

        System.out.println("Report type first");
    }

    public void generateReport(int year, String reportType) {

        System.out.println("Year first");
    }
}
```
Both methods are valid because their parameter sequences are different.

### Runtime polymorphism (Method overriding)
Runtime polymorphism means that Java decides which overridden instance method implementation to execute at runtime based on the actual object.

It is achieved through method overriding.

Example:

Parent class:
```java
class Delivery {

    void calculateDeliveryTime() {
        System.out.println("Calculating standard delivery time");
    }
}
```
Child class overriding the method:
```java
class StandardDelivery extends Delivery {

    @Override
    void calculateDeliveryTime() {
        System.out.println("Standard delivery: 5-7 days");
    }
}

class ExpressDelivery extends Delivery {

    @Override
    void calculateDeliveryTime() {
        System.out.println("Express delivery: 1-2 days");
    }
}

class SameDayDelivery extends Delivery {

    @Override
    void calculateDeliveryTime() {
        System.out.println("Same-day delivery: Within 24 hours");
    }
}
```
Main class:
```java
public class Main {

    public static void main(String[] args) {

        Delivery delivery;

        delivery = new StandardDelivery();
        delivery.calculateDeliveryTime();

        delivery = new ExpressDelivery();
        delivery.calculateDeliveryTime();

        delivery = new SameDayDelivery();
        delivery.calculateDeliveryTime();
    }
}
```
O/p:
```text
Standard delivery: 5-7 days
Express delivery: 1-2 days
Same-day delivery: Within 24 hours
```
![img.png](RuntimePolymorphismExample.png)
Notice these important points:
1. All three child classes have the same method name: calculateDeliveryTime().
2. They have the same method parameters and compatible return types.
3. Each child class provides its own implementation.
4. The parent reference Delivery can refer to objects of all three child classes.
5. At runtime, Java executes the overridden method belonging to the actual object.

### Understanding reference type vs object type
Consider: `Payment payment = new CreditCardPayment();`

There are two different things here:

| Term | Value | Meaning |
|---|---|---|
| Reference type | `Payment` | Type of the reference variable |
| Object type | `CreditCardPayment` | Actual type of the created object |

Reference type  `Payment payment;`

The reference type determines:
- Which methods and fields are accessible through the reference at compile time.
- Which overloaded method signatures are considered.
- Which type checks are allowed by the compiler.

Object type `new CreditCardPayment();`


The object type determines:
- Which overridden instance method implementation executes at runtime.
- The actual runtime class of the object.

**Important rule**

Reference type decides what you can call. Actual object type decides which overridden method implementation runs.

### Dynamic method dispatch
Dynamic Method Dispatch is the mechanism through which Java determines at runtime which overridden method should execute.

It is the mechanism that enables runtime polymorphism.

Let's understand with a simple example.
```java
class Employee {

    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {

    @Override
    void work() {
        System.out.println("Developer is writing code");
    }
}

class Tester extends Employee {

    @Override
    void work() {
        System.out.println("Tester is testing application");
    }
}
```
Main class: 
```java
public class Main {

    public static void main(String[] args) {

        Employee employee;

        employee = new Developer();
        employee.work();

        employee = new Tester();
        employee.work();
    }
}
```
O/p:
```text
Developer is writing code
Tester is testing application
```
How does dynamic method dispatch work?

Consider:
```java
Employee employee = new Developer();

employee.work();
```
Java follows these steps:
1. At compile time, the compiler checks whether work() is available in the Employee reference type.
2. The method call is valid because Employee contains work().
3. At runtime, Java identifies the actual object as Developer.
4. Java invokes the overridden work() implementation in Developer.

This runtime selection of an overridden method is called Dynamic Method Dispatch.
![img.png](DynamicDispatch.png)

**Important**: Dynamic method dispatch applies to overridden instance methods. It does not apply to fields, static methods, or constructors.

### Upcasting and downcasting

#### Upcasting
Upcasting means converting a child-class reference into a parent-class reference.

It can happen automatically.
```java
class Payment {

    void processPayment() {
        System.out.println("Processing payment");
    }
}

class CardPayment extends Payment {

    @Override
    void processPayment() {
        System.out.println("Processing card payment");
    }

    void validateCard() {
        System.out.println("Validating card");
    }
}
```
Upcasting:`Payment payment = new CardPayment();`

Here:
- Reference type = Payment
- Object type = CardPayment

We can call inherited and overridden methods: `payment.processPayment();`

Output: `Processing card payment`

But we cannot directly call:`payment.validateCard();`

This produces a compilation error because validateCard() is not declared in Payment.

Why is upcasting useful?

Suppose your application supports 10 different payment methods.

Instead of creating 10 different reference variables, you can use one common parent reference or an array/list of parent references.
```java
Payment[] payments = {
    new CardPayment(),
    new UPIPayment(),
    new NetBankingPayment()
};

for (Payment payment : payments) {
    payment.processPayment();
}
```
Each object executes its own implementation.

#### Downcasting
Downcasting means converting a parent-class reference into a child-class reference.

Unlike upcasting, downcasting requires an explicit cast.
```java
Payment payment = new CardPayment();

CardPayment cardPayment = (CardPayment) payment;

cardPayment.validateCard();
```
Output: `Validating card`

Why is casting required?

Because the compiler only knows that payment is a Payment reference. It cannot assume that the actual object is always a CardPayment.

What happens if downcasting is incorrect?
```java
Payment payment = new UPIPayment();

CardPayment cardPayment = (CardPayment) payment;
```
**ClassCastException at runtime**

Why?

The actual object is UPIPayment, not CardPayment.

The compiler allows the explicit cast because the types are related, but the runtime check fails.

Safe downcasting using instanceof
```java
Payment payment = new UPIPayment();

if (payment instanceof CardPayment) {

    CardPayment card = (CardPayment) payment;

    card.validateCard();

} else {

    System.out.println("Object is not a CardPayment");
}
```

Output:`Object is not a CardPayment`

Modern Java also supports pattern matching for instanceof:
```java
if (payment instanceof CardPayment card) {
card.validateCard();
}
```

This checks the object type and creates a suitably typed variable when the check succeeds.

### Important Rules and Restrictions of Polymorphism

| Feature | Compile-Time Polymorphism | Runtime Polymorphism |
|---|---|---|
| Achieved through | Method overloading | Method overriding |
| Binding | Static binding | Dynamic binding |
| Inheritance required? | No | Yes, or interface implementation |
| Instance methods | Yes | Yes |
| Static methods | Can be overloaded | Hidden, not dynamically dispatched |
| Private methods | Can be overloaded | Cannot be overridden |
| Final methods | Can be overloaded | Cannot be overridden |
| Constructors | Can be overloaded | Cannot be overridden |
| Fields | Not method polymorphism | Not dynamically dispatched |

#### Additional Important Rules

1. A parent reference can hold a child object.
2. A child reference cannot directly hold a parent object.
3. An overridden method is selected based on the actual runtime object.
4. A parent reference cannot directly access child-only methods.
5. Static method calls are resolved using the reference or class type, not dynamic dispatch.
6. Fields are accessed based on the reference type.
7. Constructors cannot participate in runtime polymorphism.
8. Private methods cannot be overridden.
9. Final methods cannot be overridden.
10. Abstract methods can be implemented by child classes and participate in runtime polymorphism.

[Overloading & Overriding](Overloading_&_Overriding.md)
