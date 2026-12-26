## Generic Fundamentals

### What are generics?
Generics allow classes, interfaces and methods to work with different types while providing compile-time type safety.

Instead of hardcoding a particular type or using Object everywhere, we can define a type parameter and let the caller specify the required type.

For example, consider an e-commerce application that processes:
- Customer orders.
- Refund requests.
- Payment transactions.

All three may require a common response structure containing a status, a message and some data. However, the type of data differs.

Without generics, we might create separate classes:
```java
class OrderResponse {
    private String message;
    private Order data;
}

class RefundResponse {
    private String message;
    private RefundRequest data;
}

class PaymentResponse {
    private String message;
    private PaymentTransaction data;
}
```
This creates unnecessary duplication.

With generics, we can create one reusable class:
```java
class ApiResponse<T> {
    private String message;
    private T data;
}
```

The caller decides what T represents
```java
ApiResponse<Order> orderResponse;
ApiResponse<RefundRequest> refundResponse;
ApiResponse<PaymentTransaction> paymentResponse;
```
The same class can represent multiple response types without sacrificing type safety

### Now you may ask why not simply use Object?
Before generics, reusable classes often used Object because every Java reference type can be assigned to it.

Consider a payment-processing application.
```java
class TransactionStore {

    private Object transaction;

    public void save(Object transaction) {
        this.transaction = transaction;
    }

    public Object get() {
        return transaction;
    }
}
```

Usage:
```java
TransactionStore store = new TransactionStore();

store.save("Payment successful");

Integer transactionId = (Integer) store.get();
```

This compiles, but at runtime it throws: `ClassCastException`

The compiler cannot guarantee that the stored object is an Integer.

There are three major problems:
1. Incorrect types can be stored.
2. Explicit casting is required.
3. Type-related errors may appear only at runtime.

Now consider the generic version:
```java
class TransactionStore<T> {

    private T transaction;

    public void save(T transaction) {
        this.transaction = transaction;
    }

    public T get() {
        return transaction;
    }
}
```

```java
TransactionStore<Long> store = new TransactionStore<>();

store.save(1001L);

Long transactionId = store.get();
```
This is correct

If we attempt:
```java
store.save("Payment successful");
```
The compiler rejects it because the store expects a Long

But we can also do like 
```java
TransactionStore<String> store = new TransactionStore<>();

store.save("Payment successful");

String transactionId = store.get();
```

| Feature                    | Using `Object` | Using generics |
|----------------------------|----------------|----------------|
| Reusability                | Yes            | Yes            |
| Compile-time type safety   | Limited        | Yes            |
| Explicit casting           | Often required | Usually unnecessary |
| Incorrect type detection   | Often at runtime | At compile time |
| API clarity                | Lower          | Higher         |

Generics provide reusable, type-safe code by allowing types to be supplied as parameters. They reduce explicit casting and catch many type mismatches at compile time.

### Type parameter vs type argument
Consider:
```java
class ApiResponse<T> {
}
```
Here, T is a type parameter: a placeholder declared by the class.

```java
ApiResponse<Order> response;
```
Here, Order is a type argument: the actual type supplied to that placeholder

### Common naming conventions:
| Symbol | Meaning                |
|--------|------------------------|
| `T`    | Type                   |
| `E`    | Element                |
| `K`    | Key                    |
| `V`    | Value                  |
| `R`    | Result or return type  |
| `N`    | Number                 |

These are conventions, not Java keywords. We can also use descriptive names such as TRequest and TResponse when an API has several type parameters.


### Generic types must be reference types
This is invalid:
```java
List<int> transactionIds;
```

This is valid:
```java
List<Integer> transactionIds;
```

Java generics do not accept primitive types as type arguments. Use wrapper types such as Integer, Long, Double and Boolean.

Autoboxing and unboxing allow convenient interaction with primitives, but the generic collection still stores references.

### Generic classes
A generic class declares one or more type parameters after its name. A type parameter is a placeholder for a type, not a field or a value.

```java
class Submission<T> {
    private T value;

    public Submission(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}
```
Here, T is the type parameter. It can be used for fields, constructor parameters, method parameters and return types.

