## Iteration
Iteration means accessing elements of a collection one by one, usually until all elements have been processed.

Consider this collection:
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");
products.add("Monitor");
```

Iteration means visiting each element:
```text
Laptop
Keyboard
Mouse
Monitor
```
### Why do we need iteration?

Consider an application that stores employee records:

We might need to:
1. Print every employee.
2. Calculate the total salary.
3. Find employees whose salary exceeds ₹80,000.
4. Remove employees who are inactive.
5. Update an employee's department.

All these operations require some form of traversal.

### Iteration vs indexing
There are two common ways to traverse a List.

_Approach 1: Using indexes_
```java
for (int index = 0; index < products.size(); index++) {
    System.out.println(products.get(index));
}
```

_Approach 2: Using enhanced for loop_
```java
for (String product : products) {
    System.out.println(product);
}
```

The difference matters:

| Aspect | Index-Based Loop | Enhanced for Loop |
|---|---|---|
| Access | Uses index | Visits elements directly |
| Requires `get(index)` | Yes | No |
| Works with Set | No | Yes |
| Works with Queue | No | Yes |
| Best suited for | Index-based operations | Simple traversal |


**_Important performance detail:_**

Using an index-based loop with ArrayList is generally efficient because indexed access is O(1).

However, using the same approach with LinkedList can be inefficient because accessing an element by index takes O(n) in the worst case. Repeated indexed access can make a complete traversal O(n²).

For general collection traversal, an Iterator or enhanced for loop avoids this problem.

### The `Iterable` Interface
Before understanding Iterator, we need to understand Iterable.

Iterable is the interface that allows an object to be used in an enhanced for loop.

Its most important method is:
```java
Iterator<T> iterator();
```
Simplified hierarchy:
```text
Iterable
   |
   v
Collection
   |
   +-- List
   |
   +-- Set
   |
   +-- Queue
```

The Collection interface extends Iterable.

Therefore, implementations such as ArrayList, LinkedList, HashSet, TreeSet and ArrayDeque can be traversed using an enhanced for loop.

A Map does not implement Iterable directly. We will see how to iterate through Maps separately.

Example:
```java
List<String> products = List.of(
    "Laptop",
    "Keyboard",
    "Mouse"
);

Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {
    String product = iterator.next();
    System.out.println(product);
}
```
Here:
- iterator() creates an Iterator for the collection.
- hasNext() checks whether another element is available.
- next() retrieves the next element.

### The `Iterator` Interface
What is an Iterator?

An Iterator is an object that provides a standard way to traverse a collection one element at a time.

Instead of accessing elements through indexes, we use an Iterator to move through the collection.

The important methods are:

| Method | Purpose |
|---|---|
| `hasNext()` | Checks whether another element exists. |
| `next()` | Returns the next element. |
| `remove()` | Removes the last element returned by `next()`. |
| `forEachRemaining()` | Performs the specified action on all remaining elements. |

#### Understanding the Iterator cursor
Consider:
```java
List<String> products = List.of(
    "Laptop",
    "Keyboard",
    "Mouse"
);

Iterator<String> iterator = products.iterator();
```
Conceptually, the Iterator starts before the first element.

![img.png](Iterator.png)
The cursor is a conceptual explanation. The actual internal implementation differs between collection classes.

**_hasNext()_**

Checks whether another element is available.
```java
iterator.hasNext();
```
It returns:
- true if another element exists.
- false if iteration is complete.

It does not advance the Iterator.

**_next()_**

Returns the next element and advances the Iterator.
```java
String product = iterator.next();
```
If no elements remain, it throws:
```java
NoSuchElementException
```

**_remove()_**

Removes the last element returned by next().

We will discuss it below, very near below

Complete example
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");

Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    System.out.println(product);
}
```
O/p:
```text
Laptop
Keyboard
Mouse
```

#### Internal implementation differences
The Iterator interface defines the behaviour, but different collections implement it differently.

