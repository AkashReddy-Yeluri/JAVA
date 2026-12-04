## Abstraction
Abstraction means showing only essential functionality to the user while hiding the internal implementation details.

In simple terms:
- Tell the user what an operation does.
- Hide how that operation is internally performed.

Real-world example: Online food delivery

Imagine ordering Sizzling brownie through an application.

As a customer, you perform these actions:
1. Select Sizzling brownie.
2. Add Sizzling brownie to your cart.
3. Enter your delivery address.
4. Select a payment method.
5. Place the order.
6. Share Sizzling brownie with annayya

Form developer point of vew end user don't need to know:
- How the application communicates with the restaurant server.
- How the payment gateway processes your payment.
- How the restaurant receives the order.
- How delivery partners are assigned.
- How the application calculates delivery distance.

You only interact with the available functionality.

The application hides the internal complexity and exposes the required operations.

That is abstraction.

#### Abstraction in Java
Java provides two primary mechanisms to implement abstraction:
1. Abstract classes
2. Interfaces

#### Benefits of Abstraction

| Benefit | Explanation |
|---|---|
| Hides complexity | Users don't need to understand the internal implementation |
| Loose coupling | Classes depend on contracts rather than concrete implementations |
| Maintainability | Internal implementation can change without changing callers |
| Extensibility | New implementations can be introduced |
| Testability | Implementations can be replaced with test doubles |
| Reusability | Common contracts can be used by multiple classes |


### 1. Abstract Classes in Java
An abstract class is a class declared using the abstract keyword.

It is designed to act as a base class and can contain both abstract and concrete methods

Syntax:
```java
abstract class ClassName {

    // Abstract method
    abstract void methodName();

    // Concrete method
    void anotherMethod() {
        System.out.println("Normal method");
    }
}
```
#### What is an abstract method?
An abstract method is a method that has a declaration but no implementation.

Example:
abstract class DeliveryProvider {

    abstract void calculateDeliveryCharge();
}

Notice:
- The method has a return type.
- The method has a name.
- The method may have parameters.
- It does not have a method body.
- It ends with a semicolon.

The class that extends DeliveryProvider must implement this method unless that child class is also abstract.

#### Implementing an abstract method
````java
abstract class DeliveryProvider {

    abstract void calculateDeliveryCharge();
}

class ExpressDelivery extends DeliveryProvider {

    @Override
    void calculateDeliveryCharge() {
        System.out.println("Express delivery charge: 100");
    }
}

class StandardDelivery extends DeliveryProvider {

    @Override
    void calculateDeliveryCharge() {
        System.out.println("Standard delivery charge: 50");
    }
}
````
Usage:
```java
public class Main {

    public static void main(String[] args) {

        DeliveryProvider express = new ExpressDelivery();
        express.calculateDeliveryCharge();

        DeliveryProvider standard = new StandardDelivery();
        standard.calculateDeliveryCharge();
    }
}
```
O/p
```text
Express delivery charge: 100
Standard delivery charge: 50
```
The abstract class defines what every delivery provider must implement.

Each child class decides how to implement it.

#### What is a concrete method?
A concrete method is a normal method that has an implementation.

An abstract class can contain concrete methods.

Example:
```java
abstract class DeliveryProvider {

    abstract void calculateDeliveryCharge();

    void displayDeliveryMessage() {
        System.out.println("Your order is being processed");
    }
}
```
Here:
- calculateDeliveryCharge() is abstract.
- displayDeliveryMessage() is concrete.

A child class inherits the concrete method and must implement the abstract method.
```java
class ExpressDelivery extends DeliveryProvider {

    @Override
    void calculateDeliveryCharge() {
        System.out.println("Delivery charge: 100");
    }
}
```
Usage:
```java
public class Main {

    public static void main(String[] args) {

        ExpressDelivery delivery = new ExpressDelivery();

        delivery.calculateDeliveryCharge();
        delivery.displayDeliveryMessage();
    }
}
```
O/p:
````text
Delivery charge: 100
Your order is being processed
````
### Important Rules of Abstract Classes

#### Rule 1: We cannot create an object of an abstract class
```java
abstract class DeliveryProvider {

    abstract void calculateDeliveryCharge();
}
```
This is invalid:`DeliveryProvider delivery = new DeliveryProvider();`

