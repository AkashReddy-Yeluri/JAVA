## Collections Framework
![img.png](Collections.png)
The Java Collections Framework (JCF) is a unified architecture in the java.util package that 
provides ready-made interfaces, data structures, and algorithms to store, retrieve, and manipulate groups of objects.
Unlike standard Java arrays, collections dynamically resize and include built-in methods for searching, sorting, 
and iterating


#### Why do we need Collections?
Let's understand the problem first.

Suppose you're developing an inventory management application.

You need to store 5 product IDs.

**Approach 1: Using individual variables**
```java
int productId1 = 101;
int productId2 = 102;
int productId3 = 103;
int productId4 = 104;
int productId5 = 105;
```
What if the application has 10,000 products?

Creating 10,000 individual variables is a bit impractical.

**Approach 2: Using an array**
```java
int[] productIds = {101, 102, 103, 104, 105};
```
Much better🤔

Now all product IDs are stored under one variable.

But arrays have some limitations.

| Problem | Explanation |
|---|---|
| Fixed size | Once created, an array's size cannot be changed. |
| Limited operations | Insertion and deletion require manual handling. |
| No built-in uniqueness | Duplicate values are allowed. |
| No automatic sorting | You need to implement or call sorting logic. |
| Primitive/reference limitation | An array can store either primitive values or object references, but a single array cannot mix primitive values and references. |

For example, consider an application where products are continuously added and removed from a shopping cart.

An array is not always the most convenient choice.

We need something more flexible.

**Approach 3: Using Collections**

Java provides ready-made data structures that help us:
- Dynamically add and remove elements.
- Store unique elements.
- Maintain insertion order.
- Sort elements.
- Search for elements.
- Process elements efficiently.
- Handle concurrent access using specialized implementations.

This is why Java Collections Framework exists.


#### The framework has three major parts.
1. Interfaces
2. 
Interfaces define what operations a data structure should support.

For example:
- List defines list-related operations.
- Set defines operations for storing unique elements.
- Queue defines operations for processing elements in a particular order.
- Map defines key-value pair operations.

An interface defines the contract, not the complete implementation.

2. Implementation classes

Implementation classes provide the actual working logic.

| Interface | Implementation Classes |
|---|---|
| `List` | `ArrayList`, `LinkedList`, `Vector` |
| `Set` | `HashSet`, `LinkedHashSet`, `TreeSet` |
| `Queue` | `PriorityQueue`, `LinkedList` |
| `Deque` | `ArrayDeque`, `LinkedList` |
| `Map` | `HashMap`, `LinkedHashMap`, `TreeMap`, `Hashtable` |

For example, List is an interface, whereas ArrayList is a class that implements it.
```java
List<String> productNames = new ArrayList<>();
```
Here:
- List is the interface.
- ArrayList is the implementation class.
- productNames is the reference variable.
- new ArrayList<>() creates an object.

3. Utility classes and methods

Java also provides utility methods to perform common operations.

For example:
```java
Collections.sort(productNames);

Collections.reverse(productNames);

Collections.shuffle(productNames);
```
Here, Collections is a utility class.

### Understanding the Collection Hierarchy
The Java Collections Framework has a hierarchy of interfaces and implementation classes.

Before looking at the hierarchy, let's revise some points:
- An interface defines a contract.
- A class implements an interface.
- A class can extend another class.
- An interface can extend another interface.

#### Iterable Interface
Iterable is the top-level interface in the main collection hierarchy.

Its primary purpose is to allow an object to be iterated over, meaning its elements can be accessed one by one.

The most common example is the enhanced for loop.
```java
List<String> productNames = new ArrayList<>();

productNames.add("Laptop");
productNames.add("Keyboard");
productNames.add("Mouse");

for (String product : productNames) {
    System.out.println(product);
}
```
O/P:
```text
Laptop
Keyboard
Mouse
```
Why does this work?

Because List indirectly extends Iterable.

The relationship is:
```text
Iterable
   ↑
Collection
   ↑
List
```
Iterable provides an important method:
```java
Iterator<T> iterator();
```
This method returns an Iterator that helps us traverse elements one by one.

