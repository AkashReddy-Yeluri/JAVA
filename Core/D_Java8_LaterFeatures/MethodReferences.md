## Method References

#### What is a method reference?
A method reference is a concise way to refer to an existing method or constructor when implementing a functional interface.

Instead of writing a lambda that simply calls an existing method, we can often refer to that method directly using the :: operator.

For example, suppose an order-processing application already has a validation method:
```java
class OrderValidator {

    static boolean isValidAmount(int amount) {
        return amount > 0;
    }
}
```
Using a lambda:
```java
Predicate<Integer> validAmount =
        amount -> OrderValidator.isValidAmount(amount);
```

Using a method reference:
```java
Predicate<Integer> validAmount =
        OrderValidator::isValidAmount;
```

Both can be invoked in the same way:
```java
System.out.println(validAmount.test(500)); // true
System.out.println(validAmount.test(-50)); // false
```
The functional interface `Predicate<Integer>` expects a method that accepts an Integer and returns a boolean. Java can unbox the input to int for the referenced method.

The method reference does not call isValidAmount() immediately. It supplies behavior that will be executed when test() is invoked.

#### Lambda vs method reference

| Lambda expression                                | Method reference                  |
|--------------------------------------------------|-----------------------------------|
| `amount -> OrderValidator.isValidAmount(amount)` | `OrderValidator::isValidAmount`   |
| `order -> order.getId()`                         | `Order::getId`                    |
| `message -> System.out.println(message)`          | `System.out::println`             |
| `() -> new Invoice()`                            | `Invoice::new`                    |

Each pair assumes a compatible target functional interface.

A method reference is especially useful when the lambda does nothing except forward its arguments to an existing method or construct an object.

#### Types of method references
There are four main categories, with array constructors

| Type                    | Syntax                      | Example                         |
|-------------------------|-----------------------------|---------------------------------|
| Static method           | `ClassName::staticMethod`    | `OrderValidator::isValidAmount` |
| Bound instance method   | `object::instanceMethod`     | `logger::log`                   |
| Unbound instance method | `ClassName::instanceMethod`  | `Order::getId`                  |
| Constructor             | `ClassName::new`             | `Invoice::new`                  |
| Array constructor       | `Type[]::new`                | `Order[]::new`                  |


The most important distinction is between bound and unbound instance references: where does the object on which the method is called come from? 
In a bound reference, we supply it when creating the reference. 
In an unbound reference, the functional interface supplies it as an argument when invoked.

1. Static method references
   
Syntax: ClassName::staticMethodName

Use this when the existing method belongs to a class rather than a particular object.
```java
import java.util.function.Function;

class OrderIdFormatter {

    static String normalize(String orderId) {
        return orderId.trim().toUpperCase(
                java.util.Locale.ROOT);
    }
}
```
```java
Function<String, String> normalizeId =
        OrderIdFormatter::normalize;

System.out.println(normalizeId.apply(" ord-1001 "));
// ORD-1001
```
How the arguments are mapped

| Functional interface               | Referenced method                          |
|------------------------------------|--------------------------------------------|
| `String apply(String value)`       | `static String normalize(String orderId)`  |
| Input: `String`                    | Parameter: `String`                         |
| Output: `String`                   | Return type: `String`                      |

We can also reference a static method with multiple parameters:
```java
import java.util.function.IntBinaryOperator;

class InventoryMath {
    static int remaining(int available, int sold) {
        return available - sold;
    }
}
```
```java
IntBinaryOperator remaining = InventoryMath::remaining;
System.out.println(remaining.applyAsInt(500, 75)); // 425
```
This example illustrates argument mapping

2. Bound instance method references
   
Syntax: objectReference::instanceMethodName

The reference is bound to a particular object. When the functional interface is invoked, Java calls the method on that object.
```java
import java.util.function.Consumer;

class AuditLogger {

    void log(String message) {
        System.out.println("AUDIT: " + message);
    }
}
```
```java
AuditLogger logger = new AuditLogger();

Consumer<String> audit = logger::log;

audit.accept("Order ORD-1001 approved");
// AUDIT: Order ORD-1001 approved
```
The Consumer supplies only the message. The receiver, logger, is already bound.

