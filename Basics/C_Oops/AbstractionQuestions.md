Q.1: Can an interface have a constructor?

Answer: No.
```java
interface PaymentMethod {

    PaymentMethod() {
    }
}
```
Compilation error

An interface cannot be instantiated and does not have constructors.

Unlike an abstract class, an interface does not participate in class constructor chaining.

Q.2: Can an interface have static methods?

Answer: Yes
```java
interface PaymentMethod {

    void pay(double amount);

    static void displaySupportedMethods() {
        System.out.println("UPI, Card, Net Banking");
    }
}
```
Usage:
```java
PaymentMethod.displaySupportedMethods();
```
O/p:
```text
UPI, Card, Net Banking
```
Interface static methods are called using the interface name. They are not inherited as instance methods by implementing classes.

Q.3: Can an interface have default methods?

Answer:

Yes. Since Java 8, interfaces can have default methods.

A default method provides an implementation inside the interface

Example:
```java
interface PaymentMethod {

    void pay(double amount);

    default void printReceipt() {
        System.out.println("Payment receipt generated");
    }
}
```
Implementing class:
```java
class UpiPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("UPI payment processed");
    }
}
```
Usage:
```java
public class Main {

    public static void main(String[] args) {

        UpiPayment payment = new UpiPayment();

        payment.pay(1000);
        payment.printReceipt();
    }
}
```
O/p:
```text
UPI payment processed
Payment receipt generated
```
The class inherits the default implementation without needing to override it.

However, the class can override it if required.

Q.4: Can an interface have private methods?

Answer:

Yes. Since Java 9, interfaces can have private methods.

They are used to share internal implementation code between default and static methods.

Example:
```java
interface PaymentMethod {

    default void printReceipt() {
        formatReceipt();
        System.out.println("Receipt generated");
    }

    private void formatReceipt() {
        System.out.println("Formatting receipt");
    }
}
```
The private method cannot be accessed directly by an implementing class.

It is an internal helper method within the interface.

Q.5: Can an interface extend another interface?

Answer: Yes
```java
interface PaymentMethod {

    void pay(double amount);
}

interface RefundablePayment extends PaymentMethod {

    void refund(double amount);
}
```
A class implementing RefundablePayment must implement both methods:
```java
class CardPayment implements RefundablePayment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment processed");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund processed");
    }
}
```

Q.6: Can a class implement multiple interfaces?

Answer:

Yes. This is one of the most important features of interfaces
```java
interface Trackable {

    void trackOrder();
}

interface Cancellable {

    void cancelOrder();
}

class OnlineOrder implements Trackable, Cancellable {

    @Override
    public void trackOrder() {
        System.out.println("Tracking order");
    }

    @Override
    public void cancelOrder() {
        System.out.println("Cancelling order");
    }
}
```
A class can extend only one class, but it can implement multiple interfaces.

This gives Java a way to support multiple inheritance of type and contracts without supporting multiple inheritance of classes.

Q.7: Can an abstract class implement an interface?

Answer:

Yes. It can implement some or none of the interface methods and remain abstract.

Q.8: Can an abstract class have both abstract and final methods?

Answer:

Yes, as separate methods. An abstract method cannot itself be final.

Q.9: What happens if two interfaces provide the same default method?

Answer:
The implementing class must resolve the conflict by overriding the method.

Q.10: Can an abstract class have a main method?

Answer:

Yes. The main() method can be static and can be executed as the program entry point even if its enclosing class is abstract.

Example:
```java
abstract class Demo {

    abstract void display();

    public static void main(String[] args) {

        System.out.println("Main method of abstract class");

        System.out.println("Program executed successfully");
    }
}
```