Compilation error

Why?

An abstract class may contain methods without implementations. Java cannot instantiate an incomplete class directly.

However, we can create a reference variable of an abstract class. `DeliveryProvider delivery = new ExpressDelivery();`

This is valid because the actual object is a concrete child class.

#### Rule 2: An abstract class can have constructors
An abstract class cannot be instantiated directly, but it can have constructors.

Why?

Because when a child object is created, the parent constructor executes as part of object initialization.

Example:
```java
abstract class DeliveryProvider {

    DeliveryProvider() {
        System.out.println("DeliveryProvider constructor");
    }

    abstract void calculateDeliveryCharge();
}

class ExpressDelivery extends DeliveryProvider {

    ExpressDelivery() {
        System.out.println("ExpressDelivery constructor");
    }

    @Override
    void calculateDeliveryCharge() {
        System.out.println("Calculating express charge");
    }
}
```
Usage:
```java
public class Main {

    public static void main(String[] args) {

        ExpressDelivery delivery = new ExpressDelivery();
    }
}
```
O/p:
```java
DeliveryProvider constructor
ExpressDelivery constructor
```
The parent constructor executes before the child constructor body.

#### Rule 3: An abstract class can have instance variables
```java
abstract class DeliveryProvider {

    String providerName;
    int deliveryCharge;

    abstract void calculateDeliveryCharge();
}
```
Child class:
```java
class ExpressDelivery extends DeliveryProvider {

    @Override
    void calculateDeliveryCharge() {
        deliveryCharge = 100;
    }
}
```
The child inherits accessible instance variables from the parent

#### Rule 4: An abstract class can have static methods
```java
abstract class DeliveryProvider {

    static void displayCompanyName() {
        System.out.println("Fast Delivery");
    }

    abstract void calculateDeliveryCharge();
}
```
Usage: `DeliveryProvider.displayCompanyName();`

O/p: Fast Delivery

Static methods are allowed in abstract classes because they do not require an instance.

#### Rule 5: An abstract class can have final methods
```java
abstract class DeliveryProvider {

    final void displayTerms() {
        System.out.println("Delivery terms and conditions");
    }

    abstract void calculateDeliveryCharge();
}
```
The child class can inherit and use displayTerms(), but cannot override it

#### Rule 6: An abstract class can have no abstract methods
```java
abstract class DeliveryProvider {

    void displayMessage() {
        System.out.println("Delivery in progress");
    }
}
```
Why declare it abstract, then?

We may want to prevent direct instantiation and allow it to be used only as a base class.

#### Rule 7: If a class contains an abstract method, the class must be abstract

Invalid:
```java
class DeliveryProvider {

    abstract void calculateDeliveryCharge();
}
```
Compilation error

Correct:
```java
abstract class DeliveryProvider {

    abstract void calculateDeliveryCharge();
}
```

#### Rule 8: A concrete child class must implement all inherited abstract methods
```java
abstract class DeliveryProvider {

    abstract void calculateDeliveryCharge();

    abstract void calculateDeliveryTime();
}
```

Invalid:
```java
class ExpressDelivery extends DeliveryProvider {

    @Override
    void calculateDeliveryCharge() {
        System.out.println("Charge calculated");
    }
}
```
The class does not implement calculateDeliveryTime().

There are two possible solutions:
1. Implement all remaining abstract methods.
2. Declare the child class itself as abstract.

### 2. Interfaces in JAVA
An interface in Java is a reference type that can contain abstract methods and static constants. Classes that implement an interface must provide implementations for all its methods.

OR

An interface is a reference type that defines a contract that implementing classes agree to follow.

It specifies what functionality a class must provide, without requiring the class to use a particular implementation.

Syntax:
```java
interface InterfaceName {
    void methodName();
    // Other abstract methods
}
```
Example:
```java
interface PaymentMethod {

    void pay(double amount);
}
```
This interface says:

Any concrete class implementing PaymentMethod must provide an implementation of pay()

#### Implementing an interface
We use the **implements** keyword.

