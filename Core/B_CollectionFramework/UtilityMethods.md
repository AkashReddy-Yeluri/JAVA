## Collection Utility Methods

Until now, we have primarily focused on individual collection implementations and their behaviour. 
In this topic, we will learn how to manipulate collections using built-in utility methods instead of writing unnecessary custom implementations.

Complete topic syllabus
- [Collection vs Collections vs Arrays](#collection-vs-collections-vs-arrays)
- [Sorting and reversing collections](#sorting-and-reversing-collections)
- [Searching using binary search](#binary-search--collectionsbinarysearch)
- [Finding minimum and maximum elements](#finding-minimum-and-maximum)
- [Shuffling, swapping, rotating and filling lists](#shuffling-swapping-rotating-and-filling-lists)
- [Copying collections and understanding shallow copying](#copying-collections-and-understanding-shallow-copying)
- [Frequency, disjoint and replace operations](#frequency-disjoint-and-replace-operations)
- [Unmodifiable vs immutable collections](#unmodifiable-vs-immutable-collections)
- [Synchronized collection wrappers](#synchronized-collection-wrappers)
- [Checked collection wrappers](#checked-collection-wrappers)
- [Empty and singleton collections](#empty-and-singleton-collections)
- [Arrays.asList() vs List.of() vs new ArrayList<>()](#arraysaslist-vs-listof-vs-new-arraylist)
- [Array-to-collection and collection-to-array conversions](#array-to-collection-and-collection-to-array-conversions)

### Collection vs Collections vs Arrays
These three names are frequently confusing in interviews (at least for me😅)

| Feature | `Collection` | `Collections` | `Arrays` |
|---|---|---|---|
| Type | Interface | Utility class | Utility class |
| Package | `java.util` | `java.util` | `java.util` |
| Purpose | Defines common collection behaviour | Provides utility operations on collections | Provides utility operations on arrays |
| Instantiation | Cannot instantiate directly | Cannot instantiate | Cannot instantiate |
| Example methods | `add()`, `remove()`, `size()` | `sort()`, `reverse()`, `max()` | `sort()`, `binarySearch()`, `copyOf()` |

```java
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Arrays;

Collection<Integer> prices = new ArrayList<>();

prices.add(300);
prices.add(100);
prices.add(200);

System.out.println(Collections.max(prices)); // 300

int[] stock = {30, 10, 20};
Arrays.sort(stock);
```
Collection defines the contract, whereas Collections provides static helper methods that operate on collections.

### Sorting and reversing collections

#### Sorting — Collections.sort()
Sorts a list in place using natural ordering or a supplied comparator.

Natural ordering
```java
List<Integer> prices = new ArrayList<>(List.of(500, 100, 300, 200));

Collections.sort(prices);

System.out.println(prices); // [100, 200, 300, 500]
```
Sorting application objects
```java
record Product(int id, String name, double price) {}

List<Product> products = new ArrayList<>(List.of(
        new Product(101, "Keyboard", 1500),
        new Product(102, "Mouse", 500),
        new Product(103, "Monitor", 12000)
));

products.sort(Comparator.comparingDouble(Product::price));
```

**_Collections.sort() vs List.sort()_**
```java
Collections.sort(products, comparator);
products.sort(comparator);
```
Both sort the list in place. List.sort() is often more convenient when you already have a list reference.
- Typical worst-case time complexity: O(n log n).
- Best case can be O(n) with an adaptive sorting implementation.
- Object sorting is stable: elements that compare as equal retain their relative order.
- OpenJDK commonly uses TimSort for object sorting; the algorithm is an implementation detail.
- The list must support replacing elements, but need not support adding or removing them.

Natural ordering requires mutually comparable elements. Otherwise, supply a suitable comparator.

#### Reversing — Collections.reverse()
Reverses the existing order of a list without sorting it.
```java
List<Integer> orderIds = new ArrayList<>(
        List.of(103, 101, 104, 102));

Collections.reverse(orderIds);

System.out.println(orderIds);// [102, 104, 101, 103]
```
How it works
```text
Before: [103, 101, 104, 102]
          ↑              ↑
         swap first and last

        [102, 101, 104, 103]
                ↑    ↑
                 swap

After:  [102, 104, 101, 103]
```
- Time complexity: O(n) for standard list implementations.
- Auxiliary space: O(1).
- Modifies the original list.

### Binary search — Collections.binarySearch()
Searches for an element in a sorted list.

```java
List<Integer> productIds = new ArrayList<>(
        List.of(101, 103, 105, 107, 109));

int index = Collections.binarySearch(productIds, 107);

System.out.println(index); // 3
```
Internal working while searching for 107:
```text
[101, 103, 105, 107, 109]
            ↑
          middle

107 > 105 → search right

[107, 109]
  ↑
 found at index 3
```

When the element is absent
```java
int result = Collections.binarySearch(productIds, 104);

System.out.println(result); // -3
```
The return value is -3 due to:
```text
-(insertionPoint) - 1
```
For 104, the insertion point is index 2.
```text
-(2) - 1 = -3
```
So, Recover the insertion point:
```text
int insertionPoint = -result - 1;
```
Only do this when result < 0.

O/p will be 2 

Meaning: The element 104 should be inserted at index 2 to maintain the sorted order of the list.

Important rules
- The list must already be sorted according to the same ordering used for the search.
- If duplicates exist, the method does not guarantee which matching index is returned.
- On ArrayList, searching takes O(log n) time.
- On a large LinkedList, traversal can require O(n) link traversals even though the number of comparisons is O(log n).
- Searching an incorrectly sorted list produces undefined results.

Comparator-based search
```java
Comparator<Integer> descending = Comparator.reverseOrder();

numbers.sort(descending);

int index = Collections.binarySearch(numbers, 200, descending);
```

### Finding minimum and maximum
```java
List<Integer> prices = List.of(500, 1200, 300, 800);

int minimum = Collections.min(prices);
int maximum = Collections.max(prices);

System.out.println(minimum); // 300
System.out.println(maximum); // 1200
```

Using a comparator
```java
Product mostExpensive = Collections.max(
        products,
        Comparator.comparingDouble(Product::price)
);
```
We can use this with collections that are not lists, such as sets.
- Time complexity: O(n).
- Auxiliary space: O(1).
- Empty collections cause NoSuchElementException.

We do not need to sort the entire collection to find its minimum or maximum.

### Shuffling, swapping, rotating and filling lists

#### Shuffling — Collections.shuffle()
Randomly rearranges list elements.
```java
List<Integer> orderIds = new ArrayList<>(List.of(101, 102, 103, 104, 105));

Collections.shuffle(orderIds);

System.out.println(orderIds);
// Possible output: [104, 101, 105, 103, 102]
```

Reproducible shuffling
```java
Collections.shuffle(orderIds, new Random(42));
```
A fixed seed is useful for reproducible tests when the starting order and sequence of random calls are the same.

Internal concept:

The standard approach is a Fisher–Yates-style shuffle: repeatedly swap the current element with a randomly selected element from the remaining range.
- Time complexity: O(n) for standard implementations.
- OpenJDK may use a temporary array for large sequential-access lists.
- Common applications: randomized test data, quizzes, assigning tasks and simulations.

#### Swapping — Collections.swap()
Exchanges elements at two indexes
```java
List<String> tasks = new ArrayList<>(List.of("Review", "Develop", "Test"));

Collections.swap(tasks, 0, 2);

System.out.println(tasks);
// [Test, Develop, Review]
```

Equivalent conceptual code:
```java
String temporary = tasks.get(0);

tasks.set(0, tasks.get(2));
tasks.set(2, temporary);
```
- ArrayList: O(1).
- LinkedList: potentially O(n) because of indexed access.
- Invalid indexes cause IndexOutOfBoundsException.

#### Rotating — Collections.rotate()
Moves elements cyclically by a specified distance.

```java
List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));

Collections.rotate(numbers, 2);

System.out.println(numbers);
// [4, 5, 1, 2, 3]
```
Positive distance rotates to the right. Negative distance rotates to the left.
```java
Collections.rotate(numbers, -2);

System.out.println(numbers);
// [1, 2, 3, 4, 5]
```
Practical applications
- Round-robin task assignment.
- Rotating employee shifts.
- Cycling through a playlist.
- Rotating array-like data in coding interviews.

Time complexity is generally O(n) for standard list implementations.

#### Filling — Collections.fill()
Replaces every element of a list with the specified value.

```java
List<Integer> stockCounts = new ArrayList<>(
        List.of(10, 20, 30, 40));

Collections.fill(stockCounts, 0);

System.out.println(stockCounts);
// [0, 0, 0, 0]
```
The list must already contain elements. fill() does not increase its size.

Important reference behaviour
````java
List<StringBuilder> labels = new ArrayList<>(
        List.of(new StringBuilder("A"),
                new StringBuilder("B")));

StringBuilder shared = new StringBuilder("New");

Collections.fill(labels, shared);

shared.append(" Label");

System.out.println(labels);
// [New Label, New Label]
````
Both positions refer to the same object. fill() does not create independent copies.

Time complexity: O(n).


### Copying collections and understanding shallow copying

### Copying — Collections.copy()
Copies elements from a source list into an existing destination list.
```java
List<Integer> source = List.of(10, 20, 30);

List<Integer> destination = new ArrayList<>(
        List.of(0, 0, 0, 0));

Collections.copy(destination, source);

System.out.println(destination);
// [10, 20, 30, 0]
```
Common mistake
```java
List<Integer> destination = new ArrayList<>(3);

Collections.copy(destination, source);
```
This throws IndexOutOfBoundsException.

Why? new ArrayList<>(3) creates a list with initial capacity 3, but its size is still 0.

```text
Property	Meaning
Capacity	Number of elements the internal array can hold before resizing
Size	        Number of elements actually present in the list
```

Alternative for creating a new list
```java
List<Integer> copy = new ArrayList<>(source);
```
This is usually simpler if you want a new list rather than overwriting existing positions.

#### Shallow copy
```java
List<StringBuilder> original = new ArrayList<>();
original.add(new StringBuilder("Order"));

List<StringBuilder> copy = new ArrayList<>(original);

copy.get(0).append(" Updated");

System.out.println(original.get(0));
// Order Updated
```
The list containers are independent, but their elements refer to the same objects.

Collections.copy() also copies references, not deep copies of mutable objects

### Frequency, disjoint and replace operations

#### Counting occurrences — Collections.frequency()
Counts how many elements are equal to the specified object.
```java
List<String> statuses = List.of("PENDING", "SHIPPED", "PENDING", "PENDING");

int count = Collections.frequency(statuses, "PENDING");

System.out.println(count); // 3
```
- Uses equality rather than a comparator.
- Time complexity: O(n), assuming constant-time equality checks.
- Works with Collection, not just List.

For repeatedly counting many distinct values, building a frequency map may be more efficient.
```java
Map<String, Integer> counts = new HashMap<>();

for (String status : statuses) {
    counts.merge(status, 1, Integer::sum);
}
```

#### Replacing elements — Collections.replaceAll()
Replaces all occurrences of one value with another.
```java
List<String> statuses = new ArrayList<>(
        List.of("NEW", "SHIPPED", "NEW"));

boolean changed = Collections.replaceAll(
        statuses, "NEW", "PENDING");

System.out.println(statuses);
// [PENDING, SHIPPED, PENDING]

System.out.println(changed); // true
```
Compare with `List.replaceAll()`:
```java
statuses.replaceAll(String::toLowerCase);
```
| Method | Behaviour |
|---|---|
| `Collections.replaceAll(list, oldVal, newVal)` | Replaces every element equal to `oldVal` with `newVal`. |
| `list.replaceAll(operator)` | Transforms every element using a `UnaryOperator`. |
| `list.set(index, value)` | Replaces the element at the specified index and returns the previous value. |
Collections.replaceAll() returns whether at least one element was replaced.

#### Checking disjoint collections — Collections.disjoint()
Returns true if two collections have no elements in common.
```java
List<Integer> available = List.of(101, 102, 103);
List<Integer> reserved = List.of(104, 105);

System.out.println(
        Collections.disjoint(available, reserved));
// true
```
```java
List<Integer> reserved = List.of(102, 105);

System.out.println(
        Collections.disjoint(available, reserved));
// false
```
Useful for checking overlapping permissions, reserved resources or conflicting product IDs.

Complexity depends on the collection implementations. With a list against another list, it can be O(n × m). 
With an appropriate hash-based set, membership checks can be much faster.

### Unmodifiable vs immutable collections

#### Unmodifiable collections
An unmodifiable wrapper prevents modification through that wrapper.

```java
List<String> roles = new ArrayList<>(
        List.of("ADMIN", "USER"));

List<String> readOnlyRoles =
        Collections.unmodifiableList(roles);

readOnlyRoles.add("MANAGER");
// UnsupportedOperationException
```

Other wrappers include:
```java
Collections.unmodifiableSet(set);
Collections.unmodifiableMap(map);
Collections.unmodifiableCollection(collection);
Collections.unmodifiableSortedSet(sortedSet);
Collections.unmodifiableNavigableSet(navigableSet);
Collections.unmodifiableSortedMap(sortedMap);
Collections.unmodifiableNavigableMap(navigableMap);
```

#### Is an unmodifiable list immutable?
Not necessarily.
```java
List<String> original = new ArrayList<>(
        List.of("ADMIN", "USER"));

List<String> view = Collections.unmodifiableList(original);

original.add("MANAGER");

System.out.println(view);
// [ADMIN, USER, MANAGER]
```
The wrapper is a read-only view of the original collection. Changes through the original reference remain visible.

Creating an unmodifiable snapshot
```java
List<String> snapshot = List.copyOf(original);
```
Subsequent changes to the original list do not affect this snapshot.

However, neither an unmodifiable wrapper nor List.copyOf() makes mutable elements deeply immutable.

#### Comparison

| Feature | `Collections.unmodifiableList()` | `List.of()` | `List.copyOf()` |
|---|---|---|---|
| Modify through returned list | No | No | No |
| Reflects changes to backing list | Yes | No backing list supplied | No |
| Allows null elements | Yes, if the backing list allows them | No | No |
| Guarantees deeply immutable elements | No | No | No |
| Introduced | Java 1.2 | Java 9 | Java 10 |

For a defensive copy that allows nulls:
```java
List<String> snapshot = Collections.unmodifiableList(
        new ArrayList<>(original));
```

### Synchronized collection wrappers
These wrappers add synchronization to operations on an existing collection.
```java
List<String> synchronizedList =
        Collections.synchronizedList(new ArrayList<>());

Set<Integer> synchronizedSet =
        Collections.synchronizedSet(new HashSet<>());

Map<Integer, String> synchronizedMap =
        Collections.synchronizedMap(new HashMap<>());
```
Important: iteration requires external synchronization
```java
synchronized (synchronizedList) {
    for (String item : synchronizedList) {
        System.out.println(item);
    }
}
```
The wrapper synchronizes individual operations, but the entire traversal is not automatically protected.

Likewise, compound operations need coordination:
```java
synchronized (synchronizedList) {
    if (!synchronizedList.contains("PENDING")) {
        synchronizedList.add("PENDING");
    }
}
```
Do not access the original backing collection directly while relying on the wrapper for synchronization.

#### Synchronized wrapper vs concurrent collection

| Feature | `Collections.synchronizedMap()` | `ConcurrentHashMap` |
|---|---|---|
| Synchronization approach | Common wrapper mutex | Finer-grained coordination for concurrent updates |
| Concurrent reads | Generally serialized by the wrapper | Generally do not require locking |
| Iteration | Requires external synchronization on the returned map | Weakly consistent; no external synchronization needed |
| Null support | Depends on the backing map | No null keys or values |
| Typical use | Simple synchronized access to an existing map | Concurrent map workloads with multiple readers and writers |


### Checked collection wrappers
Checked wrappers enforce element types at runtime.
```java
List<String> names = Collections.checkedList(
        new ArrayList<>(), String.class);

names.add("Keyboard");
```
Normally, generics already prevent inserting an integer into a List<String>. However, legacy raw-type code can bypass compile-time checks.

```java
List rawList = names;

rawList.add(123);
// ClassCastException at insertion
```
Without the checked wrapper, a raw-type insertion could pollute the collection and cause a failure later when retrieving an element.

Other methods:
```java
Collections.checkedSet(set, String.class);

Collections.checkedMap(
        map, Integer.class, String.class);
```
These wrappers do not make collections thread-safe or unmodifiable.

### Empty and singleton collections

#### Empty collections

```java
List<String> emptyList = Collections.emptyList();

Set<Integer> emptySet = Collections.emptySet();

Map<Integer, String> emptyMap = Collections.emptyMap();
```
These are unmodifiable empty collections.

Returning an empty collection is often preferable to returning null when there are no results.

```java
These are unmodifiable empty collections.

Returning an empty collection is often preferable to returning null when there are no results.
```

#### Singleton collections
```java
List<String> list = Collections.singletonList("ADMIN");

Set<String> set = Collections.singleton("ADMIN");

Map<Integer, String> map = Collections.singletonMap(101, "Keyboard");
```
These contain exactly one element or mapping and are unmodifiable.

Unlike List.of() and Set.of(), the corresponding singleton factories permit null values, and singletonMap() permits a null key.


### Arrays.asList() vs List.of() vs new ArrayList<>()

#### Arrays.asList()

Converts an array into a fixed-size list backed by that array.
```java
String[] products = {"Mouse", "Keyboard", "Monitor"};

List<String> list = Arrays.asList(products);

list.set(0, "Wireless Mouse");

System.out.println(products[0]);
// Wireless Mouse
```
Changes to the array are also visible through the list.
```java
products[1] = "Mechanical Keyboard";

System.out.println(list.get(1));
// Mechanical Keyboard
```

But structural modifications are unsupported:
```java
list.add("Printer");
// UnsupportedOperationException

list.remove(0);
// UnsupportedOperationException
```

#### Creating a fully mutable list
```java
List<String> mutableList =
        new ArrayList<>(Arrays.asList(products));

mutableList.add("Printer");
mutableList.remove("Mouse");
```

#### Primitive array trap
```java
int[] numbers = {10, 20, 30};

List<int[]> result = Arrays.asList(numbers);

System.out.println(result.size()); // 1
```
The entire primitive array is treated as one object, not three boxed integers.

Correct conversion:
```java
List<Integer> numbersList =
        Arrays.stream(numbers)
              .boxed()
              .collect(Collectors.toCollection(ArrayList::new));
```
#### Comparison of list creation methods
| Method | Add/remove | Replace elements | Allows null | Backed by original array |
|---|---|---|---|---|
| `new ArrayList<>()` | Yes | Yes | Yes | No |
| `Arrays.asList()` | No | Yes | Yes | Yes |
| `List.of()` | No | No | No | No |
| `Collections.unmodifiableList()` | No | No | Depends on backing list | No; view of backing list |
| `Collections.singletonList()` | No | No | Yes | No |
| `List.copyOf()` | No | No | No | No |
| `new ArrayList<>(existingList)` | Yes | Yes | Yes | No |

### Array-to-collection and collection-to-array conversions

#### Important Arrays utility methods

1. Sorting arrays
```java
int[] prices = {500, 100, 300};

Arrays.sort(prices);

System.out.println(Arrays.toString(prices));
// [100, 300, 500]
```

2. Binary search
```java
int index = Arrays.binarySearch(prices, 300);

System.out.println(index); // 1
```
The array must be sorted according to the search ordering.

3. Copying arrays
```java
int[] original = {10, 20, 30};

int[] copy = Arrays.copyOf(original, 5);

System.out.println(Arrays.toString(copy));
// [10, 20, 30, 0, 0]
```
```java
int[] range = Arrays.copyOfRange(original, 1, 3);

System.out.println(Arrays.toString(range));
// [20, 30]
```
The start index is inclusive and the end index is exclusive.

4. Filling arrays
```java
int[] inventory = new int[5];

Arrays.fill(inventory, 7);

System.out.println(Arrays.toString(inventory));
// [7, 7, 7, 7, 7]
```

5. Comparing arrays
```java
int[] first = {1, 2, 3};
int[] second = {1, 2, 3};

System.out.println(first == second);          // false
System.out.println(first.equals(second));    // false
System.out.println(Arrays.equals(first, second)); // true
```

For nested arrays:
```java
int[][] first = {{1, 2}, {3, 4}};
int[][] second = {{1, 2}, {3, 4}};

System.out.println(Arrays.deepEquals(first, second));
// true
```

6. Printing nested arrays
```java
System.out.println(Arrays.deepToString(first));
// [[1, 2], [3, 4]]
```

7. Converting a collection to an array
```java
List<String> products = List.of("Mouse", "Monitor");

String[] array = products.toArray(new String[0]);
```
Modern Java also supports:
```java
String[] array = products.toArray(String[]::new);
```
Avoid this:
```java
String[] array = (String[]) products.toArray();
// ClassCastException
```
The no-argument toArray() returns an Object[].

### Other useful utility methods

#### Collections.addAll()
```java
Set<String> categories = new HashSet<>();

Collections.addAll(
        categories, "Electronics", "Books", "Furniture");
```

#### Collections.indexOfSubList()
Finds the first occurrence of a contiguous sequence.
```java
List<Integer> numbers = List.of(1, 2, 3, 2, 3, 4);

int index = Collections.indexOfSubList(
        numbers, List.of(2, 3));

System.out.println(index); // 1
```

#### Collections.lastIndexOfSubList()
```java
int index = Collections.lastIndexOfSubList(
        numbers, List.of(2, 3));

System.out.println(index); // 3
```
Both return -1 when the sequence is absent.

#### Collections.nCopies()
Creates an unmodifiable list containing repeated references to the same object.

```java
List<Integer> zeros = Collections.nCopies(5, 0);

System.out.println(zeros);
// [0, 0, 0, 0, 0]
```
To create a mutable list:
```java
List<Integer> mutable = new ArrayList<>(
        Collections.nCopies(5, 0));
```
For mutable objects, all repeated entries refer to the same object.

### Practical application — Inventory processing
The following example combines several utility methods in a realistic scenario.

```java
import java.util.*;

public class InventoryReport {

    record Product(int id, String name, int stock) {}

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>(List.of(
                new Product(101, "Keyboard", 45),
                new Product(102, "Mouse", 12),
                new Product(103, "Monitor", 30),
                new Product(104, "Printer", 8)
        ));

        Comparator<Product> byStock =
                Comparator.comparingInt(Product::stock);

        // Sort products by stock.
        products.sort(byStock);

        // Find the product with the lowest stock.
        Product lowestStock = Collections.min(products, byStock);

        // Find the product with the highest stock.
        Product highestStock = Collections.max(products, byStock);

        System.out.println("Lowest stock: " + lowestStock);
        System.out.println("Highest stock: " + highestStock);

        // Create an independent list of references.
        List<Product> report = new ArrayList<>(products);

        // Reverse the report to show highest stock first.
        Collections.reverse(report);

        // Expose a read-only snapshot.
        List<Product> publishedReport = List.copyOf(report);

        publishedReport.forEach(System.out::println);
    }
}
```
Notice that we did not sort merely to find the minimum or maximum. Sorting was required for the report's presentation order.