(We'll study Iterator and ListIterator in a dedicated topic.)

Interview point: Every standard Collection is an Iterable, but not every Iterable is a Collection.

For example, a custom class can implement Iterable without implementing Collection.

#### Collection Interface
Collection is the root interface of the main Java collection hierarchy.

It extends Iterable.
```java
public interface Collection<E> extends Iterable<E>
```
Here, E represents the type of element stored in the collection.

It defines common operations that are useful for managing groups of objects.

Some important methods:

| Method | Purpose |
|---|---|
| `add(E e)` | Adds an element. |
| `addAll(Collection c)` | Adds all elements from another collection. |
| `remove(Object o)` | Removes a specified element. |
| `removeAll(Collection c)` | Removes all elements that are also present in the specified collection. |
| `contains(Object o)` | Checks whether a specified element exists. |
| `size()` | Returns the number of elements. |
| `isEmpty()` | Checks whether the collection is empty. |
| `clear()` | Removes all elements. |
| `iterator()` | Returns an iterator to traverse the collection. |
| `toArray()` | Converts the collection into an array. |

Example:
```java
Collection<String> productCategories = new ArrayList<>();

productCategories.add("Electronics");
productCategories.add("Furniture");
productCategories.add("Clothing");

System.out.println(productCategories.size());

System.out.println(productCategories.contains("Electronics"));

productCategories.remove("Furniture");
```
O/p:
```text
3
true
```
Notice something important:
```java
Collection<String> productCategories = new ArrayList<>();
```
We are using the Collection interface as the reference type and ArrayList as the implementation.

This is called programming to an interface.

#### List Interface
List is a child interface of Collection.

It represents an ordered collection of elements.

Its important characteristics are:
1. Maintains positional order.
2. **_Allows duplicate elements_**.
3. Supports index-based access.
4. Allows multiple null elements in implementations such as ArrayList.

Imagine an order history page in an e-commerce application.

The application needs to display orders in a particular sequence.
```java
List<String> orderStatuses = new ArrayList<>();

orderStatuses.add("Order Placed");
orderStatuses.add("Payment Successful");
orderStatuses.add("Order Shipped");
orderStatuses.add("Order Delivered");
```
You can access elements using indexes.
```java
System.out.println(orderStatuses.get(0)); //Order Placed
System.out.println(orderStatuses.get(2)); //Order Shipped
```
Remember:
- Index starts from 0.
- The first element is at index 0.
- The second element is at index 1.

A List also allows duplicates.
```java
List<String> productNames = new ArrayList<>();

productNames.add("Laptop");
productNames.add("Mouse");
productNames.add("Laptop");
```
Result:
```text
[Laptop, Mouse, Laptop]
```
The duplicate is retained.

#### Set Interface
Set is another child interface of Collection.

It represents a collection that **_does not allow duplicate elements_**.

Imagine an e-commerce application where you need to maintain unique product categories selected by a customer.
```java
Set<String> selectedCategories = new HashSet<>();

selectedCategories.add("Electronics");
selectedCategories.add("Furniture");
selectedCategories.add("Clothing");
selectedCategories.add("Electronics");
```
Result:
```text
[Electronics, Furniture, Clothing]
```
The second occurrence of "Electronics" is not added.

Important characteristics:
- Does not allow duplicate elements.
- Does not provide index-based access.
- Ordering depends on the implementation.
- Some implementations permit null, while others do not.
  
Real-world use cases:
- Unique email addresses.
- Unique product categories.
- Unique permissions assigned to a role.
- Unique tags associated with an article.

#### Queue Interface
Queue is a child interface of Collection.

It is designed to hold elements before they are processed.

The most common queue behavior is FIFO.

FIFO means First In, First Out.

Think about an order-processing system.

Orders arrive and wait to be processed.
![img.png](OrderProcessingQueue.png)

Example:
```java
Queue<String> pendingOrders = new LinkedList<>();

pendingOrders.offer("ORD-101");
pendingOrders.offer("ORD-102");
pendingOrders.offer("ORD-103");

System.out.println(pendingOrders.poll());
```
O/p:
```text
ORD-101
```
Important Queue methods:

| Method | Purpose |
|---|---|
| `offer(E e)` | Inserts an element into the queue. |
| `poll()` | Retrieves and removes the head element; returns `null` if the queue is empty. |
| `peek()` | Retrieves the head element without removing it; returns `null` if the queue is empty. |

Note: Not every Queue implementation follows FIFO ordering. 
For example, PriorityQueue processes elements according to priority/natural ordering rather than insertion order.

#### Deque Interface
Deque stands for Double Ended Queue.

It extends the Queue interface.

Unlike a normal FIFO queue, a Deque allows insertion and removal from both ends.

Think about a browser's navigation history or a task-processing system where tasks may be added or removed from either end.
![img.png](DoubleEndedQueueExample.png)

Example:
```java
Deque<String> tasks = new ArrayDeque<>();

tasks.addFirst("Task A");
tasks.addLast("Task B");
tasks.addLast("Task C");

System.out.println(tasks.removeFirst());
System.out.println(tasks.removeLast());
```
O/P;
```text
Task A
Task C
```
Important methods:

| Method | Purpose |
|---|---|
| `addFirst(E e)` | Adds an element at the beginning. |
| `addLast(E e)` | Adds an element at the end. |
| `removeFirst()` | Retrieves and removes the first element. |
| `removeLast()` | Retrieves and removes the last element. |
| `peekFirst()` | Retrieves the first element without removing it. |
| `peekLast()` | Retrieves the last element without removing it. |

Real-world use cases:
- Undo/redo operations.
- Browser navigation.
- Sliding window algorithms.
- Implementing stacks and queues.

#### Map Interface (Actually this is separate interface)

Map is part of the Java Collections Framework, but it does not extend the Collection interface.

Why?

Because a Map stores data differently.

Other collection interfaces generally store individual elements.

A Map stores data as key-value pairs.

Real application example: Employee management

Suppose an organization needs to retrieve employee details using an employee ID.

Instead of searching through all employees, we can associate each employee ID with the corresponding employee information.

Example:
```java
Map<String, String> employees = new HashMap<>();

employees.put("EMP-1001", "Software Engineer");
employees.put("EMP-1002", "Senior Developer");
employees.put("EMP-1003", "QA Engineer");

System.out.println(employees.get("EMP-1002"));
```
O/p:
```text
Senior Developer
```
Here:
- EMP-1002 is the key.
- Senior Developer is the value.
  
Important characteristics of Map:
1. Each key must be unique.
2. Values can be duplicated.
3. Each key maps to at most one value.
4. A key can be used to retrieve its associated value.
5. Ordering and null handling depend on the implementation

For example:
```java
Map<String, String> employees = new HashMap<>();

employees.put("EMP-1001", "Software Engineer");
employees.put("EMP-1002", "Senior Developer");

// Same key, different value
employees.put("EMP-1001", "Tech Lead");
```
Now EMP-1001 maps to "Tech Lead".

The previous value is replaced.

**_Why doesn't Map extend Collection?_**

Consider these two structures:
```text
List:
[101, 102, 103, 104]

Map:
{
    EMP-1001 = Software Engineer,
    EMP-1002 = Senior Developer
}
```
A List stores individual elements.

A Map stores associations between keys and values.

Their fundamental operations and contracts are different.

That's why Map has its own interface hierarchy.

**Important interview point**: Map is not a subtype of Collection, but it is part of the Java Collections Framework.

One interesting detail: Map provides collection views through:
```java
map.keySet();
map.values();
map.entrySet();
```
These return:
- keySet() → Set of keys.
- values() → Collection of values.
- entrySet() → Set of key-value entries.

#### Difference between Collection and Collections

| Feature | Collection | Collections |
|---|---|---|
| Type | Interface | Utility class |
| Hierarchy | Part of the collection hierarchy | Not part of the collection hierarchy |
| Purpose | Represents a group of objects | Provides utility operations on collections |
| Implemented by / Usage | Implemented by classes like `ArrayList` and `HashSet` | Provides methods such as `sort()`, `reverse()`, and `shuffle()` |
| Package | `java.util` | `java.util` |

Example of Collection:
```java
Collection<String> categories = new ArrayList<>();

categories.add("Electronics");
categories.add("Furniture");
```
Example of Collections:
```java
List<Integer> prices = new ArrayList<>();

prices.add(500);
prices.add(200);
prices.add(800);

Collections.sort(prices);

System.out.println(prices);
```
Output:
```text
[200, 500, 800]
```
Remember this simple distinction:
- Collection = Interface representing a group of elements.
- Collections = Utility class providing operations on collections.

#### Quick Comparison of All Collection Interfaces

| Interface | Stores | Duplicates | Ordering |
|---|---|---|---|
| `Iterable` | Traversable elements | Depends on implementation | Depends on implementation |
| `Collection` | Group of elements | Depends on child interface | Depends on implementation |
| `List` | Individual elements | Allowed | Positional order |
| `Set` | Individual elements | Not allowed | Depends on implementation |
| `Queue` | Elements for processing | Generally allowed | Depends on implementation |
| `Deque` | Elements accessible from both ends | Generally allowed | Double-ended sequence |
| `Map` | Key-value pairs | Keys are unique; values can repeat | Depends on implementation |

#### Which implementation should we use?

| Requirement | Common Choice |
|---|---|
| Store elements with index access | `ArrayList` |
| Frequent insertions/removals at ends | `ArrayDeque` |
| Store unique elements | `HashSet` |
| Store unique elements in insertion order | `LinkedHashSet` |
| Store unique elements in sorted order | `TreeSet` |
| Store key-value pairs | `HashMap` |
| Maintain Map insertion order | `LinkedHashMap` |
| Maintain Map sorted by keys | `TreeMap` |
| Process elements by priority | `PriorityQueue` |
| Concurrent key-value access | `ConcurrentHashMap` |

**_Note_**: These are initial guidelines, not universal rules. The best choice depends on the operations, 
ordering requirements, performance, and thread-safety needs. We'll examine the trade-offs and time 
complexities in the relevant topics.