```java
Submission<String> order = new Submission<>("ORD-101");

Submission<Integer> refundAmount = new Submission<>(1500);

String orderId = order.getValue();
Integer amount = refundAmount.getValue();
```
Submission<String> and Submission<Integer> are different parameterized types. 
Both use the same class definition, but the compiler checks each against its own type argument.

#### A practical example: application responses
An order API or a batch-processing service might return a result containing a status message and a payload. 
The payload could be an order, a refund or a list of invoices.

```java
class OperationResult<T> {
    private final boolean success;
    private final String message;
    private final T data;

    public OperationResult(
            boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }
}
```
Let's use it with a domain class:

```java
class Order {
    private final String id;

    public Order(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
```

```java
OperationResult<Order> result = new OperationResult<>(true, "Order created", new Order("ORD-101"));

if (result.isSuccess()) {
    Order order = result.getData();
    System.out.println(order.getId()); // ORD-101
}
```

The same result class can carry a list:
```java
List<Order> orders = Arrays.asList(
        new Order("ORD-101"),
        new Order("ORD-102"));

OperationResult<List<Order>> result = new OperationResult<>(true, "Orders found", orders);

List<Order> retrievedOrders = result.getData();
```
OperationResult<List<Order>> means the payload is a list of orders. The compiler checks both the outer result type and the element type of the list

### Generic classes with multiple type parameters
Use multiple parameters when the class has distinct roles that may vary independently. For example, a batch job can accept one type of input and produce another type of output.
```java
class JobResult<I, O> {
    private final I input;
    private final O output;

    public JobResult(I input, O output) {
        this.input = input;
        this.output = output;
    }

    public I getInput() {
        return input;
    }

    public O getOutput() {
        return output;
    }
}
```

```java
JobResult<String, Integer> result = new JobResult<>("orders.csv", 240);

String fileName = result.getInput();
Integer processedCount = result.getOutput();
```

The same class can represent a job that takes a batch ID and returns a report:
```java
JobResult<Long, String> report = new JobResult<>(42L, "Batch completed");
```
The order of the type arguments matters: the first corresponds to I, and the second to O.


### Generic methods
A generic method declares its own type parameter before the return type. It can belong to a non-generic class or to a generic class.

Suppose a service needs to retrieve the first item from a batch. The method should work for orders, invoice IDs and other types.

```java
class BatchUtils {
    public static <T> T first(List<T> items) {
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Batch is empty");
        }
        return items.get(0);
    }
}
```

```java
List<Order> orders = Arrays.asList(
        new Order("ORD-101"), new Order("ORD-102"));

Order firstOrder = BatchUtils.first(orders);

List<String> invoiceIds = Arrays.asList("INV-1", "INV-2");
String firstInvoiceId = BatchUtils.first(invoiceIds);
```

In `<T>` T first(List`<T>` items):
- `<T>` declares the method's type parameter
- The next T is the return type.
- List`<T>` is the parameter type.

Each call can use a different type. We don't need to make BatchUtils generic, and a static generic method can declare its own type parameter.

Generic method with two type parameters

A batch transformation may need to pair a source record with its generated reference:
```java
class JobUtils {
    public static <I, O> JobResult<I, O> result(
            I input, O output) {
        return new JobResult<>(input, output);
    }
}
```
```java
JobResult<String, Integer> job = JobUtils.result("orders.csv", 240);
```

The compiler infers the type arguments from the call. We can also supply them explicitly:
```java
JobResult<String, Integer> job = JobUtils.<String, Integer>result("orders.csv", 240);
```

### Generic class vs generic method
A generic class is useful when the object's state or behavior depends on a type. A generic method is useful when the type is needed only for an individual operation.

```java
class Container<T> {
    private final T value;

    public Container(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public <R> R echo(R message) {
        return message;
    }
}
```

```java
Container<Order> container = new Container<>(new Order("ORD-101"));

Order order = container.getValue();
String message = container.echo("Order processed");
Integer count = container.echo(12);
```
T is tied to the container's type argument. R is independent and is determined for each echo() call. Notice that getValue() uses a class type parameter but is not itself a generic method.

