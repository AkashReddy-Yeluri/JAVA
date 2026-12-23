## Fail-Fast Behaviour and Concurrent Modification

### What is Concurrent Modification?
Concurrent modification means that a collection is modified while an operation such as iteration is in progress, in a way that conflicts with the traversal mechanism.

Consider:
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");

Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        products.remove(product);
    }
}
```

This code can throw:
```java
java.util.ConcurrentModificationException
```
Why?

Because:
1. We created an Iterator.
2. The Iterator started traversing the List.
3. We directly removed an element using the List.
4. The List's structural modification state changed.
5. The Iterator detected that the collection had been modified unexpectedly.

**Important**: Concurrent modification does not necessarily mean multiple threads are involved.

Even this single-threaded program can cause the exception.

#### Structural vs Non-Structural Modification
This distinction is fundamental to understanding ConcurrentModificationException.

**_What is structural modification?_**

A structural modification changes the collection's structure, such as adding or removing elements.

For an ArrayList, examples include:
```java
products.add("Monitor");
products.remove("Mouse");
products.clear();
```
These operations change the collection's structure.


**_What is non-structural modification?_**

A non-structural modification changes an existing element's value without changing the collection's size or element arrangement.

Example:
```java
products.set(0, "Gaming Laptop");
```
The List still has the same number of elements.

Another example:
```java
employee.setSalary(90000);
```
If the Employee object is already stored in a List, changing its salary field does not structurally modify the List.

#### Comparison
| Operation | Structural Modification? |
|---|---|
| `ArrayList.add()` | Yes |
| `ArrayList.remove()` | Yes |
| `ArrayList.clear()` | Yes, when elements are removed |
| `ArrayList.set()` | No |
| Updating an object's field | No |
| Updating an existing HashMap value | No |
| Adding a new HashMap key | Yes |
| Removing an existing HashMap key | Yes |


#### Why does this distinction matter?
Many collection Iterators use modification tracking.

When a structural modification occurs outside the Iterator, the Iterator may detect that the collection has changed unexpectedly.

However, a non-structural modification usually does not invalidate the Iterator.

For example:
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");

Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        products.set(1, "Mechanical Keyboard");
    }
}
```
This does not structurally modify the ArrayList and ordinarily does not cause ConcurrentModificationException


### What is Fail-Fast Behaviour?
Fail-fast is a behaviour in which an Iterator detects certain unexpected structural modifications to its underlying collection and throws ConcurrentModificationException.

The purpose is to detect programming mistakes early rather than silently continue with potentially inconsistent traversal.

For example:
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");

Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        products.add("Monitor");
    }
}
```
The Iterator was created before "Monitor" was added.

The addition is a structural modification made directly through the List. The Iterator may detect this and throw ConcurrentModificationException.

Fail-fast does not mean every modification is detected

This is a critical distinction.

Fail-fast behaviour is not a guarantee that every unexpected modification will always be detected. Java documents it as best-effort behaviour.

More we will read in below [Why Is Fail-Fast Best-Effort?](#why-is-fail-fast-best-effort)

### Internal Working: modCount and expectedModCount

Let's understand it using the standard OpenJDK implementation of ArrayList.

Note: modCount and expectedModCount are implementation details, not public methods or fields that application code should access.

**_Step 1: The collection maintains a modification count_**

Internally, ArrayList inherits a field named:
```java
protected transient int modCount = 0;
```
Conceptually, this count tracks structural modifications.

Suppose we execute:
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");
```
Conceptually, the modification count changes as elements are added.

**_Step 2: Iterator is created_**
```java
Iterator<String> iterator = products.iterator();
```
When an ArrayList Iterator is created, it captures the current modification count.

Conceptually:
```java
expectedModCount = modCount;
```
At this point:
```text
modCount         = 3
expectedModCount = 3
```
Both values match.

**_Step 3: Iterator starts traversing_**
```java
iterator.next();
```
The Iterator checks whether the collection's current modification count matches its expected modification count.

Conceptually:
```java
if (modCount != expectedModCount) {
    throw new ConcurrentModificationException();
}
```
Since both values are 3, traversal can continue.

**_Step 4: Collection is modified directly_**

Now imagine:
```java
products.add("Monitor");
```
The collection performs a structural modification.

Conceptually:
```text
modCount         = 4
expectedModCount = 3
```
The values no longer match.

**_Step 5: Iterator detects the mismatch_**

When the Iterator performs a subsequent operation that checks for modification, it detects the mismatch and throws:
```java
ConcurrentModificationException
```
![img.png](FailDetection.png)

#### Why does Iterator.remove() work?
Consider:
```java
Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        iterator.remove();
    }
}
```
When the Iterator removes the current element, it also updates its expected modification count.

Conceptually:
```java
collection.remove(currentElement);

expectedModCount = modCount;
```

Therefore, the two counts remain synchronized.
```text
modCount         = 4
expectedModCount = 4
```
The Iterator knows about the removal because it performed it.

This is why Iterator.remove() is the correct way to remove the current element during ordinary Iterator traversal.

#### Important internal details

