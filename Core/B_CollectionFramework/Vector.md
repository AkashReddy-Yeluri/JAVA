## Vector
Vector is a legacy class in the Java Collections Framework that implements the List interface.

Like ArrayList, it stores elements in a dynamically resizable array.

The important difference is:
- ArrayList is not synchronized.
- Vector is synchronized at the individual method level.

This means Vector's individual methods are designed to be thread-safe, whereas ArrayList's methods do not provide that synchronization.

Example:
```java
import java.util.Vector;

public class VectorExample {
    public static void main(String[] args) {

        Vector<String> products = new Vector<>();

        products.add("Laptop");
        products.add("Keyboard");
        products.add("Mouse");

        System.out.println(products);
        System.out.println(products.get(0));
    }
}
```
O/p:
```text
[Laptop, Keyboard, Mouse]
Laptop
```
ust like ArrayList:
- Elements maintain insertion order.
- Duplicate elements are allowed.
- Index-based access is supported.
- Null elements are allowed.
- The list grows automatically when required.

### Vector hierarchy
The relevant inheritance structure is:
```text

              Iterable
                  |
              Collection
                  |
                 List
                  |
             AbstractList
                  |
                Vector

```
Vector also implements these interfaces:
- RandomAccess
- Cloneable
- Serializable

#### What does RandomAccess mean?
It indicates that the collection supports efficient indexed access.

For example:
```java
Vector<String> products = new Vector<>();

products.add("Laptop");
products.add("Mouse");

System.out.println(products.get(1));
```
Accessing an element by index takes O(1) time.

This is possible because Vector uses an array internally

### Internal working of Vector
Vector internally uses an array, similar to ArrayList.

Conceptually:
```java
Object[] elementData;
```
Consider:
```java
Vector<String> products = new Vector<>(5);

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");
```
Its internal array can be visualized as:
![img.png](VectorRepresentation.png)
- Size ->	Number of elements actually stored
- Capacity ->	Total number of elements the internal array can currently accommodate

Here:
- Size = 3
- Capacity = 5
- Available capacity = 2
  
Important: Vector does not create a separate array node for every element. It stores elements in an array.

### How does Vector grow its capacity?
Vector supports two constructors that let us control its initial capacity and growth behaviour

#### Default constructor
```java
Vector<String> products = new Vector<>();
```
In standard OpenJDK implementations, the default initial capacity is 10.

When the array becomes full, its capacity normally doubles.
| Operation | Size | Capacity |
|---|---:|---:|
| Create Vector | 0 | 10 |
| Add 10 elements | 10 | 10 |
| Add 11th element | 11 | 20 |
| Fill 20 elements | 20 | 20 |
| Add 21st element | 21 | 40 |

#### Constructor with initial capacity
```java
Vector<String> products = new Vector<>(5);
```
Initial capacity is 5.

When it becomes full, the capacity normally doubles
```text
5 → 10 → 20 → 40 → 80
```

#### Constructor with capacity increment
```java
Vector<String> products = new Vector<>(5, 3);
```
Here:
- Initial capacity = 5
- Capacity increment = 3
  
When the array becomes full, Vector increases capacity by 3 instead of doubling it.
```text
5 → 8 → 11 → 14 → 17
```

**_What if capacity increment is zero?_**
```java
Vector<String> products = new Vector<>(5, 0);
```
A zero or non-positive capacity increment means Vector uses its normal doubling growth strategy when expansion is needed.

When it becomes full, the capacity normally doubles
```text
5 → 10 → 20 → 40 → 80
```

### What happens internally during resizing?
Suppose the current capacity is 5 and you add a sixth element.

The process is:
1. Vector checks whether there is an available array position.
2. It finds that the array is full.
3. It calculates a new capacity.
4. It creates a larger array.
5. It copies the existing elements into the new array.
6. It adds the new element.
```text

Before resizing:

[Laptop, Mouse, Keyboard, Monitor, Printer]

Capacity = 5

          Add another element
                   |
                   v

New array:

[Laptop, Mouse, Keyboard, Monitor, Printer, null, null, ...]

Capacity = 10

                   |
                   v

Add the new element:

[Laptop, Mouse, Keyboard, Monitor, Printer, Scanner, ...]

```
Complexity:
- Normal insertion when capacity is available: O(1).
- Insertion that triggers resizing: O(n).
- Amortized insertion: O(1) under the usual geometric-growth strategy

The exact growth policy is an implementation detail; the API allows you to configure the capacity increment

### Important Vector methods
Vector implements List, so it supports normal List operations.

It also provides some legacy methods that are not available as named methods on the List interface.

#### Adding elements
```java
Vector<String> products = new Vector<>();

products.add("Laptop");
products.add("Mouse");

products.add(1, "Keyboard");
```
Result:
```text
[Laptop, Keyboard, Mouse]
```
Other methods:
```text
products.addElement("Monitor");
products.insertElementAt("Printer", 1);
```
| Method | Purpose |
|---|---|
| `add(element)` | Adds an element at the end. |
| `add(index, element)` | Adds an element at a particular index. |
| `addElement(element)` | Legacy method to add an element at the end. |
| `insertElementAt(element, index)` | Legacy method for indexed insertion. |

