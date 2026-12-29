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
partitioningBy() divides a stream into exactly two groups based on a predicate:
- true – elements satisfying the condition.
- false – elements not satisfying the condition.

Syntax:
```java
Collectors.partitioningBy(predicate)
```
The result is always a:
```java
Map<Boolean, List<T>>
```

Example: Partition orders by whether they are high-value orders

Let's consider orders worth at least ₹5,000 as high-value orders.
```java
Map<Boolean, List<Order>> partitionedOrders =
    orders.stream()
          .collect(Collectors.partitioningBy(
              order -> order.getAmount() >= 5000
          ));
```
Conceptual result:
```java
{
    true  = [Order 101, Order 103],
    false = [Order 102, Order 104, Order 105]
}
```
Access each partition:
```java
List<Order> highValueOrders = partitionedOrders.get(true);

List<Order> regularOrders = partitionedOrders.get(false);
```

partitioningBy() with downstream collectors

We can calculate a count for each partition.
```java
Map<Boolean, Long> orderCount =
    orders.stream()
          .collect(Collectors.partitioningBy(
              order -> order.getAmount() >= 5000,
              Collectors.counting()
          ));
```
Result:
```java
{
    true=2,
    false=3
}
```

### groupingBy() vs partitioningBy()

| `groupingBy()`                           | `partitioningBy()`                     |
|------------------------------------------|----------------------------------------|
| Can create multiple groups               | Creates exactly two groups             |
| Uses a classifier function               | Uses a predicate                        |
| Key can be a String, Integer, enum, etc. | Key is Boolean                         |
| Example: Group by order status           | Example: High-value vs regular orders  |

When should we use which?
- Use groupingBy() when there are multiple possible categories.
- Use partitioningBy() when the requirement is a true/false division

### mapping() – Transform elements while collecting

What is mapping()?

mapping() is a downstream collector that transforms each element before passing it to another collector.

Syntax:
```java
Collectors.mapping(
    mapperFunction,
    downstreamCollector
)
```
Example: Group orders by status but collect only order IDs

Without mapping():
```java
Map<String, List<Order>> result =
    orders.stream()
          .collect(Collectors.groupingBy(Order::getStatus));
```

With mapping():
```java
Map<String, List<Integer>> orderIdsByStatus =
    orders.stream()
          .collect(Collectors.groupingBy(
              Order::getStatus,
              Collectors.mapping(
                  Order::getId,
                  Collectors.toList()
              )
          ));
```

Output:
```text
{
    PAID=[101, 103],
    PENDING=[102, 105],
    CANCELLED=[104]
}
```
_**Why is this useful?**_

We can group by one field while collecting another field.

This is very common when preparing reports and API response data.

### filtering() – Filter elements during collection
Collectors.filtering() is a downstream collector that filters elements before passing them to another collector.

It was introduced in Java 9, not Java 8.

Example: Count paid orders with an amount above ₹4,000 for each status
```java
Map<String, Long> result =
    orders.stream()
          .collect(Collectors.groupingBy(
              Order::getStatus,
              Collectors.filtering(
                  order -> order.getAmount() > 4000,
                  Collectors.counting()
              )
          ));
```
Conceptually, this first creates groups by status, then counts only qualifying orders within each group.

One important distinction:

Filtering before grouping:
```java
orders.stream()
      .filter(order -> order.getAmount() > 4000)
      .collect(Collectors.groupingBy(Order::getStatus));
```
This excludes groups that have no qualifying elements.

Filtering as a downstream collector:
```java
orders.stream()
      .collect(Collectors.groupingBy(
          Order::getStatus,
          Collectors.filtering(
              order -> order.getAmount() > 4000,
              Collectors.toList()
          )
      ));
```
This can retain a group with an empty list if that group existed in the original input.

That difference is particularly useful when generating reports where every category should be represented

### summarizingInt()/ summarizingLong()/ summarizingDouble()
Sometimes we need several statistics together:
- Count
- Sum
- Minimum
- Maximum
- Average

Instead of writing separate collectors for each statistic, Java provides summarizing collectors.

Example: Generate order amount statistics
```java
DoubleSummaryStatistics statistics =
    orders.stream()
          .collect(Collectors.summarizingDouble(
              Order::getAmount
          ));
```
We can access:
```java
System.out.println(statistics.getCount());
System.out.println(statistics.getSum());
System.out.println(statistics.getMin());
System.out.println(statistics.getMax());
System.out.println(statistics.getAverage());
```

For our sample data:

| Statistic | Result |
|-----------|--------|
| Count     | 5      |
| Sum       | 21,000 |
| Minimum   | 2,000  |
| Maximum   | 7,000  |
| Average   | 4,200  |


The other variations are:
- summarizingInt() returns IntSummaryStatistics.
- summarizingLong() returns LongSummaryStatistics.
- summarizingDouble() returns DoubleSummaryStatistics.

### collectingAndThen() – Apply a final transformation

What is collectingAndThen()?

It performs a collection operation and then applies another function to the completed result.

Syntax:
```java
Collectors.collectingAndThen(
    downstreamCollector,
    finishingFunction
)
```

Example: Collect unique order IDs and make the list unmodifiable
```java
List<Integer> orderIds =
    orders.stream()
          .map(Order::getId)
          .collect(Collectors.collectingAndThen(
              Collectors.toList(),
              Collections::unmodifiableList
          ));
```
The resulting list cannot be modified. if we try to do
```java
orderIds.add(106);
```
we will get UnsupportedOperationException

Other useful scenarios include:
- Collecting values and calculating a final summary.
- Collecting a set and converting it into another data structure.
- Collecting a list and exposing an unmodifiable view.

