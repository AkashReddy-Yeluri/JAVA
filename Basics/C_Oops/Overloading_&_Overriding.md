

## Method overloading rules

### Rule 1: Method names must be the same
```java
class OrderService {

    void processOrder(int orderId) {
        System.out.println("Processing order ID");
    }

    void processOrder(String orderNumber) {
        System.out.println("Processing order number");
    }
}
```
Valid overloading because both methods have the same name but different parameter types

### Rule 2: Parameter count can be different
```java
class OrderService {

    void calculatePrice(double price) {
        System.out.println(price);
    }

    void calculatePrice(double price, int quantity) {
        System.out.println(price * quantity);
    }
}
```
Valid

### Rule 3: Parameter types can be different
```java
class ProductSearch {

    void searchProduct(int productId) {
        System.out.println("Searching using product ID");
    }

    void searchProduct(String productName) {
        System.out.println("Searching using product name");
    }
}
```
Valid.

### Rule 4: Parameter order can be different
```java
class ShipmentService {

    void createShipment(String location, int quantity) {
        System.out.println("Location first");
    }

    void createShipment(int quantity, String location) {
        System.out.println("Quantity first");
    }
}
```
Valid.

The order of parameter types is different.

### Rule 5: Changing only the return type is not overloading
```java
class ProductService {

    int getProduct(int id) {
        return id;
    }

    double getProduct(int id) {
        return id;
    }
}
```
Invalid

Both methods have exactly the same parameter list.

Java cannot determine which method to call based only on the expected return type.

For example: `service.getProduct(101);`

Which method should Java execute?

There is no way to distinguish them using the method call.

**Note**: The return type is not part of a Java method signature for overloading.

### Rule 6: Changing parameter names is not overloading
```java
class ProductService {

    void updateProduct(int productId) {
    }

    void updateProduct(int id) {
    }
}
```
Invalid

Both methods have the same signature i.e. Parameter names do not matter.

### Rule 7: Changing access modifiers is not overloading
```java
class ProductService {

    public void updateProduct(int id) {
    }

    private void updateProduct(int id) {
    }
}
```
Changing public to private does not create a new overloaded method.

### Rule 8: Static methods can be overloaded
```java
class ProductUtility {

    static void displayProduct(int id) {
        System.out.println("Product ID: " + id);
    }

    static void displayProduct(String name) {
        System.out.println("Product Name: " + name);
    }
}
```
Static methods follow the same overloading rules as instance methods.

### Rule 9: Methods can be overloaded by changing varargs
```java
class OrderService {

    void addProducts(String product1) {
        System.out.println(product1);
    }

    void addProducts(String... products) {
        System.out.println(products.length);
    }
}
```
These declarations are allowed because their parameter types differ: String versus String[] (the type used by varargs).

However, calling: `addProducts("Laptop");`

will select the fixed-arity String method rather than the varargs method.

## Method overriding rules

### Rule 1: Inheritance is mandatory
A child class must inherit the method from its parent class or an applicable interface.
```java
class DeliveryService {

    void deliverOrder() {
        System.out.println("Standard delivery");
    }
}

class ExpressDelivery extends DeliveryService {

    @Override
    void deliverOrder() {
        System.out.println("Express delivery");
    }
}
```
Valid.

Without an inheritance relationship, this is not overriding.

### Rule 2: Method name must be the same
```java
class DeliveryService {

    void deliverOrder() {
        System.out.println("Standard delivery");
    }
}

class ExpressDelivery extends DeliveryService {

    @Override
    void deliverPackage() {
        System.out.println("Express delivery");
    }
}
```
Invalid with @Override `deliverPackage()` is a different method. It does not override `deliverOrder()`.

### Rule 3: Parameter list must be exactly the same
```java
class DeliveryService {

    void deliverOrder(int orderId) {
        System.out.println("Standard delivery");
    }
}

class ExpressDelivery extends DeliveryService {

    @Override
    void deliverOrder(String orderId) {
        System.out.println("Express delivery");
    }
}
```
This is not overriding. It is overloading in the child class.

The child method has a different parameter type.

### Rule 4: Return types must be the same or covariant
This is one of the most important interview topics.

#### Case A: Same return type
```java
class DeliveryService {

    String getDeliveryStatus() {
        return "Processing";
    }
}

class ExpressDelivery extends DeliveryService {

    @Override
    String getDeliveryStatus() {
        return "Out for delivery";
    }
}
```
Valid.

#### Case B: Covariant return type
Java allows a child method to return a more specific reference type than the parent method.
```java
class DeliveryDetails {
}

class ExpressDeliveryDetails extends DeliveryDetails {
}

class DeliveryService {

    DeliveryDetails getDetails() {
        return new DeliveryDetails();
    }
}

class ExpressDelivery extends DeliveryService {

    @Override
    ExpressDeliveryDetails getDetails() {
        return new ExpressDeliveryDetails();
    }
}
```
Valid

Why?

ExpressDeliveryDetails is a subclass of DeliveryDetails.

The child method returns a more specific type.

This is called a covariant return type.

Remember this rule:

Parent method:
```java
Animal getAnimal()
```