addElement() and insertElementAt() are legacy Vector-specific methods. Prefer the List-style methods in new code.

#### Accessing elements
```java
Vector<String> products = new Vector<>();

products.add("Laptop");
products.add("Mouse");

System.out.println(products.get(0));
System.out.println(products.elementAt(1));
System.out.println(products.firstElement());
System.out.println(products.lastElement());
```

| Method | Purpose |
|---|---|
| `get(index)` | Gets the element at the specified index. |
| `elementAt(index)` | Legacy method for indexed access. |
| `firstElement()` | Gets the first element. |
| `lastElement()` | Gets the last element. |

All these operations take O(1) time for a valid index or a non-empty Vector.

#### Updating elements
```java
products.set(0, "Gaming Laptop");
```
Legacy alternative:
```java
products.setElementAt("Gaming Laptop", 0);
```
Both replace the element at the specified index.

#### Removing elements
```java
products.remove(0);
products.remove("Mouse");
```

Legacy alternative:
```java
products.removeElement("Keyboard");
products.removeElementAt(0);
products.removeAllElements();
```
| Method | Purpose |
|---|---|
| `remove(index)` | Removes the element at the specified index. |
| `remove(object)` | Removes the first matching object. |
| `removeElement(object)` | Legacy method to remove the first matching object. |
| `removeElementAt(index)` | Legacy method to remove the element at the specified index. |
| `removeAllElements()` | Removes all elements. |

Removing an element from the middle requires shifting subsequent elements, so it takes O(n).

#### Searching
```java
Vector<String> products = new Vector<>();

products.add("Laptop");
products.add("Mouse");
products.add("Keyboard");

System.out.println(products.contains("Mouse"));
System.out.println(products.indexOf("Keyboard"));
System.out.println(products.lastIndexOf("Mouse"));
```
Legacy methods include:
```java
products.contains("Mouse");
products.indexOf("Mouse");
products.lastIndexOf("Mouse");
```
Searching generally takes O(n).

### Vector-specific capacity methods
Vector exposes methods to inspect and manage its internal capacity.

#### capacity()
Returns the current capacity of the Vector
```java
Vector<Integer> numbers = new Vector<>(5);

numbers.add(10);
numbers.add(20);

System.out.println(numbers.size());     // 2
System.out.println(numbers.capacity()); // 5
```

#### ensureCapacity(int minCapacity)
Ensures that the Vector can accommodate at least the 
requested number of elements without needing further expansion.

```java
Vector<Integer> numbers = new Vector<>(5);

numbers.ensureCapacity(20);

System.out.println(numbers.capacity());
```
The resulting capacity will be at least 20.

#### trimToSize()
Reduces the capacity to the current size.

```java
Vector<Integer> numbers = new Vector<>(10);

numbers.add(100);
numbers.add(200);
numbers.add(300);

System.out.println(numbers.capacity()); // 10

numbers.trimToSize();

System.out.println(numbers.capacity()); // 3
```
Why use it?

Suppose an application initially stores thousands of products but later retains only a few. Trimming can release unused backing-array space.

However, avoid calling it repeatedly during frequent insertions because it can cause unnecessary array reallocations.

#### setSize(int newSize)
Changes the logical size of the Vector
```java
Vector<String> products = new Vector<>();

products.add("Laptop");
products.add("Mouse");

products.setSize(4);

System.out.println(products); //[Laptop, Mouse, null, null]
```
If the new size is smaller, elements at the end are discarded
```java
products.setSize(1); // [Laptop]
```
Important interview distinction:
- capacity() reports backing-array capacity.
- size() reports logical element count.
- setSize() changes the logical element count.
- trimToSize() changes the backing-array capacity

### Why is Vector synchronized?
This is the main difference between Vector and ArrayList.

Most of Vector's individual methods are synchronized.

For example:
```java
public synchronized boolean add(E element) {
    // insertion logic
}
```
The actual implementation is more involved, but the important point is that the method acquires the Vector object's monitor while executing.

#### What problem does synchronization solve?
Imagine two threads adding products to a shared Vector.
```java
Vector<String> products = new Vector<>();
```
Thread A:
```java
products.add("Laptop");
```
Thread B:
```java
products.add("Mouse");
```
Because the individual add() methods are synchronized, these method executions are mutually exclusive on the same Vector instance.

One thread must acquire the monitor before executing the synchronized method; the other waits until the lock is available.

#### Does this mean Vector is completely thread-safe?
Not necessarily.

This is a very important interview point.

Individual method synchronization does not automatically make a sequence of operations atomic.

Consider:
```java
if (!products.isEmpty()) {
    products.remove(0);
}
```
There are two operations:
1. Check whether the Vector is empty.
2. Remove the first element.

Another thread can modify the Vector between these operations.

To make the complete operation atomic, you need to synchronize the compound operation:
```java
synchronized (products) {
    if (!products.isEmpty()) {
        products.remove(0);
    }
}
```
Both operations must use the same lock.

Important conclusion