| Collection | General Traversal Mechanism |
|---|---|
| `ArrayList` | Uses an index-like cursor to access elements. |
| `LinkedList` | Traverses linked nodes. |
| `HashSet` | Traverses the underlying `HashMap` entries. |
| `TreeSet` | Traverses elements in sorted-tree order. |
| `ArrayDeque` | Traverses elements in deque order (front to rear). |
| `PriorityQueue` | Traverses its internal heap array; iteration is not in sorted order. |

Let's not assume all Iterators use the same internal data structure

### The `ListIterator` Interface

ListIterator is a specialized Iterator designed for Lists.

It supports:
- Forward traversal.
- Backward traversal.
- Reading the next and previous elements.
- Adding elements during iteration.
- Replacing elements during iteration.
- Removing elements during iteration.

Unlike Iterator, it supports bidirectional traversal.

#### Iterator vs ListIterator

| Feature | Iterator | ListIterator |
|---|---|---|
| Forward traversal | Yes | Yes |
| Backward traversal | No | Yes |
| `remove()` | Yes | Yes |
| `add()` | No | Yes |
| `set()` | No | Yes |
| Index information | No | Yes |
| Works with Set | Yes | No |
| Works with List | Yes | Yes |

#### Creating a ListIterator
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");

ListIterator<String> iterator = products.listIterator();
```

#### Important methods

| Method | Purpose |
|---|---|
| `hasNext()` | Checks whether a next element exists. |
| `next()` | Returns the next element. |
| `hasPrevious()` | Checks whether a previous element exists. |
| `previous()` | Returns the previous element. |
| `nextIndex()` | Returns the index of the next element. |
| `previousIndex()` | Returns the index of the previous element. |
| `remove()` | Removes the last element returned by `next()` or `previous()`. |
| `set(E e)` | Replaces the last element returned by `next()` or `previous()`. |
| `add(E e)` | Inserts an element at the current cursor position. |


**_Forward traversal_**
```java
ListIterator<String> iterator = products.listIterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

**_Backward traversal_**
```java
ListIterator<String> iterator =
        products.listIterator(products.size());

while (iterator.hasPrevious()) {
    System.out.println(iterator.previous());
}
```
Notice that we started the Iterator at products.size().

#### Understanding nextIndex() and previousIndex()
For the List:
```text
Index:     0          1          2
         Laptop    Keyboard    Mouse
```
At the beginning:
```java
iterator.nextIndex();     // 0
iterator.previousIndex(); // -1
```
After one call to next():
```java
iterator.nextIndex();     // 1
iterator.previousIndex(); // 0
```
The methods report positions relative to the cursor.

#### Using set()
Suppose we want to replace a product while iterating.
```java
ListIterator<String> iterator = products.listIterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        iterator.set("Mechanical Keyboard");
    }
}
```
The List becomes:
```text
Laptop
Mechanical Keyboard
Mouse
```

#### Using add()
```java
ListIterator<String> iterator = products.listIterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Laptop")) {
        iterator.add("Laptop Bag");
    }
}
```
The new element is inserted immediately before the next element that would be returned by next().

Result:
````text
Laptop
Laptop Bag
Keyboard
Mouse
````
add() does not make the newly inserted element the last element returned by next() or previous(). 
Consequently, we cannot immediately call set() or remove() on that 
inserted element without another successful traversal call.

### Enhanced For Loop
The enhanced for loop was introduced in Java 5.

Syntax:
```java
for (Type variable : collection) {
    // process element
}
```
Example:
```java
List<String> products = List.of(
    "Laptop",
    "Keyboard",
    "Mouse"
);

for (String product : products) {
    System.out.println(product);
}
```
#### How does it work internally?
For an object implementing Iterable, the compiler translates the enhanced for loop into code conceptually similar to:
```java
Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    System.out.println(product);
}
```
This is why we can use enhanced for loops with Lists and Sets even though they don't provide the same traversal mechanism internally.

