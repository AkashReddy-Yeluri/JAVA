## Advance Collectors in Java

In Java Stream API, collectors help us accumulate stream elements into useful results.

Basic collectors include:
- toList() – collect elements into a list.
- toSet() – collect unique elements into a set.
- toMap() – collect elements into a map.

Advanced collectors allow us to perform operations such as:
- Grouping records based on a field.
- Partitioning records into two categories.
- Calculating totals and averages.
- Finding minimum and maximum values.
- Performing multiple levels of grouping.
- Transforming grouped results.

**_Application scenario_**: Imagine an e-commerce application containing thousands of orders. We need reports such as:
- Total revenue by order status.
- Number of orders handled by each customer.
- Paid vs unpaid orders.
- Average order value by payment method.
- Highest-value order in each city.

Advanced collectors make these operations much easier.

### groupingBy() – Group elements based on a condition
What is groupingBy()?

Collectors.groupingBy() groups stream elements based on a classifier function

Syntax:
```java
Collectors.groupingBy(classifier)
```

It returns a Map<K, List<T>> by default:
- K – grouping key.
- T – original element type.

Example: Group orders by status

Assume we have this Order class:
```java
class Order {
    private int id;
    private String customerName;
    private String status;
    private double amount;

    public Order(int id, String customerName, String status, double amount) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }
}
```
Sample data:
```java
List<Order> orders = Arrays.asList(
    new Order(101, "Bob", "PAID", 5000),
    new Order(102, "Alice", "PENDING", 3000),
    new Order(103, "Bob", "PAID", 7000),
    new Order(104, "Alice", "CANCELLED", 2000),
    new Order(105, "Charlie", "PENDING", 4000)
);
```
Group orders by status:
```java
Map<String, List<Order>> ordersByStatus =
    orders.stream()
          .collect(Collectors.groupingBy(Order::getStatus));
```
Conceptual result:
```text
{
    PAID      = [Order 101, Order 103],
    PENDING   = [Order 102, Order 105],
    CANCELLED = [Order 104]
}
```
How it works:
1. orders.stream() creates a stream of orders.
2. groupingBy(Order::getStatus) extracts the status from each order.
3. Orders with the same status are placed into the same group.
4. collect() produces a map.

#### groupingBy() with downstream collectors
This is where groupingBy() becomes particularly powerful

Instead of collecting a list of orders for each group, we can directly calculate a result for every group

Example: Count orders in each group – counting()
```java
Map<String, Long> orderCountByStatus =
    orders.stream()
          .collect(Collectors.groupingBy(
              Order::getStatus,
              Collectors.counting()
          ));
```
Output:
```text
{
    PAID=2,
    PENDING=2,
    CANCELLED=1
}
```
Notice the result type:
```text
Map<String, Long>
```
Why Long? Because Collectors.counting() returns a Long

#### Calculate total revenue per status – summingDouble()
```java
Map<String, Double> revenueByStatus =
    orders.stream()
          .collect(Collectors.groupingBy(
              Order::getStatus,
              Collectors.summingDouble(Order::getAmount)
          ));
```
O/p:
```java
{
    PAID=12000.0,
    PENDING=7000.0,
    CANCELLED=2000.0
}
```

#### Calculate average order amount – averagingDouble()
```java
Map<String, Double> averageAmountByStatus =
    orders.stream()
          .collect(Collectors.groupingBy(
              Order::getStatus,
              Collectors.averagingDouble(Order::getAmount)
          ));
```
Output:
```text
{
    PAID=6000.0,
    PENDING=3500.0,
    CANCELLED=2000.0
}
```
Other variations:
- averagingInt()
- averagingLong()
- averagingDouble()

#### Get minimum and maximum – minBy() and maxBy()
```java
Map<String, Optional<Order>> highestOrderByStatus =
    orders.stream()
          .collect(Collectors.groupingBy(
              Order::getStatus,
              Collectors.maxBy(
                  Comparator.comparingDouble(Order::getAmount)
              )
          ));
```
O/p:
```text
{
    PAID=Optional[Order 103],
    PENDING=Optional[Order 105],
    CANCELLED=Optional[Order 104]
}
```
Why does the result contain Optional<Order>?

Because maxBy() returns an Optional to represent the possibility of no maximum element in an empty input.

We can use minBy() in the same way:
```java
Collectors.minBy(
    Comparator.comparingDouble(Order::getAmount)
)
```
Interview point: minBy() and maxBy() are useful when we want the actual object, not just its minimum or maximum numeric value.

### partitioningBy() – Divide elements into two groups



