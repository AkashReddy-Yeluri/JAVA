## Ordering in Java Collections
Ordering means arranging elements according to a particular rule.

For example, consider an inventory application containing products:
```java
List<String> products = new ArrayList<>();

products.add("Keyboard");
products.add("Laptop");
products.add("Mouse");
```

We may want to arrange these products alphabetically:
```text
Keyboard
Laptop
Mouse
```
Or perhaps arrange product prices from lowest to highest:
```text
Mouse       ₹500
Keyboard    ₹1,500
Laptop      ₹60,000
```
Or arrange products by rating:
```text
Laptop       4.8
Keyboard     4.5
Mouse        4.1
```
These are different ordering rules.

Java primarily provides two interfaces to define ordering:
1. Comparable
2. Comparator

Before studying them, understand two important terms.
1. Natural ordering

Natural ordering is the default ordering associated with a class.

Examples:

| Data Type | Natural Ordering |
|---|---|
| `Integer` | Ascending numerical order |
| `Double` | Ascending numerical order |
| `String` | Lexicographical order |
| `Character` | Ascending Unicode value order |
| `LocalDate` | Chronological order (earliest to latest) |

```java
List<Integer> numbers = new ArrayList<>();

numbers.add(50);
numbers.add(10);
numbers.add(30);

Collections.sort(numbers);

System.out.println(numbers); //[10, 30, 50]
```
Java already knows how to compare Integer objects.

2. Custom ordering

Custom ordering means defining your own comparison rule.

For example:
- Products by price descending.
- Employees by salary ascending.
- Orders by order date.
- Products by rating, then price.
- Tasks by priority.

Java allows us to define these rules using Comparable or Comparator

### Comparable — defining natural ordering
Comparable is an interface from the `java.lang` package.

It defines the natural ordering of objects.

Its main method is:
```java
public interface Comparable<T> {
    int compareTo(T other);
}
```
The class itself implements Comparable and defines how its objects should be compared.

#### Why do we need Comparable?
Suppose we have a custom Product class:
```java
class Product {

    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }
}
```
Now create products:
```java
Product p1 = new Product(101, "Laptop", 60000);
Product p2 = new Product(102, "Mouse", 500);
Product p3 = new Product(103, "Keyboard", 1500);
```
Suppose we add them to a List:
```java
List<Product> products = new ArrayList<>();

products.add(p1);
products.add(p2);
products.add(p3);
```
Now lets try:
```java
Collections.sort(products);
```
This will not compile successfully because Java does not know how to compare two Product objects

**_Why?_**

Java knows how to compare integers and strings, but it does not automatically know whether one Product should come before another.

Should products be sorted by:
- Product ID?
- Product name?
- Price?
- Rating?
  
We need to define the default comparison rule.

#### Implementing Comparable
Suppose our requirement is to sort products by price in ascending order.
```java
class Product implements Comparable<Product> {

    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    @Override
    public int compareTo(Product other) {

        return Double.compare(this.price, other.price);
    }
}
```
Now:
```java
List<Product> products = new ArrayList<>();

products.add(new Product(101, "Laptop", 60000));
products.add(new Product(102, "Mouse", 500));
products.add(new Product(103, "Keyboard", 1500));

Collections.sort(products);
```
Result:
```text
Mouse       500
Keyboard    1500
Laptop      60000
```
Why does this work?

Because Product now tells Java how to compare itself with another Product using compareTo()

#### Understanding compareTo()
```java
this.compareTo(other)
```
It returns an integer.

The meaning is:

| Return Value | Meaning |
|---|---|
| Negative number | Current object comes before the other object. |
| Zero | Both objects are equal according to this ordering. |
| Positive number | Current object comes after the other object. |

Example:
```java
Integer first = 10;
Integer second = 20;

System.out.println(first.compareTo(second));
System.out.println(second.compareTo(first));
System.out.println(first.compareTo(10));
```
O/p:
```text
-1
1
0
```
The exact negative or positive integer is not important. Only its sign matters.

#### Visual understanding
Consider:
```java
this.price = 500;
other.price = 1500;
```

Calling:
```java
Double.compare(this.price, other.price);
```
returns a negative number.

Therefore:
```text
500 comes before 1500
```

For descending order:
```java
return Double.compare(other.price, this.price);
```