For arrays, the compiler uses index-based traversal instead; arrays do not implement Iterable.


When should we use it?
Use enhanced for loops when:
- we only need to read elements.
- we don't need the element's index.
- we don't need backward traversal.
- we don't need to modify the collection structurally.

If we need controlled removal, use an Iterator.

### Different Ways to Iterate
Let's compare the commonly used approaches.

#### 1. Traditional for loop
```java
for (int index = 0; index < products.size(); index++) {
    System.out.println(products.get(index));
}
```
Useful when the index matters.

#### 2. Enhanced for loop
```java
for (String product : products) {
    System.out.println(product);
}
```
Useful for straightforward traversal.

#### 3. Iterator
```java
Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```
Useful when we need controlled removal during traversal.

#### 4. ListIterator
```java
ListIterator<String> iterator = products.listIterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```
Useful for bidirectional traversal and List modifications.

#### 5. forEach() method
The Iterable interface provides a forEach() method that accepts a Consumer.
```java
products.forEach(product -> {
    System.out.println(product);
});
```
We can also use a method reference:

```java
products.forEach(System.out::println);
```
A Consumer is a functional interface that accepts one argument and returns no result.

#### 6. Enumeration
Enumeration is a legacy interface used primarily with older Java collection classes such as Vector and Hashtable.

Important methods:

| Method | Purpose |
|---|---|
| `hasMoreElements()` | Checks whether another element exists. |
| `nextElement()` | Returns the next element. |

Example:
```java
Vector<String> products = new Vector<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");

Enumeration<String> enumeration = products.elements();

while (enumeration.hasMoreElements()) {
    System.out.println(enumeration.nextElement());
}
```
Unlike Iterator, Enumeration does not provide a remove() method.

### Iterating Through Maps
Why can't we directly use an enhanced for loop on a HashMap?

Because Map does not extend Collection or implement Iterable.

Instead, Map provides three important views:
- keySet() — a Set containing keys.
- values() — a Collection containing values.
- entrySet() — a Set containing key-value entries.

Consider:
```java
Map<Integer, String> products = new HashMap<>();

products.put(101, "Laptop");
products.put(102, "Keyboard");
products.put(103, "Mouse");
```

#### 1. Iterating using keySet()

```java
for (Integer productId : products.keySet()) {

    System.out.println(productId);
}
```
Use this when we need only keys.

#### 2. Iterating using values()
```java
for (String productName : products.values()) {

    System.out.println(productName);
}
```
Use this when we need only values.

#### 3. Iterating using entrySet()
```java
for (Map.Entry<Integer, String> entry : products.entrySet()) {

    System.out.println(
        entry.getKey() + " : " + entry.getValue()
    );
}
```
Use this when we need both key and value.

#### Why is entrySet() generally preferred when both are needed?
With keySet(), we would need to retrieve the value separately:
```java
for (Integer productId : products.keySet()) {

    String productName = products.get(productId);

    System.out.println(productId + " : " + productName);
}
```
With entrySet(), each entry already provides both key and value.

This avoids an additional Map lookup for each element.

#### 4. Using Iterator with entrySet()
```java
Iterator<Map.Entry<Integer, String>> iterator =
        products.entrySet().iterator();

while (iterator.hasNext()) {

    Map.Entry<Integer, String> entry = iterator.next();

    System.out.println(
        entry.getKey() + " : " + entry.getValue()
    );
}
```
This is particularly useful when we need to remove Map entries during iteration.

#### 5. Using Map.forEach()
```java
products.forEach((productId, productName) -> {

    System.out.println(
        productId + " : " + productName
    );
});
```
Here:
- productId receives the key.
- productName receives the value.

Map.forEach() is convenient for read-only traversal. Don't use it to structurally modify the same Map while traversing it.

#### Removal Rules During Iteration
Let's understand why direct removal is problematic.

