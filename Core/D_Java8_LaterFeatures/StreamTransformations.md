## Stream transformations

A stream transformation processes elements from a source and produces another stream. It does not normally modify the original collection.

For example, imagine an e-commerce application that needs to retrieve the IDs of paid orders, remove duplicates, and return them as a list.

```java
List<Integer> paidOrderIds = orders.stream()
        .filter(order -> order.isPaid())
        .map(order -> order.getId())
        .distinct()
        .collect(Collectors.toList());
```
![img.png](StreamTransformation.png)

| Operation    | Purpose                  | Output elements             |
|--------------|--------------------------|-----------------------------|
| `map()`      | Convert each element     | One per input               |
| `flatMap()`  | Convert and flatten      | Zero, one or many per input |
| `filter()`   | Select matching elements | Zero or one per input       |
| `distinct()` | Remove duplicates        | At most the original count  |

1. map() – One-to-one transformation

What is map()?
   
map() applies a function to each element and returns a new stream containing the transformed values.

Method signature:
```java
<R> Stream<R> map(Function<? super T, ? extends R> mapper);
```

- T is the input element type.
- R is the output element type.
- Function accepts an input and returns a result.
- map() is an intermediate, stateless, lazy operation

The input and output types may be different or the same.

Example 1: Convert product objects into product names
```java
import java.util.*;
import java.util.stream.Collectors;

class Product {
    private final String name;
    private final double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Monitor", 15000),
                new Product("Laptop", 65000),
                new Product("Mouse", 800)
        );

        List<String> productNames = products.stream()
                .map(Product::getName)
                .collect(Collectors.toList());

        System.out.println(productNames);
    }
}
```
```text
[Monitor, Laptop, Mouse]
```

The following two expressions are equivalent:
```java
.map(product -> product.getName())
.map(Product::getName)
```

Example 2: Transform values without changing the type
```java
List<String> statuses = Arrays.asList("paid", "pending", "shipped");

List<String> normalizedStatuses = statuses.stream()
        .map(String::toUpperCase)
        .collect(Collectors.toList());
```
Output: `[PAID, PENDING, SHIPPED]`

Here, the input and output types are both String.

#### Primitive mapping
Java also provides specialized mapping methods:

| Method          | Result         |
| --------------- | -------------- |
| `map()`         | `Stream<R>`    |
| `mapToInt()`    | `IntStream`    |
| `mapToLong()`   | `LongStream`   |
| `mapToDouble()` | `DoubleStream` |

```java
double total = products.stream()
        .mapToDouble(Product::getPrice)
        .sum();
```
Primitive streams avoid boxing each primitive value into a wrapper. For real monetary calculations, we prefer BigDecimal over double.

2. flatMap() – Flatten nested data

Why do we need flatMap()?

Consider an application where each order contains multiple items. We want a single list of all items across all orders.

If we use map() to retrieve each order's items, we get a stream of lists rather than a stream of individual items.

![img.png](FlatMap.png)

Method signature:
```java
<R> Stream<R> flatMap(
        Function<? super T, ? extends Stream<? extends R>> mapper
);
```
Unlike map(), the mapping function returns a stream. flatMap() combines those streams into one stream

Example 1: Retrieve all items from multiple orders
```java
import java.util.*;
import java.util.stream.Collectors;

class Order {
    private final int id;
    private final List<String> items;

    Order(int id, List<String> items) {
        this.id = id;
        this.items = items;
    }

    public int getId() {
        return id;
    }

    public List<String> getItems() {
        return items;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order(101, Arrays.asList("Laptop", "Mouse")),
                new Order(102, Arrays.asList("Monitor", "Keyboard")),
                new Order(103, Arrays.asList("Headphones"))
        );

        List<String> allItems = orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.toList());

        System.out.println(allItems);
    }
}
```
Output:
```text
[Laptop, Mouse, Monitor, Keyboard, Headphones]
```
What happens internally?
1. The stream reads an order.
2. getItems() returns its list of items.
3. .stream() converts that list into a stream.
4. flatMap() emits the items into the resulting stream.
5. The process repeats for the remaining orders.

If an order has an empty item list, it contributes no elements.

