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
