Now:
```text
1500 comes before 500
```
**_Note_**: Reversing the arguments reverses the ordering.

### Implementing Comparable using different fields
Implementing Comparable using different fields

1. Sorting by employee ID
```java
class Employee implements Comparable<Employee> {

    int employeeId;
    String employeeName;
    double salary;

    Employee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.employeeId, other.employeeId);
    }
}
```
This defines employee ID ascending as the natural ordering.

2. Sorting by name
```java
@Override
public int compareTo(Employee other) {
    return this.employeeName.compareTo(other.employeeName);
}
```
This uses String's natural ordering.

3. Sorting by salary descending
```java
@Override
public int compareTo(Employee other) {
    return Double.compare(other.salary, this.salary);
}
```

### Comparator — defining custom ordering
Comparator is an interface from the` java.util` package.

It allows us to define an external or custom comparison rule without modifying the original class.

Its main method is:
```java
public interface Comparator<T> {
    int compare(T first, T second);
}
```

#### Why do we need Comparator?
Consider our Product class:
```java
class Product {

    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }
}
```
Suppose we have three requirements:
1. Sort products by price.
2. Sort products by name.
3. Sort products by product ID.
   
If we use Comparable, we need to select one natural ordering inside Product.

But what if different parts of our application need different sorting rules?

For example:
- Product catalogue: alphabetical order.
- Discount report: price descending.
- Inventory report: product ID ascending.

We can define separate Comparators for these requirements

#### Creating a Comparator using a separate class
```java
import java.util.Comparator;

class ProductPriceComparator implements Comparator<Product> {

    @Override
    public int compare(Product first, Product second) {

        return Double.compare(first.price, second.price);
    }
}
```
Use it:
```java
List<Product> products = new ArrayList<>();

products.add(new Product(101, "Laptop", 60000));
products.add(new Product(102, "Mouse", 500));
products.add(new Product(103, "Keyboard", 1500));

Collections.sort(products, new ProductPriceComparator());
```
Output:
```java
Mouse       500
Keyboard    1500
Laptop      60000
```
The Product class does not need to implement Comparable.

The comparison rule is provided separately.

#### Comparator for descending price
```java
class ProductPriceDescendingComparator
        implements Comparator<Product> {

    @Override
    public int compare(Product first, Product second) {

        return Double.compare(second.price, first.price);
    }
}
```
Use:
```java
Collections.sort(
    products,
    new ProductPriceDescendingComparator()
);
```
O/p:
```text
Laptop      60000
Keyboard    1500
Mouse       500
```

#### Comparator for product name
```java
class ProductNameComparator implements Comparator<Product> {

    @Override
    public int compare(Product first, Product second) {

        return first.productName.compareTo(second.productName);
    }
}
```
Now we can sort the same Product objects using different rules without modifying Product itself

#### Comparable vs Comparator
| Feature | Comparable | Comparator |
|---|---|---|
| Package | `java.lang` | `java.util` |
| Method | `compareTo()` | `compare()` |
| Comparison | Current object with another object | Two supplied objects |
| Definition | Inside the class being compared | Usually outside the class |
| Purpose | Defines natural ordering | Defines custom ordering |
| Number of rules | Usually one natural ordering | Multiple ordering rules possible |
| Modification to original class | Required to implement `Comparable` | Not required |
| Functional interface | Yes | Yes |


### Example side by side

Comparable:
```java
class Product implements Comparable<Product> {

    double price;

    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }
}
```
Comparator:
```java
Comparator<Product> priceComparator =
        new Comparator<Product>() {

    @Override
    public int compare(Product first, Product second) {
        return Double.compare(first.price, second.price);
    }
};
```

### When should you use which?
Use Comparable when:
- The class has a meaningful default ordering.
- You own or can modify the class.
- You want the ordering to be naturally associated with that class.
  
Use Comparator when:
- You need multiple sorting rules.
- You cannot modify the original class.
- Sorting rules are specific to a particular operation.
- You want to configure ordering externally.

### Comparator using Lambda Expressions
Since Comparator is a functional interface, we can implement it using a lambda expression.