Example 2: What if we use map() instead?
```java
List<List<String>> nestedItems = orders.stream()
        .map(Order::getItems)
        .collect(Collectors.toList());
```
Output:
```text
[[Laptop, Mouse], [Monitor, Keyboard], [Headphones]]
```

#### map() vs flatMap()
| `map()`                            | `flatMap()`                                                |
|------------------------------------|------------------------------------------------------------|
| One output per input               | Zero or more outputs per input                             |
| Mapper returns a value             | Mapper returns a stream                                    |
| Can produce nested collections    | Flattens one level                                         |
| Extract an order ID                | Extract all items from orders                              |
| `Stream<List<String>>` is possible | Produces `Stream<String>` when flattening lists of strings |

3. filter() – Conditional selection

What is filter()?

filter() selects elements that satisfy a condition. It keeps an element when the predicate returns true and discards it when the predicate returns false.
```java
Stream<T> filter(Predicate<? super T> predicate);
```
A Predicate<T> accepts a value and returns a boolean.

Example 1: Filter products by price
```java
List<Product> expensiveProducts = products.stream()
        .filter(product -> product.getPrice() >= 10000)
        .collect(Collectors.toList());
```

Example 2: Combine multiple conditions

Suppose a product has a price and an availability flag.
```java
List<Product> eligibleProducts = products.stream()
        .filter(product -> product.isAvailable()
                && product.getPrice() <= 20000)
        .collect(Collectors.toList());
```
We can also use separate filters:
```java
List<Product> eligibleProducts = products.stream()
        .filter(Product::isAvailable)
        .filter(product -> product.getPrice() <= 20000)
        .collect(Collectors.toList());
```
Both approaches are valid. Separate filters can improve readability when conditions are independently meaningful.

Example 3: Reusable predicates
```java
Predicate<Product> isAvailable = Product::isAvailable;

Predicate<Product> isAffordable =
        product -> product.getPrice() <= 20000;

List<Product> result = products.stream()
        .filter(isAvailable.and(isAffordable))
        .collect(Collectors.toList());
```

#### Useful predicate methods:
| Method     | Meaning                              |
|------------|--------------------------------------|
| `and()`    | Both conditions must be true         |
| `or()`     | At least one condition must be true  |
| `negate()` | Reverse the condition                |

4. distinct() – Remove duplicates

What is distinct()?

distinct() returns a stream containing unique elements
```java
Stream<T> distinct();
```

It is a stateful intermediate operation because it must keep track of elements already encountered.
```java
List<Integer> productIds = Arrays.asList(
        101, 102, 101, 103, 102, 104
);

List<Integer> uniqueIds = productIds.stream()
        .distinct()
        .collect(Collectors.toList());
```
Output: `[101, 102, 103, 104]`

For an ordered stream, distinct() preserves the first occurrence of each distinct element.

Example 1: Distinct strings
```java
List<String> categories = Arrays.asList(
        "Electronics", "Furniture", "Electronics"
);

List<String> uniqueCategories = categories.stream()
        .distinct()
        .collect(Collectors.toList());
```
Output: `[Electronics, Furniture]`

String equality is case-sensitive. "Laptop" and "laptop" are different values.

Example 2: Distinct custom objects

Suppose two product objects have the same product ID
```java
class Product {
    private final int id;
    private final String name;

    Product(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Product)) {
            return false;
        }

        Product other = (Product) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
```
```java
List<Product> products = Arrays.asList(
        new Product(101, "Monitor"),
        new Product(102, "Keyboard"),
        new Product(101, "Monitor")
);

long count = products.stream()
        .distinct()
        .count();

System.out.println(count); // 2
```
Without overriding equals() and hashCode(), separate instances would normally be treated as different objects even if their fields matched.

### Choosing the right operation order

| Requirement                         | Recommended order                     |
|-------------------------------------|---------------------------------------|
| Avoid transforming unwanted objects | `filter()` → `map()`                  |
| Filter individual nested items      | `flatMap()` → `filter()`              |
| Remove duplicates ignoring case     | Normalize with `map()` → `distinct()` |
| Sort only unique values             | `distinct()` → `sorted()`             |
| Find the first matching element     | `filter()` → `findFirst()`            |