```java
interface PaymentMethod {

    void pay(double amount);
}

class UpiPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("UPI payment: " + amount);
    }
}

class CardPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Card payment: " + amount);
    }
}
```
Notice something important:

The interface method is implicitly public abstract.

Therefore, the implementing method must be public.

```java
class UpiPayment implements PaymentMethod {

    @Override
    void pay(double amount) {
        System.out.println("UPI payment");
    }
}
```
This is invalid:`Compilation error`

The implementation cannot reduce the method's visibility from public to package-private.

#### Interface variables
Variables declared in an interface are implicitly:
- public
- static
- final

Example:
```java
  interface DeliveryConstants {

int MAX_DELIVERY_ATTEMPTS = 3;
}
```
This is equivalent to:
```java
interface DeliveryConstants {

    public static final int MAX_DELIVERY_ATTEMPTS = 3;
}
```
Usage:
```java
System.out.println(DeliveryConstants.MAX_DELIVERY_ATTEMPTS); //3
```
We cannot change the value:
```java
DeliveryConstants.MAX_DELIVERY_ATTEMPTS = 5;
```
Compilation error
Because the variable is implicitly final.

Interview point: Interface variables are constants, not instance variables.

#### Abstract Class vs Interface
Both can provide abstraction, but they serve different purposes.

| Feature | Abstract Class | Interface |
|---|---|---|
| Declaration | `abstract class` | `interface` |
| Object creation | Cannot instantiate directly | Cannot instantiate directly |
| Constructors | Yes | No |
| Instance variables | Yes | No ordinary instance variables |
| Constants | Can have constants | Fields are implicitly `public static final` |
| Abstract methods | Yes | Yes |
| Concrete methods | Yes | Yes |
| Default methods | Not a special feature; ordinary concrete methods | Yes |
| Static methods | Yes | Yes |
| Private methods | Yes | Yes |
| Final methods | Yes | No abstract or default method can be final; private and static interface methods have separate rules |
| Inheritance | A class extends one class | An interface can extend multiple interfaces |
| Implementation | A class extends an abstract class | A class implements one or more interfaces |
| Access modifiers | All normal access levels | Abstract interface methods are implicitly `public` |
| Multiple inheritance | A class cannot extend multiple classes | A class can implement multiple interfaces |


#### When should we use an abstract class?
Use an abstract class when related classes:
- Share common state.
- Share common implementation.
- Need a common constructor or initialization.
- Have a strong parent-child relationship.

Example: Different delivery providers share provider ID, provider name, and common delivery-related functionality.

#### When should we use an interface?
Use an interface when you want to define a capability or contract that different, potentially unrelated classes can implement.

Examples:
- Trackable
- Refundable
- Printable
- Searchable
- Exportable

For example, an OnlineOrder, Shipment, and ReturnRequest might all implement Trackable, even though they do not need to inherit from a common class.

#### Can We Use Abstract Classes and Interfaces Together?

Consider an e-commerce delivery application.

Requirements:
- Every delivery provider has a provider name.
- Every provider must calculate a delivery charge.
- Every provider must support tracking.
- Every provider shares a common message.
- Some providers support express delivery.
- Some providers support scheduled delivery.

We can model this with an abstract class and interfaces.
```java
interface Trackable {

    void trackOrder();
}

interface ExpressSupport {

    void enableExpressDelivery();
}

abstract class DeliveryProvider {

    protected String providerName;

    DeliveryProvider(String providerName) {
        this.providerName = providerName;
    }

    abstract double calculateDeliveryCharge(double distance);

    void displayProvider() {
        System.out.println("Provider: " + providerName);
    }
}

class FastDelivery extends DeliveryProvider
        implements Trackable, ExpressSupport {

    FastDelivery(String providerName) {
        super(providerName);
    }

    @Override
    double calculateDeliveryCharge(double distance) {
        return distance * 10;
    }

    @Override
    public void trackOrder() {
        System.out.println("Tracking through FastDelivery");
    }

    @Override
    public void enableExpressDelivery() {
        System.out.println("Express delivery enabled");
    }
}
```
Usage:
```java
public class Main {

    public static void main(String[] args) {

        FastDelivery delivery = new FastDelivery("FastDelivery");

        delivery.displayProvider();

        System.out.println(
            "Delivery charge: " +
            delivery.calculateDeliveryCharge(10)
        );

        delivery.trackOrder();
        delivery.enableExpressDelivery();
    }
}
```
O/p:
```text
Provider: FastDelivery
Delivery charge: 100.0
Tracking through FastDelivery
Express delivery enabled
```
This is a useful design pattern:
- Abstract class provides common state and implementation.
- Interfaces provide additional capabilities.
- Concrete class combines both.