Instead of writing:
```java
Comparator<Product> priceComparator =
        new Comparator<Product>() {

    @Override
    public int compare(Product first, Product second) {
        return Double.compare(first.price, second.price);
    }
};
```
We can write:
```java
Comparator<Product> priceComparator =
        (first, second) -> Double.compare(first.price, second.price);
```
Use it:
```java
products.sort(priceComparator);
```
This is shorter and commonly used in modern Java applications.

#### Sorting by price ascending
```java
products.sort(
    (first, second) ->
        Double.compare(first.price, second.price)
);
```
#### Sorting by price descending
```java
products.sort(
    (first, second) ->
        Double.compare(second.price, first.price)
);
```

#### Sorting by name
```java
products.sort(
    (first, second) ->
        first.productName.compareTo(second.productName)
);
```

#### Sorting by product ID
```java
products.sort(
    (first, second) ->
        Integer.compare(first.productId, second.productId)
);
```
The comparison logic is exactly the same. Only the syntax changes.

### Important Comparator utility methods
Java provides several useful static and default methods in Comparator.

These are particularly important for writing clean sorting logic.
1. `Comparator.comparing()`

This method creates a Comparator based on a selected property.

For example:
```java
products.sort(
    Comparator.comparing(product -> product.price)
);
```
It sorts by price in ascending order.

A more explicit version using a method reference is possible when a suitable getter exists:
```java
products.sort(
    Comparator.comparingDouble(Product::getPrice)
);
```
comparing() is useful for properties whose extracted values implement Comparable.

For primitive numeric properties, comparingInt(), comparingLong() and comparingDouble() are useful alternatives.

2. `Comparator.comparingInt()`
```java
products.sort(
    Comparator.comparingInt(product -> product.productId)
);
```
Sorts by product ID ascending.

3. `Comparator.comparingDouble()`
```java
products.sort(
    Comparator.comparingDouble(product -> product.price)
);
```
Sorts by price ascending.

4. `reversed()`

Reverses the ordering of an existing Comparator.
```java
Comparator<Product> priceAscending = Comparator.comparingDouble(product -> product.price);

Comparator<Product> priceDescending = priceAscending.reversed();
```
Then:
```java
products.sort(priceDescending);
```

5.` thenComparing()`

This is very important when sorting by multiple fields.

Suppose two products have the same price.

We want:
1. Price ascending.
2. If prices are equal, product name ascending
 
```java
Comparator<Product> productComparator = Comparator.comparingDouble((Product p) -> p.price)
        .thenComparing(p -> p.productName);
```
Now the sorting logic is:
```text
First compare price.
       |
       |-- Different → use price ordering.
       |
       |-- Equal → compare product names.
```
Example:

| Product | Price |
|---|---:|
| Mouse | 500 |
| Wireless Mouse | 500 |
| Keyboard | 1500 |
| Laptop | 60000 |

For the two products costing 500, alphabetical name ordering decides their relative position

#### Multiple fields using thenComparing()
Suppose an employee report requires:
1. Department ascending.
2. Salary descending.
3. Employee name ascending.

```java
Comparator<Employee> employeeComparator =
        Comparator.comparing((Employee e) -> e.department)
                  .thenComparing(
                      Comparator.comparingDouble(
                          (Employee e) -> e.salary
                      ).reversed()
                  )
                  .thenComparing(e -> e.employeeName);
```

#### nullsFirst() and nullsLast()

What if a property contains null?

For example:
```java
Laptop
Keyboard
null
Mouse
```
A normal String comparison cannot compare a null name.

We can define the null handling explicitly:
```java
Comparator<Product> nameComparator =
        Comparator.comparing(
            (Product p) -> p.productName,
            Comparator.nullsFirst(Comparator.naturalOrder())
        );
```
Here, products with null names come first.

To place them last:
```java
Comparator<Product> nameComparator =
        Comparator.comparing(
            (Product p) -> p.productName,
            Comparator.nullsLast(Comparator.naturalOrder())
        );
```
**Important distinction**: These methods handle null values in the extracted property. They do not automatically make a Comparator safe when the Product object itself is null.


#### naturalOrder() and reverseOrder()
For types that implement Comparable:
```java
Comparator<Integer> ascending =
        Comparator.naturalOrder();

Comparator<Integer> descending =
        Comparator.reverseOrder();
```
Example:

```java
List<Integer> numbers =
        new ArrayList<>(List.of(50, 10, 30));

numbers.sort(Comparator.naturalOrder());
System.out.println(numbers); // [10, 30, 50]

numbers.sort(Comparator.reverseOrder());
System.out.println(numbers); // [50, 30, 10]
```

### Comparator method revision

| Method | Purpose |
|---|---|
| `comparing()` | Compare using a `Comparable` property. |
| `comparingInt()` | Compare using an `int` property. |
| `comparingLong()` | Compare using a `long` property. |
| `comparingDouble()` | Compare using a `double` property. |
| `thenComparing()` | Add a secondary comparison when the primary comparison returns zero. |
| `reversed()` | Reverse the ordering. |
| `naturalOrder()` | Create a Comparator using natural ascending order. |
| `reverseOrder()` | Create a Comparator using reverse natural order. |
| `nullsFirst()` | Place null values before non-null values. |
| `nullsLast()` | Place null values after non-null values. |

### Sorting collections in Java
Now that we understand Comparable and Comparator, let's see where and how we use them.

#### `Collections.sort()`

This is a static utility method from the Collections class.

Natural ordering:
```java
List<Integer> numbers =
        new ArrayList<>(List.of(40, 10, 30, 20));

Collections.sort(numbers);

System.out.println(numbers); //[10, 20, 30, 40]
```

Using a Comparator:
```java
Collections.sort(numbers, Comparator.reverseOrder());

System.out.println(numbers); //[40, 30, 20, 10]
```

#### `List.sort()`
A List also provides its own sorting method.
```java
numbers.sort(Comparator.naturalOrder());
```
Custom ordering:
```java
numbers.sort(Comparator.reverseOrder());
```
For most modern application code, list.sort(comparator) is a convenient approach

#### `Stream.sorted()`
Streams also support sorting.
```java
List<Integer> sortedNumbers =
        numbers.stream()
               .sorted()
               .toList();
```

With Comparator:
```java
List<Product> sortedProducts =
        products.stream()
                .sorted(
                    Comparator.comparingDouble(p -> p.price)
                )
                .toList();
```
Important distinction:
- List.sort() sorts the existing list.
- Collections.sort() sorts the supplied list.
- Stream.sorted() produces a sorted stream; collecting it produces a result list without sorting the original list.

For Stream.toList(), the returned list is unmodifiable.

### Sorting method comparison
| Method | Sorting Behaviour | Changes Original List? |
|---|---|---|
| `Collections.sort(list)` | Natural ordering | Yes |
| `Collections.sort(list, comparator)` | Custom ordering | Yes |
| `list.sort(comparator)` | Custom ordering | Yes |
| `stream.sorted()` | Natural ordering | No |
| `stream.sorted(comparator)` | Custom ordering | No |


### How ordering works in TreeSet
Remember:
- HashSet uses hashing to identify duplicate elements.
- TreeSet uses ordering and comparison to determine where elements belong.

TreeSet stores elements in sorted order

Internally, TreeSet is backed by a TreeMap, which uses a Red-Black Tree

#### TreeSet with natural ordering
```java
TreeSet<Integer> numbers = new TreeSet<>();

numbers.add(50);
numbers.add(10);
numbers.add(30);
numbers.add(20);

System.out.println(numbers); //[10, 20, 30, 50]
```
Integer already implements Comparable, so TreeSet can use its natural ordering

#### TreeSet with custom Comparator
Suppose we want products sorted by price descending

```java
TreeSet<Product> products =
        new TreeSet<>(
            Comparator.comparingDouble(
                (Product p) -> p.price
            ).reversed()
        );

products.add(new Product(101, "Laptop", 60000));
products.add(new Product(102, "Mouse", 500));
products.add(new Product(103, "Keyboard", 1500));
```
The TreeSet maintains this order automatically:
```text
Laptop       60000
Keyboard     1500
Mouse        500
```
We don't need to call Collections.sort() after every insertion.

#### What happens when compare() returns zero?
Consider:
```java
TreeSet<Product> products =
        new TreeSet<>(
            Comparator.comparingDouble(
                (Product p) -> p.price
            )
        );

products.add(new Product(101, "Laptop", 60000));
products.add(new Product(102, "Gaming Laptop", 60000));
```
Both products have the same price.

The Comparator compares only price.

Therefore:

```text
Double.compare(60000, 60000)
```
returns zero.