Suppose we have:
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");
products.add("Monitor");
```
We want to remove "Keyboard".

Approach 1: Removing directly inside enhanced for loop
```java
for (String product : products) {

    if (product.equals("Keyboard")) {
        products.remove(product);
    }
}
```
This can throw: `ConcurrentModificationException`

Why?

The enhanced for loop uses an Iterator internally. But we are modifying the original collection directly through products.remove() rather than through that Iterator.

For ArrayList, removing an element structurally modifies its internal state and increments its modification count.

The Iterator detects that the collection's structural modification count no longer matches its expected modification count.

We will learn this deeply in IterationTerminology [Concurrent Modification](./IterationTerminology.md#what-is-concurrent-modification)

Approach 2: Using Iterator.remove()

This is the standard safe removal approach.
```java
Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        iterator.remove();
    }
}
```
Result:
```text
Laptop
Mouse
Monitor
```
Why does this work?

Because the Iterator itself performs the removal and updates its expected modification state.

#### Important Iterator removal rules
1. Call next() before calling remove().
2. sd cannot call remove() twice for the same successful next().
3. we cannot call remove() before the first next().
4. Calling remove() after iteration has finished is valid only if the last next() has not already been followed by remove() or an invalidating operation.
5. remove() removes the last element returned by next(), not the next element.

For example:
```java
Iterator<String> iterator = products.iterator();

iterator.remove(); // IllegalStateException
```
This throws IllegalStateException because next() has not been called.

Another example:
```java
Iterator<String> iterator = products.iterator();

iterator.next();

iterator.remove(); // Valid

iterator.remove(); // IllegalStateException
```
The second removal is invalid because another next() has not occurred.

Approach 3: Using `ListIterator.remove()`

For Lists, we can also use ListIterator.
```java
ListIterator<String> iterator = products.listIterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        iterator.remove();
    }
}
```
This is also safe.

Approach 4: Using removeIf()

Java 8 introduced removeIf() in the Collection interface.

It accepts a Predicate and removes elements matching the condition.

```java
products.removeIf(product -> product.equals("Keyboard"));
```
For more complex conditions:
```java
products.removeIf(product -> product.startsWith("M"));
```
This removes all products whose names start with "M".

A Predicate is a functional interface that accepts an argument and returns a boolean.

removeIf() is often the simplest option when we only need to remove elements matching a condition.

Approach 5: Using removeAll()
```java
products.removeAll(
    Arrays.asList("Keyboard", "Mouse")
);
```
This removes all matching elements from the collection.

### Comparing removal approaches
| Approach | Safe for Removal? | Best Use |
|---|---|---|
| `collection.remove()` inside enhanced for | No, generally unsafe | Avoid |
| `Iterator.remove()` | Yes | Controlled removal during Iterator traversal |
| `ListIterator.remove()` | Yes | Removal during List traversal |
| `removeIf()` | Yes | Predicate-based removal |
| `removeAll()` | Yes | Removing a known group of elements |

**Note**: removeIf() and removeAll() should generally be called outside an active traversal of the same collection. They are not a workaround for modifying a collection concurrently with an already-running Iterator.

### Iteration Behaviour Across Collections
Different collections have different traversal orders.

| Collection | Typical Iteration Order |
|---|---|
| `ArrayList` | Insertion/index order |
| `LinkedList` | Insertion order |
| `Vector` | Insertion order |
| `Stack` | Bottom to top |
| `HashSet` | No guaranteed order |
| `LinkedHashSet` | Insertion order |
| `TreeSet` | Sorted order |
| `ArrayDeque` | Head to tail |
| `LinkedList` as Deque | Head to tail |
| `PriorityQueue` | Heap-array traversal; not sorted order |
| `HashMap` | No guaranteed order |
| `LinkedHashMap` | Insertion order or access order, depending on configuration |
| `TreeMap` | Sorted key order |
| `Hashtable` | No guaranteed order |


Important: PriorityQueue is a common interview trap. Its Iterator does not return elements in priority order. Repeatedly calling poll() returns elements according to priority.

#### Safely Removing Entries from a Map
A Map is not directly iterable, so when we need to remove entries during traversal, we should obtain an Iterator from its entrySet()

Consider:
```java
Map<Integer, String> products = new HashMap<>();