For the standard OpenJDK ArrayList implementation:
- The Iterator captures the modification count when created.
- The Iterator checks for unexpected modification during relevant traversal operations.
- Iterator.remove() updates the expected modification count after successfully removing an element.
- The collection's structural operations update its modification count according to their implementation.
- Replacing an existing element using set() does not normally increment ArrayList's modCount.

Do not assume every collection implements these checks identically. The exact checking points and internal fields are implementation details.

#### Where Does ConcurrentModificationException Occur?
It is not exclusive to ArrayList.

Several standard collection implementations have fail-fast Iterators.

Examples include:

| Collection | Typical Iterator Behaviour |
|---|---|
| `ArrayList` | Fail-fast Iterator |
| `LinkedList` | Fail-fast Iterator |
| `HashSet` | Fail-fast Iterator |
| `HashMap` | Fail-fast Iterator |
| `TreeSet` | Fail-fast Iterator |
| `TreeMap` | Fail-fast Iterator |
| `Vector` | Fail-fast Iterator |
| `Stack` | Inherits Vector's Iterator behaviour |

Example with HashMap
```java
Map<Integer, String> products = new HashMap<>();

products.put(101, "Laptop");
products.put(102, "Keyboard");
products.put(103, "Mouse");

Iterator<Integer> iterator = products.keySet().iterator();

while (iterator.hasNext()) {

    Integer productId = iterator.next();

    if (productId == 102) {
        products.put(104, "Monitor");
    }
}
```
Adding a new key is a structural modification. The HashMap Iterator can detect it and throw ConcurrentModificationException.

What if we update an existing key?
```java
Iterator<Integer> iterator = products.keySet().iterator();

while (iterator.hasNext()) {

    Integer productId = iterator.next();

    if (productId == 102) {
        products.put(102, "Updated Keyboard");
    }
}
```
Updating the value for an existing key in a standard HashMap does not structurally modify the Map.

Therefore, this normally does not trigger ConcurrentModificationException.

However, for a clearer and more explicit update during entry traversal, prefer:
```java
for (Map.Entry<Integer, String> entry : products.entrySet()) {

    if (entry.getKey() == 102) {
        entry.setValue("Updated Keyboard");
    }
}
```

### Why Is Fail-Fast Best-Effort?
Java does not guarantee that an Iterator will always throw ConcurrentModificationException whenever an unexpected modification occurs.

Fail-fast detection is best-effort.

There are important reasons.

#### 1. It is not a synchronization mechanism
Consider two threads:
- Thread A is iterating over an ArrayList.
- Thread B is modifying the same ArrayList.

Without proper synchronization, the threads may not have a reliable, mutually coordinated view of each other's operations.

The modification count is not a substitute for thread synchronization.

#### 2. Modification counts are implementation details
The modification count is an internal mechanism, not a formal concurrency-control system.

For example, it is not a versioning system that guarantees every change is observed by every thread.

#### 3. Timing matters
A modification might happen before, during or after an Iterator operation.

Whether a check detects it depends on the implementation and timing.

#### 4. The counter is not an unlimited unique version number
For example, an integer modification counter can eventually overflow.

This is another reason not to treat it as an absolute guarantee that every modification will always be detected.

What should we conclude?

The correct understanding is:
- Fail-fast helps detect certain programming errors.
- It does not guarantee detection of every concurrent modification.
- It does not make a collection thread-safe.
- Application correctness must never depend on receiving ConcurrentModificationException.

Interview-ready answer:

"Fail-fast is a best-effort mechanism. An Iterator checks for certain unexpected structural modifications and may throw ConcurrentModificationException. It is intended to detect programming errors, not to guarantee thread safety or provide synchronization."

### Does Fail-Fast Mean Thread-Safe?
Absolutely not.

This is also a very important distinction.

Consider:
```java
List<String> products = new ArrayList<>();
```
An ArrayList's fail-fast Iterator does not make it safe for multiple threads to modify or traverse it concurrently.

Fail-fast and thread safety solve different problems.

| Aspect | Fail-Fast | Thread Safety |
|---|---|---|
| Purpose | Detects certain unexpected modifications | Coordinates concurrent access |
| Main goal | Helps expose programming errors | Protects shared data access |
| Behaviour | May throw `ConcurrentModificationException` | Uses synchronization or other concurrency mechanisms |
| Guarantee | Best-effort detection | Depends on the guarantees of the chosen implementation and access pattern |


Example

Suppose two threads access the same ArrayList:
```text
Thread A                    Thread B
   |                            |
   | Start iteration            |
   |                            |
   | Read Laptop                |
   |                            |
   |                            | Add Monitor
   |                            |
   | Continue iteration         |
   |                            |
```
The Iterator may detect the modification and throw an exception.

But that exception does not undo the modification, coordinate the threads, or guarantee that shared state remains consistent.

How can we handle shared collection access?

Depending on requirements, Java offers:
1. Synchronization around shared collection operations.
2. Collections.synchronizedList() and related synchronized wrappers.
3. Concurrent collections such as CopyOnWriteArrayList.
4. Other concurrent data structures designed for particular access patterns.


### What Is a Fail-Safe Iterator?
Fail-safe is not an official category defined by the Java Iterator interface.