What happens?

**_TreeSet treats the second element as a duplicate according to its ordering and does not add it_**

The second product is not inserted, even though its product ID and name are different.

Result:
```text
[Laptop - 60000]
```

Why does this happen?

TreeSet uses the comparison result to determine whether two elements are equivalent for set membership.

Its important rule is:
```text
compare(first, second) == 0
             |
             v
TreeSet considers them equivalent
             |
             v
Second element is not added
```
This is different from HashSet, which primarily uses hashCode() and equals()

How do we fix it? because we lost a product here after comparison

If products with the same price must both be stored, include another field as a tie-breaker
```java
Comparator<Product> comparator =
        Comparator.comparingDouble((Product p) -> p.price)
                  .thenComparingInt(p -> p.productId);
```
Now:
- First compare price.
- If price is equal, compare product ID.
  
The two products can coexist because their product IDs differ.

### Comparable and TreeSet
The same rule applies when TreeSet uses Comparable.

Suppose:
```java
@Override
public int compareTo(Product other) {
    return Double.compare(this.price, other.price);
}
```
If two products have the same price, compareTo() returns zero.

TreeSet treats them as equivalent for insertion, even if equals() returns false.

Interview takeaway: TreeSet uniqueness is determined by its comparison ordering, not independently by equals().

For a well-behaved SortedSet, the ordering should ideally be consistent with equals. Otherwise, the set may behave differently from the general Set contract.

### How ordering works in TreeMap
TreeMap is a Map implementation that maintains its keys in sorted order.

It uses either:
- Natural ordering of keys through Comparable.
- A supplied Comparator.

```java
TreeMap<Integer, String> employees = new TreeMap<>();

employees.put(103, "Alice");
employees.put(101, "Bob");
employees.put(102, "Charlie");

System.out.println(employees); //{101=Bob, 102=Charlie, 103=Alice}
```
The keys are automatically sorted.

#### TreeMap with custom Comparator
```java
TreeMap<Integer, String> employees =
        new TreeMap<>(Comparator.reverseOrder());

employees.put(103, "Alice");
employees.put(101, "Bob");
employees.put(102, "Charlie");

System.out.println(employees); //{103=Alice, 102=Charlie, 101=Bob}
```

#### What happens when compare() returns zero in TreeMap?

Consider:
```java
TreeMap<Product, String> productMap =
        new TreeMap<>(
            Comparator.comparingDouble(
                (Product p) -> p.price
            )
        );

productMap.put(
    new Product(101, "Laptop", 60000),
    "Available"
);

productMap.put(
    new Product(102, "Gaming Laptop", 60000),
    "Out of stock"
);
```
Both keys have the same comparison value.

TreeMap treats them as the same key for ordering purposes.

The second put() replaces the value associated with the existing key.

It does not create another mapping.

#### TreeSet vs TreeMap behaviour

| Situation | TreeSet | TreeMap |
|---|---|---|
| Comparison returns negative | Element is placed according to the defined ordering. | Entry is placed according to key ordering. |
| Comparison returns positive | Element is placed according to the defined ordering. | Entry is placed according to key ordering. |
| Comparison returns zero | New element is not added because it is considered a duplicate. | Existing mapping's value is replaced because the key is considered equivalent. |
| Comparison mechanism | `Comparable` / `Comparator` | `Comparable` / `Comparator` |

### Ordering in PriorityQueue

Now let's connect this topic with our earlier Queue lesson.

We previously studied:
- PriorityQueue fundamentals.
- Min-heap and max-heap.
- Internal array representation.
- Sift-up and sift-down.
- Heap operations and complexities.

We deliberately deferred custom-object ordering to this topic.

Let's complete that now.

#### Default PriorityQueue ordering
By default, PriorityQueue uses natural ordering.

For Integer:
```java
PriorityQueue<Integer> queue = new PriorityQueue<>();

queue.offer(50);
queue.offer(10);
queue.offer(30);
queue.offer(20);
```
Now:
```java
System.out.println(queue.poll());
System.out.println(queue.poll());
System.out.println(queue.poll());
System.out.println(queue.poll());
```
O/p:
```text
10
20
30
50
```
This is a min-heap.

#### PriorityQueue with reverse ordering
````java
PriorityQueue<Integer> queue =
        new PriorityQueue<>(Comparator.reverseOrder());