Referencing an enclosing instance
```java
class InvoiceService {

    void save(String invoiceId) {
        System.out.println("Saving " + invoiceId);
    }

    Consumer<String> saveAction() {
        return this::save;
    }
}
```
this::save refers to the current InvoiceService instance. 
Where valid, super::methodName can refer to a superclass implementation.

**_When is the object evaluated?_**

For a bound reference, the receiver expression is evaluated when the reference is created, not each time the functional method is called
```java
AuditLogger logger = new AuditLogger();
Consumer<String> audit = logger::log;

logger = new AuditLogger();

audit.accept("Payment received");
```
The reference still uses the original object. By contrast, a lambda that captures the local variable logger would not compile if that variable were reassigned.

A null receiver also matters:
```java
AuditLogger logger = null;

// Throws NullPointerException when creating the reference:
// Consumer<String> audit = logger::log;
```

3. Unbound instance method references

Syntax: ClassName::instanceMethodName

Here, we don't provide an object when creating the reference. 
The first argument of the functional interface supplies the receiver when invoked. Any remaining arguments are passed to the method.

```java
import java.util.function.Function;

class Order {
    private final String id;

    Order(String id) {
        this.id = id;
    }

    String getId() {
        return id;
    }
}
```

```java
Function<Order, String> extractId = Order::getId;

Order order = new Order("ORD-1001");
System.out.println(extractId.apply(order)); // ORD-1001
```

Equivalent lambda:
```java
Function<Order, String> extractId = order -> order.getId();
```
Although getId() takes no explicit parameters, the function takes an Order because it needs an object on which to invoke the method.

#### Bound vs unbound
| Feature            | Bound                              | Unbound                                   |
|--------------------|------------------------------------|-------------------------------------------|
| Syntax             | `order::meetsMinimum`               | `Order::meetsMinimum`                     |
| Receiver supplied  | At creation                        | At invocation                             |
| Example target     | `Predicate<Integer>`               | `BiPredicate<Order, Integer>`             |
| Equivalent lambda  | `min -> order.meetsMinimum(min)`    | `(order, min) -> order.meetsMinimum(min)` |

4. Constructor references

Syntax: ClassName::new

Here:
- ClassName represents the class whose object we want to create.
- :: is the method reference operator.
- new refers to the constructor of that class.

Important: A constructor reference does not create an object immediately. It creates a reference that can be used to invoke the constructor when the functional interface's abstract method is called.

Example:

Step 1: Create an Invoice class
```java
import java.util.function.Function;

class Invoice {
    private final String invoiceId;

    Invoice(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    String getInvoiceId() {
        return invoiceId;
    }
}
```
Here:
- Invoice is our class.
- Invoice(String invoiceId) is its constructor.
- The constructor accepts a String and initializes the invoice ID.

Step 2: Create a constructor reference
```java
Function<String, Invoice> createInvoice = Invoice::new;
```
Let's understand this:

`Function<T, R>` represents a function that accepts an input of type T and returns a result of type R.

Here:
- String = Input type.
- Invoice = Return type.
- Invoice::new = Reference to the Invoice constructor.

This means:

"Accept a String and create an Invoice object using that String."

Step 3: Call apply()
```java
Invoice invoice = createInvoice.apply("INV-1001");
```
What happens here?
- apply() receives "INV-1001".
- The constructor reference invokes the Invoice constructor.
- A new Invoice object is created.
- The newly created object is returned.

Step 4: Print the result
```java
System.out.println(invoice.getInvoiceId()); //INV-1001
```

Equivalent Lambda Expression

The constructor reference:
```java
Function<String, Invoice> createInvoice = Invoice::new;
```
Is equivalent to:
```java
Function<String, Invoice> createInvoice = id -> new Invoice(id);
```
Both do exactly the same thing.