It is an informal term commonly used to describe Iterators that can continue traversing without throwing ConcurrentModificationException because of certain modifications to the original collection.

Two important behaviours often described using this term are:
1. Snapshot iteration.
2. Weakly consistent iteration.


#### Snapshot iteration
Consider CopyOnWriteArrayList.

It maintains a separate array representation when modifications occur.

An Iterator works with a snapshot of the array that existed when the Iterator was created.

Example:
```java
CopyOnWriteArrayList<String> products = new CopyOnWriteArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");

Iterator<String> iterator = products.iterator();

products.add("Monitor");

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```
The Iterator generally prints:
```text
Laptop
Keyboard
Mouse
```
It does not print "Monitor" because the Iterator is traversing the snapshot created before that addition.

This kind of Iterator does not support removal through iterator.remove(); that operation throws `UnsupportedOperationException`.

### Fail-fast vs snapshot-style iteration

| Aspect | Fail-Fast Iterator | Snapshot Iterator |
|---|---|---|
| Example | `ArrayList` | `CopyOnWriteArrayList` |
| Traversal view | Underlying collection | Snapshot of the collection |
| Later additions visible? | Not reliably; unexpected structural changes may cause `ConcurrentModificationException` | No |
| Unexpected modification | May throw `ConcurrentModificationException` | Usually continues using the snapshot |
| Iterator removal | Supported by many implementations | Unsupported by `CopyOnWriteArrayList` |
| Main trade-off | Detects certain unexpected modifications | Provides stable traversal, but may use extra memory |

### Common Situations That Cause ConcurrentModificationException

#### Scenario 1: Adding an element during enhanced for traversal
```java
for (String product : products) {

    if (product.equals("Laptop")) {
        products.add("Monitor");
    }
}
```
Unsafe

The enhanced for loop uses an Iterator for an Iterable collection. Adding directly to the collection can structurally modify it while the Iterator is active.

#### Scenario 2: Removing an element during enhanced for traversal
```java
for (String product : products) {

    if (product.equals("Mouse")) {
        products.remove(product);
    }
}
```
Unsafe

Use Iterator.remove() or removeIf() instead.

#### Scenario 3: Removing using another reference
Even if we use a different variable pointing to the same List, the problem remains
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");

List<String> anotherReference = products;

Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        anotherReference.remove(product);
    }
}
```
Both variables refer to the same underlying List.

The modification is still external to the Iterator.

#### Scenario 4: Modifying a Map while iterating
```java
for (Integer id : products.keySet()) {
    products.put(105, "Webcam");
}
```
Adding a new key is a structural modification and can cause ConcurrentModificationException

#### Scenario 5: Modifying the collection from another thread
```text
Thread A: Iterates over ArrayList
Thread B: Adds an element to the same ArrayList
```
The Iterator may detect the modification and throw ConcurrentModificationException.

But detection is not guaranteed. Concurrent access to an ordinary ArrayList still requires an appropriate synchronization strategy.

### How to Avoid ConcurrentModificationException
Choose the approach based on what we actually need to do.

#### Option 1: Use Iterator's remove()
Best when we need conditional removal while traversing.
```java
Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.startsWith("M")) {
        iterator.remove();
    }
}
```
#### Option 2: Use removeIf()
Best when removal is based on a condition.
```java
products.removeIf(product -> product.startsWith("M"));
```

#### Option 3: Use ListIterator
Best when traversing a List and we need to add, remove or replace elements at the current cursor position.
```java
ListIterator<String> iterator = products.listIterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        iterator.set("Mechanical Keyboard");
    }
}
```

#### Option 4: Iterate over a copy
Best when we want to traverse a snapshot-like copy while modifying the original collection.

```java
List<String> productsCopy = new ArrayList<>(products);

for (String product : productsCopy) {

    if (product.startsWith("M")) {
        products.remove(product);
    }
}
```
The Iterator is traversing productsCopy, while removals happen in products.

This avoids modifying the collection being traversed.

However, the copy has a memory cost of O(n), and this approach is not automatically thread-safe if other threads also access or modify the original List.

#### Option 5: Use a suitable concurrent collection
If multiple threads genuinely need to access and modify shared data, choose an appropriate concurrent collection.

Examples:
- CopyOnWriteArrayList
- ConcurrentHashMap
- ConcurrentLinkedQueue
- BlockingQueue implementations

### ConcurrentModificationException vs IllegalStateException
These two exceptions are sometimes confused.

| Exception | Meaning | Example |
|---|---|---|
| `ConcurrentModificationException` | Iterator detects an unexpected structural modification during iteration. | Directly adding an element to an `ArrayList` while iterating over it. |
| `IllegalStateException` | An operation is called when the object's current state does not allow it. | Calling `iterator.remove()` before `next()`. |

Example of IllegalStateException:
```java
Iterator<String> iterator = products.iterator();

iterator.remove();
```

Example of ConcurrentModificationException:
```java
Iterator<String> iterator = products.iterator();

products.add("Monitor");

iterator.next();
```
In the second example, the exact point of detection depends on the Iterator implementation. For a typical ArrayList Iterator, the modification is detected when the relevant check is performed.