products.put(101, "Laptop");
products.put(102, "Keyboard");
products.put(103, "Mouse");
products.put(104, "Monitor");
```
Suppose we want to remove product ID 102.

Correct approach:
```java
Iterator<Map.Entry<Integer, String>> iterator =
        products.entrySet().iterator();

while (iterator.hasNext()) {

    Map.Entry<Integer, String> entry = iterator.next();

    if (entry.getKey() == 102) {
        iterator.remove();
    }
}
```
This removes the current entry safely.

Incorrect approach:
```java
for (Map.Entry<Integer, String> entry : products.entrySet()) {

    if (entry.getKey() == 102) {
        products.remove(102);
    }
}
```
This can throw ConcurrentModificationException.

**_What if we use keySet()?_**

We can also remove through an Iterator obtained from keySet():
```java
Iterator<Integer> iterator = products.keySet().iterator();

while (iterator.hasNext()) {

    Integer productId = iterator.next();

    if (productId == 102) {
        iterator.remove();
    }
}
```
Removing the key through this Iterator also removes its associated mapping.

Interview takeaway: When removing Map entries during iteration, prefer entrySet().iterator() because it gives us direct access to both keys and values.

`forEachRemaining()`

The Iterator interface provides another useful method:
```java
forEachRemaining(Consumer<? super E> action)
```

It processes all remaining elements of the Iterator using the supplied action.

Example:
```java
List<String> products = List.of(
    "Laptop",
    "Keyboard",
    "Mouse"
);

Iterator<String> iterator = products.iterator();

iterator.next(); // Laptop

iterator.forEachRemaining(System.out::println);
```
Output:
```text
Keyboard
Mouse
```
Notice that Laptop is not printed by forEachRemaining() because it was already consumed by next().

This method is useful when we want to process the remaining elements without writing another while loop.


#### Practical Application Example
Let's combine several concepts in a realistic example.

Imagine an order-management application. We have a List of orders and need to:
- Print all orders.
- Remove cancelled orders.
- Update the status of pending orders.

```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Order {

    private int orderId;
    private String status;

    public Order(int orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId + ", Status: " + status;
    }
}

public class OrderIterationExample {

    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();

        orders.add(new Order(1001, "PENDING"));
        orders.add(new Order(1002, "CANCELLED"));
        orders.add(new Order(1003, "PENDING"));
        orders.add(new Order(1004, "COMPLETED"));

        // 1. Print all orders
        System.out.println("All orders:");

        for (Order order : orders) {
            System.out.println(order);
        }

        // 2. Remove cancelled orders safely
        Iterator<Order> iterator = orders.iterator();

        while (iterator.hasNext()) {

            Order order = iterator.next();

            if (order.getStatus().equals("CANCELLED")) {
                iterator.remove();
            }
        }

        // 3. Update pending orders
        for (Order order : orders) {

            if (order.getStatus().equals("PENDING")) {
                order.setStatus("PROCESSING");
            }
        }

        // 4. Display final orders
        System.out.println("\nUpdated orders:");

        orders.forEach(System.out::println);
    }
}
```
Expected final output:
```text
Order ID: 1001, Status: PROCESSING
Order ID: 1003, Status: PROCESSING
Order ID: 1004, Status: COMPLETED
```

What did this example demonstrate?
1. Enhanced for loop for simple traversal.
2. Iterator for safe removal.
3. Modifying an object's field without structurally modifying the List.
4. forEach() for convenient traversal.
   
This is an important distinction in real applications: removing an element from a collection and modifying an object stored inside that collection are two different operations.