| Requirement | Vector |
|---|---|
| Individual method synchronization | Yes |
| Compound operations automatically atomic | No |
| Safe iteration without additional coordination | No |
| High-performance unsynchronized access | Usually not the best choice |

### Vector iteration
Vector supports normal collection iteration.

#### Enhanced for loop
```java
Vector<String> products = new Vector<>();

products.add("Laptop");
products.add("Mouse");

for (String product : products) {
    System.out.println(product);
}
```

#### Iterator
```java
Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

#### ListIterator
```java
ListIterator<String> iterator = products.listIterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

#### Legacy Enumeration
Vector also supports Enumeration, an older traversal mechanism.
```java
Enumeration<String> enumeration = products.elements();

while (enumeration.hasMoreElements()) {
    System.out.println(enumeration.nextElement());
}
```

Important methods:

| Enumeration Method | Purpose |
|---|---|
| `hasMoreElements()` | Checks whether another element exists. |
| `nextElement()` | Returns the next element. |


#### Iterator vs Enumeration
| Feature | Iterator | Enumeration |
|---|---|---|
| Introduced | Java Collections Framework (Java 1.2) | Legacy Java API (Java 1.0) |
| Check next element | `hasNext()` | `hasMoreElements()` |
| Get next element | `next()` | `nextElement()` |
| Remove through traversal API | `remove()` supported | Not supported |
| Fail-fast behaviour | Iterator from `Vector` is fail-fast on a best-effort basis | Not fail-fast |

Important: Vector being synchronized does not make its Iterator automatically safe against concurrent structural modification. Iteration and concurrent changes require appropriate coordination.

### Vector vs ArrayList
![img.png](VectorVsArrayList.png)

Example: ArrayList
```java
List<String> products = new ArrayList<>();
products.add("Laptop");
products.add("Mouse");
```

Example: Vector
```java
List<String> products = new Vector<>();
products.add("Laptop");
products.add("Mouse");
```
Both support the List interface, so much of the application code can use them interchangeably.

However, their synchronization characteristics differ.

#### Which should we choose?
For a normal application where multiple threads do not need synchronized access to a shared list, prefer ArrayList.

If we need a synchronized list, we can also consider:
```java
List<String> products = Collections.synchronizedList(new ArrayList<>());
```
This provides synchronized access to individual operations through the returned wrapper.

It does not make compound operations atomic automatically. You must synchronize on the returned list for compound operations.

For iteration, synchronize on the returned list:
```java
synchronized (products) {
    for (String product : products) {
        System.out.println(product);
    }
}
```

### Why vector is a legacy class?
Vector is considered a legacy collection class.

It existed before the Java Collections Framework was introduced.

Later, it was integrated into the Collections Framework by implementing the List interface.

Why is it considered legacy?
1. It synchronizes individual methods, which can introduce unnecessary overhead in single-threaded or externally coordinated use cases.
2. ArrayList provides a more commonly preferred dynamic-array implementation.
3. Modern applications have more flexible alternatives for concurrency.
4. Its API includes older methods such as addElement(), elementAt() and elements().

Important: Legacy does not mean deprecated.

Vector is still available and supported in Java. It is not deprecated simply because it is old.

#### Relationship between Vector and Stack
Java's legacy Stack class extends Vector.
```text
Vector
   |
 Stack
```
That means Stack inherits Vector's underlying array storage and synchronized methods, and adds stack-oriented operations.

We will cover its behaviour in stack topic

For now, remember:
- Vector is a general-purpose List.
- Stack is a legacy class built on Vector.
- Vector and Stack are not the same thing.

#### Time complexity of Vector

| Operation | Complexity | Reason |
|---|---|---|
| `get(index)` | O(1) | Direct array access |
| `set(index, value)` | O(1) | Direct array replacement |
| `add(value)` | Amortized O(1) | Adds at the end; resizing occasionally costs O(n) |
| `add(index, value)` | O(n) | Elements may need to be shifted |
| `remove(index)` | O(n) | Elements may need to be shifted |
| `contains(value)` | O(n) | Linear search |
| `indexOf(value)` | O(n) | Linear search |
| `capacity()` | O(1) | Reads capacity |
| `size()` | O(1) | Reads size |
| `trimToSize()` | O(n) | May copy elements into a smaller array |

### Real-world application example
Consider an older inventory-management application that maintains a list of available product categories
```java
import java.util.Vector;

public class InventoryManager {

    private final Vector<String> categories = new Vector<>();

    public void addCategory(String category) {
        categories.add(category);
    }

    public String getCategory(int index) {
        return categories.get(index);
    }

    public void removeCategory(String category) {
        categories.remove(category);
    }

    public void displayCategories() {
        for (String category : categories) {
            System.out.println(category);
        }
    }

    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        manager.addCategory("Electronics");
        manager.addCategory("Furniture");
        manager.addCategory("Stationery");

        manager.displayCategories();

        System.out.println(manager.getCategory(1));

        manager.removeCategory("Stationery");

        manager.displayCategories();
    }
}
```
This example demonstrates that Vector can be used like an ordinary List.

However, in a new application, we would generally choose ArrayList unless we have a specific reason to use Vector.