queue.offer(50);
queue.offer(10);
queue.offer(30);
queue.offer(20);
````
```text
50
30
20
10
```
Now it behaves as a max-heap.

#### PriorityQueue with custom objects
Suppose a task-management application has tasks with different priorities.
```java
class Task {

    int taskId;
    String taskName;
    int priority;

    Task(int taskId, String taskName, int priority) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return taskName + " - Priority " + priority;
    }
}
```
Requirement:
- Priority 1 is most important.
- Priority 2 is next.
- Priority 3 is less important.

Create a Comparator:
```java
Comparator<Task> taskComparator =
        Comparator.comparingInt(task -> task.priority);
```

Create the PriorityQueue:
```java
PriorityQueue<Task> tasks =
        new PriorityQueue<>(taskComparator);

tasks.offer(new Task(101, "Fix payment failure", 1));
tasks.offer(new Task(102, "Update product image", 3));
tasks.offer(new Task(103, "Resolve login issue", 2));
```
Now poll:
```java
while (!tasks.isEmpty()) {
    System.out.println(tasks.poll());
}
```
O/p:
```text
Fix payment failure - Priority 1
Resolve login issue - Priority 2
Update product image - Priority 3
```

**_Reverse task priority_**

Suppose a larger number represents higher priority.

We can use:
```java
Comparator<Task> taskComparator =
        Comparator.comparingInt(
            (Task task) -> task.priority
        ).reversed();
```
Now priority 3 is processed first.

#### Multiple-field ordering in PriorityQueue

Suppose tasks have:
- Priority.
- Creation time.
- Task ID.

Requirement:
1. Higher priority first.
2. If priority is equal, older task first.
3. If both are equal, smaller task ID first.

Assume lower numeric priority means higher importance, and createdAt is a LocalDateTime.
````java
Comparator<Task> taskComparator =
        Comparator.comparingInt((Task task) -> task.priority)
                  .thenComparing(task -> task.createdAt)
                  .thenComparingInt(task -> task.taskId);
````
This creates a clear multi-level ordering rule.

#### What happens when two PriorityQueue elements compare as zero?
Unlike TreeSet, PriorityQueue permits duplicate elements and does not remove an element merely because comparison returns zero.

For example:
```java
PriorityQueue<Integer> queue = new PriorityQueue<>();

queue.offer(10);
queue.offer(10);
queue.offer(20);

System.out.println(queue.size()); // 3
```
Both 10 values are stored.

For custom objects, if two tasks have the same priority, both remain in the queue.

However, their relative polling order is not guaranteed to be stable.

#### Is PriorityQueue iteration sorted?
No.

This is a very important interview trap.
```java
PriorityQueue<Integer> queue = new PriorityQueue<>();

queue.offer(40);
queue.offer(10);
queue.offer(30);
queue.offer(20);

System.out.println(queue);
```
Do not expect the printed order to be:
```text
[10, 20, 30, 40]
```
The internal representation is a heap, not a fully sorted array.

To obtain priority order, repeatedly use:
```java
while (!queue.isEmpty()) {
    System.out.println(queue.poll());
}
```

#### What if an object's priority changes after insertion?

Consider:
```java
Task taskA = new Task(101, "Payment issue", 1);
Task taskB = new Task(102, "Image update", 3);

PriorityQueue<Task> tasks =
        new PriorityQueue<>(
            Comparator.comparingInt(task -> task.priority)
        );

tasks.offer(taskA);
tasks.offer(taskB);
```
Now change:
```java
taskB.priority = 0;
```

We might expect taskB to become the highest-priority element.

But PriorityQueue does not automatically rebuild its heap when an object's comparison field changes.

The queue can now have an ordering inconsistent with the current object values.

**Safer approach**: Remove the object, modify its priority, and insert it again.
```java
tasks.remove(taskB);

taskB.priority = 0;

tasks.offer(taskB);
```
This restores the heap ordering.

Remember this interview point:

Do not mutate fields used for comparison while an object is stored in a TreeSet, TreeMap key, or PriorityQueue. Their internal ordering structures are not automatically rebuilt.

### Ordering contract and important rules

Java comparison logic must obey certain rules.