Child override:
```java
Dog getAnimal()
```

Valid if Dog extends Animal.

But this is invalid:
```java
// Parent
Number getPrice()

// Child
String getPrice()
```
String is not a subtype of Number.

**Note**: Covariant return types apply to reference types, not primitive types.

For example, a parent method returning int cannot be overridden with a child method returning long.

### Rule 5: Visibility cannot be reduced
A child class cannot make an overridden method less accessible than the parent method.

| Parent Visibility | Child Visibility | Allowed? |
|---|---|---|
| `public` | `public` | Yes |
| `public` | `protected` | No |
| `public` | `private` | No |
| `protected` | `protected` | Yes |
| `protected` | `public` | Yes |
| `protected` | `private` | No |
| Package-private | Package-private | Yes, same package |
| Package-private | `protected` | Yes, same package |
| Package-private | `public` | Yes, same package |

Example:
```java
class DeliveryService {

    public void deliverOrder() {
        System.out.println("Standard delivery");
    }
}

class ExpressDelivery extends DeliveryService {

    @Override
    protected void deliverOrder() {
        System.out.println("Express delivery");
    }
}
```
Compile-time error

Why?

The parent method is public, but the child method is only protected.

This reduces visibility.

Correct way:
```java
class ExpressDelivery extends DeliveryService {

    @Override
    public void deliverOrder() {
        System.out.println("Express delivery");
    }
}
```
Interview point: Visibility can be increased, but cannot be decreased.

Package-private overriding has an important package boundary detail: a package-private method is not inherited by a subclass in a different package, so a same-signature declaration there does not override that inaccessible method.

### Rule 6: Private methods cannot be overridden
```java
class DeliveryService {

    private void validateOrder() {
        System.out.println("Parent validation");
    }
}

class ExpressDelivery extends DeliveryService {

    void validateOrder() {
        System.out.println("Child validation");
    }
}
```
This code compiles, but the child method does not override the parent's private method.

Why?

Private methods are not inherited by child classes.

They are accessible only within the class in which they are declared.

### Rule 7: Final methods cannot be overridden
```java
class DeliveryService {

    final void deliverOrder() {
        System.out.println("Standard delivery");
    }
}

class ExpressDelivery extends DeliveryService {

    @Override
    void deliverOrder() {
        System.out.println("Express delivery");
    }
}
```
Compile-time error

The final keyword prevents overriding.

Why would we use it?

When a method's behavior must not be changed by subclasses.

### Rule 8: Static methods cannot be overridden
```java
class DeliveryService {

    static void serviceType() {
        System.out.println("Standard delivery service");
    }
}

class ExpressDelivery extends DeliveryService {

    static void serviceType() {
        System.out.println("Express delivery service");
    }
}
```
This code is valid, but it is not overriding.

It is called method hiding.
Let's see:
```java
public class Main {

    public static void main(String[] args) {

        DeliveryService service = new ExpressDelivery();

        service.serviceType();
    }
}
```
Output: Standard delivery service

Why?

Static methods are resolved using the reference type, not the actual object type.

Here:
- Reference type: DeliveryService
- Actual object type: ExpressDelivery
  Therefore, the parent static method is called.

Compare this with an instance method:
```java
class DeliveryService {

    void deliverOrder() {
        System.out.println("Standard delivery");
    }
}

class ExpressDelivery extends DeliveryService {

    @Override
    void deliverOrder() {
        System.out.println("Express delivery");
    }
}

DeliveryService service = new ExpressDelivery();
service.deliverOrder();
```
O/p: Express delivery

Because instance methods support runtime polymorphism.

### restrictions: overloading vs overriding

| Feature | Overloading | Overriding |
|---|---|---|
| Method name | Same | Same |
| Parameters | Must differ | Must be same |
| Inheritance | Not required | Required |
| Return type | Can differ if parameters differ | Same or covariant |
| Access modifier | Can differ | Cannot reduce visibility |
| Static methods | Can be overloaded | Hidden, not overridden |
| Private methods | Can be overloaded | Cannot be overridden |
| Final methods | Can be overloaded | Cannot be overridden |
| Constructors | Can be overloaded | Cannot be overridden |
| Polymorphism | Compile-time | Runtime |
| Method selection | Compiler | Runtime for overridden instance methods |

### Constructors: can they be overloaded and overridden?

#### Constructor overloading
Yes, constructors can be overloaded.
```java
class Order {

    int orderId;
    String customerName;

    Order() {
        System.out.println("Default constructor");
    }

    Order(int orderId) {
        this.orderId = orderId;
    }

    Order(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }
}
```
Valid.

#### Constructor overriding
No. Constructors cannot be overridden.

Why?
- Constructors are not inherited.
- They are used to initialize objects.
- A child object invokes its own constructor, which can invoke a parent constructor using super().

Example:
```java
class Order {

    Order() {
        System.out.println("Order constructor");
    }
}

class ExpressOrder extends Order {

    ExpressOrder() {
        System.out.println("ExpressOrder constructor");
    }
}
```
Output when creating an ExpressOrder:
```text
Order constructor
ExpressOrder constructor
```
This is constructor chaining, not constructor overriding.