#### Multiple Inheritance and the Diamond Problem
Java does not allow a class to extend multiple classes.

Invalid:
```java
class A {
}

class B {
}

class C extends A, B {
}
```
Why?

It can create ambiguity when both parent classes define the same method.

This problem is commonly illustrated as the diamond problem.
![img.png](DiamondProblem.png)
Java allows multiple interfaces, but what happens if two interfaces have the same default method?

Example:
```java
interface EmailNotification {

    default void send() {
        System.out.println("Email notification");
    }
}

interface SMSNotification {

    default void send() {
        System.out.println("SMS notification");
    }
}
```
Now:
```java
class OrderNotification implements EmailNotification, SMSNotification {
}
```
Compilation error

Why?

The compiler cannot decide which send() implementation should be inherited.

How do we resolve it?

The implementing class must override the conflicting method.
```java
class OrderNotification implements EmailNotification, SMSNotification {

    @Override
    public void send() {
        EmailNotification.super.send();
        SMSNotification.super.send();

        System.out.println("Order notification completed");
    }
}
```
O/p:
```text
Email notification
SMS notification
Order notification completed
```
This is how Java resolves conflicting default methods.

**Note**: Java allows a class to implement multiple interfaces, but conflicting inherited default methods must be resolved explicitly.

#### Abstraction vs Encapsulation
These two concepts are frequently confused.

| Abstraction | Encapsulation |
|---|---|
| Hides implementation complexity | Protects internal state and controls access |
| Focuses on what an object does | Focuses on how data is stored and accessed |
| Achieved through abstract classes, interfaces, and other design techniques | Achieved through access control and controlled methods |
| Exposes essential functionality | Restricts direct access to internal data |

Example:
```java
class Order {

    private double totalAmount;

    public void addItem(double price) {
        if (price > 0) {
            totalAmount += price;
        }
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
```
- private totalAmount and controlled access demonstrate encapsulation.
- A user interacting with addItem() without needing to know the internal calculation demonstrates abstraction at the API level.

Interview answer: Encapsulation is about protecting data and controlling access, whereas abstraction is about exposing essential operations while hiding implementation details.

### Advanced Interface Rules

#### Rule 1: Interface abstract methods are implicitly public
```java
interface OrderService {
    void placeOrder();
}
```
Equivalent to:
```java
interface OrderService {
    public abstract void placeOrder();
}
```

#### Rule 2: Interface default methods can be overridden
```java
interface OrderService {

    default void printStatus() {
        System.out.println("Order processing");
    }
}

class OnlineOrderService implements OrderService {

    @Override
    public void printStatus() {
        System.out.println("Online order processing");
    }
}
```

#### Rule 3: Static interface methods are not inherited by implementing classes
```java
interface OrderService {

    static void display() {
        System.out.println("Interface display");
    }
}

class OnlineOrderService implements OrderService {
}
```
Call:
```java
OrderService.display();
```
Not:
```java
OnlineOrderService.display();
```

#### Rule 4: An interface can extend multiple interfaces
```java
interface Trackable {
    void track();
}

interface Cancellable {
    void cancel();
}

interface OrderOperations extends Trackable, Cancellable {
}
```

#### Rule 5: A class can extend one class and implement multiple interfaces
```java
class OnlineOrder extends SomeOrderBase
        implements Trackable, Cancellable, Refundable {
}
```

#### Rule 6: Interface private methods cannot be overridden
Private methods are implementation helpers, not part of the public contract.

#### Rule 7: A functional interface can have only one abstract method
````java
@FunctionalInterface
interface OrderProcessor {

    void processOrder();
}
````
It can still have multiple default and static methods.

Functional interfaces are especially important for lambda expressions and Java 8+ features. We'll study them in depth in the Java 8 section.