Writing a Comparator that returns negative, zero or positive values is not enough. The comparison must be consistent.

#### 1. Sign symmetry
if:
```java
compare(a, b) < 0
```
then:
```java
compare(b, a) > 0
```
Similarly, if comparison returns zero in one direction, it should return zero in the other direction.

#### 2. Transitivity

If:
```text
A < B
B < C
```
Then:
```text
A < C
```
The comparison must maintain a consistent ordering.

#### 3. Consistency of repeated comparisons
If neither object changes between comparisons, comparing the same two objects should give a consistent result.

#### 4. Consistency with equals
Ideally:
```java
compare(a, b) == 0
```
should mean:
```java
a.equals(b)
```
However, this consistency is not strictly required by the Comparator interface.

If comparison is inconsistent with equals, sorted collections such as TreeSet and TreeMap can behave unexpectedly compared with ordinary Set and Map expectations.

### Complexity of different ordering operations
| Operation | Typical Complexity |
|---|---|
| Sorting a List | O(n log n) |
| Comparing two objects | Depends on comparison logic |
| `TreeSet.add()` | O(log n) |
| `TreeSet.remove()` | O(log n) |
| `TreeSet.contains()` | O(log n) |
| `TreeMap.put()` | O(log n) |
| `TreeMap.get()` | O(log n) |
| `PriorityQueue.offer()` | O(log n) |
| `PriorityQueue.poll()` | O(log n) |
| `PriorityQueue.peek()` | O(1) |
| `PriorityQueue.contains()` | O(n) |
| `PriorityQueue.remove(Object)` | O(n) |

The complexity of comparison itself can add to the total cost. For example, comparing long strings can take more time than comparing integer IDs.

### Binary search and ordering
Binary search requires the list to be sorted according to the same ordering used for the search.

Example:
```java
List<Integer> numbers =
        new ArrayList<>(List.of(10, 20, 30, 40, 50));

int index = Collections.binarySearch(numbers, 30);

System.out.println(index); //2
```
For custom objects:
```java
Comparator<Product> priceComparator =
        Comparator.comparingDouble(p -> p.price);

products.sort(priceComparator);

int index = Collections.binarySearch(
    products,
    new Product(104, "Monitor", 10000),
    priceComparator
);
```
The Comparator used for binary search must match the list's sorting order.

If the list is not sorted according to that ordering, the result is undefined.

### Complete Comparable and Comparator examples
Let's bring the concepts together in one application-level example.

Suppose an inventory system needs to sort products in several ways.

Product class
```java

class Product {

    private final int productId;
    private final String productName;
    private final double price;
    private final int stockQuantity;

    public Product(
            int productId,
            String productName,
            double price,
            int stockQuantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    @Override
    public String toString() {
        return productName
                + " | Price: " + price
                + " | Stock: " + stockQuantity;
    }
}
```
Main class:
```java

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductSortingExample {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product(103, "Mouse", 500, 100));
        products.add(new Product(101, "Laptop", 60000, 15));
        products.add(new Product(102, "Keyboard", 1500, 40));
        products.add(new Product(104, "Monitor", 60000, 20));

        // 1. Sort by product ID
        products.sort(
            Comparator.comparingInt(Product::getProductId)
        );

        System.out.println("By ID:");
        products.forEach(System.out::println);

        // 2. Sort by price ascending
        products.sort(
            Comparator.comparingDouble(Product::getPrice)
        );

        System.out.println("\nBy price ascending:");
        products.forEach(System.out::println);

        // 3. Sort by price descending
        products.sort(
            Comparator.comparingDouble(Product::getPrice)
                      .reversed()
        );

        System.out.println("\nBy price descending:");
        products.forEach(System.out::println);

        // 4. Sort by price ascending,
        //    then product name ascending
        products.sort(
            Comparator.comparingDouble(Product::getPrice)
                      .thenComparing(Product::getProductName)
        );

        System.out.println("\nBy price and name:");
        products.forEach(System.out::println);

        // 5. Sort by stock quantity descending
        products.sort(
            Comparator.comparingInt(Product::getStockQuantity)
                      .reversed()
        );

        System.out.println("\nBy stock descending:");
        products.forEach(System.out::println);
    }
}
```
This example demonstrates how the same collection of objects can be sorted using different comparison rules without modifying the Product class.

