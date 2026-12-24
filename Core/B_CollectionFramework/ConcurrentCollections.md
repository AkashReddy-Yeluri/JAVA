## Concurrent Collections
Concurrent Collections are designed to support access by multiple threads while providing appropriate thread-safety guarantees

Java applications frequently process multiple requests simultaneously. Different threads may need to read, add, update or remove data from shared collections.

For example, consider an e-commerce application:
- Multiple users are checking product availability.
- Multiple orders are updating inventory.
- Background threads are processing payments.
- Multiple requests are accessing cached product information.

If all these threads access an ordinary HashMap or ArrayList without proper coordination, we can encounter race conditions and inconsistent behaviour.

Java provides concurrent collection implementations to address these requirements.

### Why Do We Need Concurrent Collections?
First, let's understand the problem with ordinary collections.

Consider:
```java
List<String> products = new ArrayList<>();
```
Two threads access this List:
```text
Thread A                   Thread B
   |                          |
   | Add Laptop               |
   |                          |
   |                          | Add Keyboard
   |                          |
   | Read products            |
   |                          |
   |                          | Remove Laptop
```
An ordinary ArrayList is not designed to provide thread-safe concurrent modification.

This can result in:
- Race conditions.
- Inconsistent data.
- Unexpected results.
- Data visibility problems.
- Exceptions during iteration.
- Incorrect application behaviour.

#### What is a race condition?
A race condition occurs when the correctness of a program depends on the timing or ordering of operations performed by multiple threads.

Consider:
```java
class Inventory {

    private int stock = 10;

    public void reduceStock() {
        stock--;
    }

    public int getStock() {
        return stock;
    }
}
```
Suppose two threads execute reduceStock() simultaneously.

We might expect:
```text
Initial stock = 10
Thread A reduces stock
Thread B reduces stock
Expected stock = 8
```
But stock-- is not one indivisible operation. It involves reading, decrementing and writing.

Both threads can read 10, both calculate 9, and both write 9.

The final result could be:
```text
Actual stock = 9
```
This is a lost update.

Concurrent collections help protect collection operations, but remember that they do not automatically make every operation on the objects stored inside them thread-safe

#### What Are Concurrent Collections?
Concurrent Collections are collection implementations designed to support concurrent access by multiple threads.

They provide different guarantees depending on the implementation.

Important Java concurrent collection classes include:

| Collection | Purpose |
|---|---|
| `ConcurrentHashMap` | Thread-safe Map designed for concurrent access. |
| `CopyOnWriteArrayList` | Thread-safe List optimised for frequent reads and infrequent writes. |
| `CopyOnWriteArraySet` | Thread-safe Set optimised for frequent reads and infrequent writes. |
| `ConcurrentLinkedQueue` | Non-blocking concurrent Queue. |
| `ConcurrentLinkedDeque` | Non-blocking concurrent Deque. |
| `ConcurrentSkipListMap` | Concurrent sorted Map. |
| `ConcurrentSkipListSet` | Concurrent sorted Set. |
| `ArrayBlockingQueue` | Bounded blocking Queue. |
| `LinkedBlockingQueue` | Blocking Queue (optionally bounded). |
| `PriorityBlockingQueue` | Blocking priority Queue (unbounded). |
| `DelayQueue` | Blocking Queue for elements that become available after a specified delay. |
| `SynchronousQueue` | Queue that supports direct handoff between threads; it does not store elements. |

Most of these classes belong to:
```java
java.util.concurrent
```

Main difference from ordinary collections

| Aspect | Ordinary Collections | Concurrent Collections |
|---|---|---|
| Thread safety | Usually not thread-safe for concurrent mutation | Designed with concurrency guarantees |
| Synchronization | May require external synchronization | Many operations provide internal thread safety |
| Iterator behaviour | Iterators may be fail-fast | Iterators may be weakly consistent or snapshot-based |
| Shared mutable state | Not necessarily suitable without synchronization | Designed for specific concurrent access patterns |


### ConcurrentHashMap
ConcurrentHashMap is a thread-safe implementation of the Map interface.

It allows multiple threads to access and modify a Map concurrently without requiring the application to synchronize every individual operation.

Package:
```java
java.util.concurrent.ConcurrentHashMap
```
Example:
```java
ConcurrentHashMap<Integer, String> products = new ConcurrentHashMap<>();

products.put(101, "Laptop");
products.put(102, "Keyboard");
products.put(103, "Mouse");

System.out.println(products.get(101)); //Laptop
```

#### Why do we need ConcurrentHashMap?
Imagine a backend application with multiple request-processing threads.

All threads need access to a shared product cache.

Using an ordinary HashMap with concurrent modifications can cause unsafe behaviour.

ConcurrentHashMap is designed for this scenario.

#### Important properties
1. Thread-safe for its supported operations.
2. Allows concurrent retrieval and update operations.
3. Does not allow null keys.
4. Does not allow null values.
5. Does not provide a guaranteed iteration order.
6. Its Iterators are weakly consistent.
7. It does not support locking the entire Map using the Map object's intrinsic monitor as a way to coordinate all operations.

#### Why are null keys and values not allowed?
Consider:
```java
map.get(101);
```
Suppose this returns null.

That could mean:
- Key 101 does not exist.
- Key 101 exists but has a null value

ConcurrentHashMap avoids this ambiguity by disallowing null values.

It also disallows null keys.

This is especially useful when multiple threads are accessing the Map because the absence of a mapping can be represented unambiguously by null from get().

#### Internal Working of ConcurrentHashMap
First, remember how ordinary HashMap works:
- It uses an array of buckets.
- A key's hash determines the bucket.
- Collisions are handled using linked nodes or tree bins.
- It is not designed for concurrent modifications without external coordination.

ConcurrentHashMap also uses hash-based storage, but its concurrency mechanisms are different.

| Java Version | Important Internal Approach |
|---|---|
| Java 7 | Segment-based locking |
| Java 8 and later | CAS, `synchronized` locking on individual bins, and other coordination mechanisms |

`Java 7: Segment-based locking`

In older implementations, ConcurrentHashMap divided the Map into multiple Segments.

Each Segment acted approximately like an independently locked HashMap.
![img.png](Segment.png)

For example:
- Thread A updates Segment 1.
- Thread B updates Segment 2.

Both operations could proceed concurrently because they did not need the same Segment lock.

`Java 8+: CAS and synchronized bin locking`

Java 8 redesigned ConcurrentHashMap.

It does not use the old Segment-based architecture.

Its main mechanisms include:
1. CAS (Compare-And-Swap).
2. synchronized locking on individual bins when necessary.
3. Volatile reads and writes.
4. Cooperative resizing.

Let's understand them individually.
1. CAS — Compare-And-Swap
CAS is an atomic operation.

It compares a memory location's current value with an expected value.
- If they match, it updates the value.
- If they do not match, the update fails.
```text
Current value = A
Expected value = A
New value = B

CAS succeeds.

Current value becomes B.
```
But:
```text
Current value = A
Expected value = C
New value = B

CAS fails.

Current value remains A.
```
ConcurrentHashMap uses CAS in appropriate situations to update shared internal state without acquiring a traditional lock for every operation.

For example, when inserting into an empty bucket, a thread can attempt an atomic insertion.

If another thread wins the race and inserts first, the CAS attempt fails, and the operation retries or follows another path.

2. Synchronized locking on individual bins
   
What happens when a bucket already contains an element?

Multiple threads may attempt to update the same bucket.

ConcurrentHashMap uses synchronization on the relevant bin's head node in important update paths.
![img.png](SyncLocking.png)

This reduces contention compared with locking the entire Map for every update.

It is important to understand that the internal implementation is more sophisticated than simply locking one bucket in every situation. CAS, volatile fields, forwarding nodes and specialised tree-bin logic are also involved.

3. Cooperative resizing

ConcurrentHashMap can resize its internal table when necessary.

During resizing, multiple threads can help transfer bins to the new table.

This is called cooperative resizing.

A special forwarding node helps indicate that a bin has moved and allows other operations to find the correct table.

This is an implementation detail worth knowing for deeper interviews, but we don't need to memorise every source-code path.

Interview summary

A good answer:

"Java 7 ConcurrentHashMap used Segment-based locking. From Java 8 onwards, it uses a combination of CAS operations, synchronized locking on individual bins, volatile access and cooperative resizing. This allows concurrent operations with less contention than locking the entire Map."

#### ConcurrentHashMap Important Methods
ConcurrentHashMap provides useful atomic operations.

These are particularly important in multithreaded applications.

1. putIfAbsent()
   
Adds a mapping only if the key is not already present.
```java
ConcurrentHashMap<Integer, String> products = new ConcurrentHashMap<>();

products.putIfAbsent(101, "Laptop");

products.putIfAbsent(101, "Gaming Laptop");

System.out.println(products.get(101)); // Laptop
```
The second operation does not replace the existing value.

This is useful when multiple threads may try to initialise the same mapping.

2. remove(key, value)
   
Removes the mapping only if both the key and expected value match.
```java
products.remove(101, "Laptop");
```
This is a conditional atomic removal.

If the value has changed to something else, the mapping is not removed.

3. replace()
   
Replaces an existing value.
```java
products.replace(101, "Gaming Laptop");
```
Conditional replacement:
```java
products.replace(
    101,
    "Gaming Laptop",
    "Business Laptop"
);
```
The second form replaces the value only if the current value matches the expected old value

4. computeIfAbsent()

Computes and inserts a value only when the key is absent or currently mapped to null.

Because ConcurrentHashMap does not allow null values, the relevant case is an absent key.
```java
ConcurrentHashMap<Integer, String> productCache = new ConcurrentHashMap<>();

String product = productCache.computeIfAbsent(101, id -> loadProductFromDatabase(id)
);
```
The mapping function is applied atomically for the key.

This is useful for cache population.

Important: The mapping function should be short and simple. It should not attempt to update other mappings in the same Map in ways that cause recursive updates or interfere with the computation

5. computeIfPresent()

Computes a new value only when the key is already present.
```java
productCache.computeIfPresent(101,(id, existingProduct) -> existingProduct + " - Updated");
```

6. compute()

Computes a new value whether the key exists or not.
```java
productCache.compute(101,(id, existingProduct) -> "Premium Laptop");
```
If the remapping function returns null, the mapping is removed or remains absent.

7. merge()

Useful when we want to combine a new value with an existing value.

Consider an application counting product orders:
```java
ConcurrentHashMap<Integer, Integer> orderCounts = new ConcurrentHashMap<>();

orderCounts.merge(101, 1, Integer::sum);
orderCounts.merge(101, 1, Integer::sum);
orderCounts.merge(102, 1, Integer::sum);
```
```text
101 = 2
102 = 1
```
The merge operation for a given key is atomic.

#### Important methods reference

| Method | Purpose |
|---|---|
| `putIfAbsent()` | Inserts the key-value pair only if the key is not already mapped to a value. |
| `remove(key, value)` | Removes the mapping only if the specified key is currently mapped to the specified value. |
| `replace(key, value)` | Replaces the value only if the key already exists. |
| `replace(key, old, new)` | Replaces the value only if the key is currently mapped to the specified old value. |
| `computeIfAbsent()` | Computes and inserts a value only if the key is absent or currently mapped to `null`. |
| `computeIfPresent()` | Computes a new value only if the key is present and mapped to a non-null value. |
| `compute()` | Computes a new value for the key regardless of whether a mapping currently exists. |
| `merge()` | Combines the existing value with the supplied value using a remapping function, or inserts the supplied value if no non-null mapping exists. |

These methods provide atomicity for the individual mapping operation. They do not automatically make a sequence of several separate operations atomic.

#### Iterating Through ConcurrentHashMap
ConcurrentHashMap provides weakly consistent Iterators.

What does that mean?

An Iterator:
- Does not throw ConcurrentModificationException simply because other threads modify the Map.
- Can reflect some modifications made after the Iterator is created.
- Is not guaranteed to reflect every modification made during traversal.
- Does not represent a fixed snapshot of the Map.
- Traverses without locking the entire Map.

Example:
```java
ConcurrentHashMap<Integer, String> products =
        new ConcurrentHashMap<>();

products.put(101, "Laptop");
products.put(102, "Keyboard");
products.put(103, "Mouse");

Iterator<Integer> iterator = products.keySet().iterator();

products.put(104, "Monitor");

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```
The Iterator may observe "Monitor", but we must not depend on it being observed.

This differs from CopyOnWriteArrayList, where an Iterator traverses a snapshot.

#### Fail-fast vs weakly consistent
| Feature | Fail-fast Iterator | Weakly Consistent Iterator |
|---|---|---|
| Example | `ArrayList` | `ConcurrentHashMap` |
| Unexpected concurrent changes | May throw `ConcurrentModificationException` (CME) | Does not throw CME merely because of concurrent modifications |
| Snapshot | No | No |
| May reflect later changes | Not guaranteed | May reflect some concurrent changes |
| Traversal | Best-effort modification detection | Traversal designed to tolerate concurrent updates |

#### Can we remove elements using ConcurrentHashMap's Iterator?
Its Iterators do not support remove().

Calling iterator.remove() throws UnsupportedOperationException.

Instead, use the Map's supported removal methods:
```java
products.remove(102);
```
Or conditional removal:
```java
products.remove(102, "Keyboard");
```

#### ConcurrentHashMap vs HashMap vs Hashtable
| Feature | HashMap | Hashtable | ConcurrentHashMap |
|---|---|---|---|
| Thread-safe | No | Yes | Yes |
| Null key | One allowed | Not allowed | Not allowed |
| Null values | Allowed | Not allowed | Not allowed |
| Synchronization | None by default | Synchronized methods | Fine-grained concurrency mechanisms |
| Concurrent reads | No thread-safety guarantee | Synchronized access | Supported |
| Iterator behaviour | Fail-fast | Fail-fast | Weakly consistent |
| Performance under concurrency | Not suitable without coordination | Often high contention | Better concurrent scalability |
| Legacy status | Modern general-purpose Map | Legacy class | Modern concurrent Map |

### CopyOnWriteArrayList (Can be skipped not so important)
`CopyOnWriteArrayList` is a thread-safe implementation of the List interface

It is particularly useful when:
- Reads are frequent.
- Writes are relatively rare.
- Traversal needs a stable snapshot.
- Multiple threads need to access a shared List

Example:
```java
CopyOnWriteArrayList<String> products = new CopyOnWriteArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");
```

#### Why is it called CopyOnWriteArrayList?
Because when a modification occurs, it creates a new backing array rather than changing the array currently used by existing Iterators.

(A backing array is the actual internal array in memory that a collection uses to store its elements)

Consider:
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
O/p:
```text
Laptop
Keyboard
Mouse
```
The Iterator uses the array snapshot captured when it was created.

It does not include "Monitor".

Monitor is not printed because the Iterator was created before Monitor was added.

Conceptually:
1. The current array contains existing elements.
2. A thread requests a modification.
3. The implementation creates a new array.
4. Existing elements are copied into the new array.
5. The requested change is applied.
6. The List publishes the new array.
7. Existing Iterators continue to use their old array snapshot.

Important properties
- Thread-safe for its supported List operations.
- Allows null elements.
- Reads generally do not require acquiring the same write lock used by modifications.
- Writes are relatively expensive because a new array is created.
- Iterators are snapshot-based.
- Iterator modification methods are unsupported.

#### Why is it good for read-heavy applications?
Imagine an application that maintains a list of registered event listeners.
- Many threads read the listeners.
- New listeners are registered occasionally.
- Existing listeners are rarely removed.

CopyOnWriteArrayList can be useful because reads and iteration are common, while modifications are relatively rare.

#### When should we avoid it?
Suppose an application stores 100,000 frequently changing product records.

If multiple threads constantly add and remove products, repeatedly copying the backing array becomes expensive.

The write operation has O(n) copying cost.

Therefore, CopyOnWriteArrayList is not a good choice for write-heavy workloads.

#### CopyOnWriteArraySet
CopyOnWriteArraySet is a thread-safe Set implementation backed by a CopyOnWriteArrayList.

It provides:
- No duplicate elements.
- Snapshot-based iteration.
- Thread-safe supported operations.
- Read-heavy usage characteristics.

Example:
```java
CopyOnWriteArraySet<String> activeUsers = new CopyOnWriteArraySet<>();

activeUsers.add("Alice");
activeUsers.add("Bob");
activeUsers.add("Alice");

System.out.println(activeUsers);
```
Alice, Bob -> Only one "Alice" is stored.

#### When would we use it?
Examples:
- Event listener registries.
- Small sets of registered callbacks.
- Application configuration that changes rarely but is read frequently.

It is not suitable for large, frequently changing Sets because writes may require copying the backing array and checking for duplicates.

### Concurrent Queues
Java provides concurrent Queue implementations for situations where multiple threads need to add and retrieve elements

There are two broad categories worth understanding:
1. Non-blocking concurrent queues.
2. Blocking queues.

#### ConcurrentLinkedQueue
ConcurrentLinkedQueue is a thread-safe, non-blocking FIFO Queue.

Package:
```java
java.util.concurrent.ConcurrentLinkedQueue
```

Example:
```java
ConcurrentLinkedQueue<String> tasks = new ConcurrentLinkedQueue<>();

tasks.offer("Process Payment");
tasks.offer("Send Email");
tasks.offer("Generate Invoice");

System.out.println(tasks.poll());
```

Output:
```text
Process Payment
```

#### Important properties
- Thread-safe.
- FIFO ordering.
- Non-blocking operations.
- Does not allow null elements.
- Uses a linked-node structure.
- Its Iterators are weakly consistent.

#### What does non-blocking mean?
Non-blocking means that an operation does not wait for another thread to release a traditional lock before it can make progress.

ConcurrentLinkedQueue uses CAS-based coordination.

It is based on a linked structure with atomic updates to its internal node references.

This does not mean every operation completes instantly or that threads can never experience contention. It means the implementation provides non-blocking progress guarantees rather than relying on a traditional blocking lock for its main Queue operations.

#### Common methods

| Method | Purpose |
|---|---|
| `offer(e)` | Inserts an element and returns `true` on success or `false` if insertion fails due to capacity restrictions. |
| `poll()` | Retrieves and removes the head, or returns `null` if the Queue is empty. |
| `peek()` | Retrieves the head without removing it, or returns `null` if the Queue is empty. |
| `isEmpty()` | Checks whether the Queue is empty. |
| `size()` | Returns the number of elements in the Queue. |
| `remove(Object o)` | Removes the first matching element, returning `true` if removed or `false` if not found. |
| `contains(Object o)` | Checks whether the Queue contains a matching element. |

**_Important_**: size() may require traversal and can be O(n). It is also an observation that can become outdated immediately under concurrent modifications.

Practical application

Imagine a system that receives background tasks from multiple request-processing threads.
```java
ConcurrentLinkedQueue<String> taskQueue = new ConcurrentLinkedQueue<>();
```
Multiple producer threads can add tasks:
```java
taskQueue.offer("Send Invoice");
taskQueue.offer("Send Confirmation Email");
```
A worker thread can retrieve them:
```java
String task = taskQueue.poll();
```
If the Queue is empty, poll() returns null.

The worker must decide how to handle an empty Queue, such as retrying, sleeping, or using a different blocking Queue.

#### ConcurrentLinkedDeque
ConcurrentLinkedDeque is a thread-safe, non-blocking Deque.

It supports insertion and removal from both ends.

Example:
```java
ConcurrentLinkedDeque<String> history = new ConcurrentLinkedDeque<>();

history.offerFirst("Page A");
history.offerLast("Page B");
history.offerLast("Page C");

System.out.println(history.pollFirst());
System.out.println(history.pollLast());
```
O/p:
```text
Page A
Page C
```
#### Important methods
| Method | Purpose |
|---|---|
| `offerFirst(e)` | Inserts an element at the front. Returns `false` if insertion fails due to capacity restrictions. |
| `offerLast(e)` | Inserts an element at the end. Returns `false` if insertion fails due to capacity restrictions. |
| `pollFirst()` | Retrieves and removes the front element, or returns `null` if empty. |
| `pollLast()` | Retrieves and removes the last element, or returns `null` if empty. |
| `peekFirst()` | Retrieves the front element without removing it, or returns `null` if empty. |
| `peekLast()` | Retrieves the last element without removing it, or returns `null` if empty. |
| `removeFirstOccurrence(Object o)` | Removes the first matching occurrence and returns `true`, or returns `false` if not found. |
| `removeLastOccurrence(Object o)` | Removes the last matching occurrence and returns `true`, or returns `false` if not found. |

#### When should we use it?
Use ConcurrentLinkedDeque when multiple threads need to access a shared double-ended Queue.

Examples include:
- Concurrent task scheduling.
- Shared work queues.
- Work-stealing-style application structures (though specialised ForkJoinPool structures are generally used for actual work stealing).

Its Iterators are weakly consistent.

### BlockingQueue
A BlockingQueue is a Queue designed for producer-consumer scenarios.

It provides operations that can wait when necessary.

This is different from ConcurrentLinkedQueue.

#### What is the Producer-Consumer problem?
Imagine an application that processes customer orders.
- Producer threads generate orders.
- Consumer threads process orders.

The Producer puts orders into a Queue.

The Consumer retrieves orders from the Queue.
![img.png](ProducerConsumerProb.png)

#### What does blocking mean?
There are two important situations.

Situation 1: Queue is empty

A Consumer calls:
```java
taskQueue.take();
```
If the Queue is empty, the Consumer waits until an element becomes available.

Situation 2: Queue is full

For a bounded BlockingQueue, a Producer calls:
```java
taskQueue.put(task);
```
If the Queue is full, the Producer waits until space becomes available.

This is useful because we don't need to write all the waiting and notification logic ourselves.

#### BlockingQueue method comparison

| Operation | Throws Exception | Returns Special Value | Blocks |
|---|---|---|---|
| Insert | `add(e)` | `offer(e)` | `put(e)` |
| Remove | `remove()` | `poll()` | `take()` |
| Examine | `element()` | `peek()` | No blocking equivalent |

There are also timed methods:
```java
offer(element, timeout, unit);
poll(timeout, unit);
```
These wait up to the specified time.

Important implementations

| Implementation | Description |
|---|---|
| `ArrayBlockingQueue` | Bounded BlockingQueue backed by an array. |
| `LinkedBlockingQueue` | BlockingQueue backed by linked nodes, with an optional capacity limit. |
| `PriorityBlockingQueue` | Unbounded BlockingQueue that retrieves elements in priority order. |
| `DelayQueue` | BlockingQueue whose elements become available for retrieval only after their delay expires. |
| `SynchronousQueue` | Direct handoff between a producer and a consumer, with no internal storage capacity. |

1. ArrayBlockingQueue

A bounded BlockingQueue backed by an array.
```java
BlockingQueue<String> tasks = new ArrayBlockingQueue<>(3);

tasks.put("Task A");
tasks.put("Task B");
tasks.put("Task C");
```
Capacity is 3.

A fourth put() waits until space becomes available.

Important characteristics:
- Fixed capacity.
- FIFO ordering.
- Uses a circular array.
- Supports optional fairness policy.
- Does not allow null elements.

2. LinkedBlockingQueue

A BlockingQueue backed by linked nodes.
```java
BlockingQueue<String> tasks = new LinkedBlockingQueue<>(100);
```
This Queue has a capacity of 100.

If no capacity is specified, its maximum capacity is Integer.MAX_VALUE.

It is important to specify a practical capacity in many applications so that producers cannot cause an unbounded accumulation of pending work.

3. PriorityBlockingQueue

A thread-safe BlockingQueue that retrieves elements according to priority.
```java
PriorityBlockingQueue<Integer> tasks = new PriorityBlockingQueue<>();

tasks.offer(30);
tasks.offer(10);
tasks.offer(20);

System.out.println(tasks.poll()); //10
```
Important:
- It is not bounded in the ordinary capacity sense.
- It uses priority ordering.
- Its Iterator does not guarantee sorted traversal.
- It does not allow null elements.
- Equal-priority elements are not guaranteed to be returned in insertion order.

4. DelayQueue

A DelayQueue holds elements until their delay has expired.

Elements must implement Delayed.

Example use cases:
- Scheduled expiration of temporary data.
- Delayed retry tasks.
- Time-based task processing.

5. SynchronousQueue

SynchronousQueue is a special BlockingQueue that does not store elements in the usual sense.

It supports direct handoff between a producer and consumer.

A producer's insertion must be matched by a consumer's removal.

Typical use case: direct task handoff between threads.

#### BlockingQueue vs ConcurrentLinkedQueue

| Feature | `ConcurrentLinkedQueue` | `BlockingQueue` |
|---|---|---|
| Thread-safe | Yes | Yes |
| Non-blocking operations | Yes | Supports both blocking and non-blocking operations |
| Wait when empty | No; `poll()` returns `null` | `take()` waits for an element |
| Wait when full | Not applicable; unbounded | `put()` waits for space if bounded and full |
| Common use | Concurrent FIFO access without waiting for elements | Producer-consumer processing with waiting |


### Concurrent Sorted Collections
Java also provides concurrent implementations of sorted Maps and Sets.

1. ConcurrentSkipListMap

A thread-safe sorted Map.

It implements the ConcurrentNavigableMap interface.

Example:
```java
ConcurrentSkipListMap<Integer, String> employees = new ConcurrentSkipListMap<>();

employees.put(103, "Employee C");
employees.put(101, "Employee A");
employees.put(102, "Employee B");

System.out.println(employees); //{101=Employee A, 102=Employee B, 103=Employee C}
```
It maintains keys in sorted order.

Important features
- Thread-safe.
- Sorted by natural ordering or supplied Comparator.
- Does not allow null keys or values.
- Supports range queries.
- Iterators are weakly consistent.
- Uses a skip-list data structure.

#### What is a Skip List?
A Skip List is a layered linked-list structure that allows faster searching than an ordinary linked list.

An ordinary linked list requires O(n) traversal for searching.

A Skip List uses additional forward links at different levels to skip over multiple nodes.

![img.png](SkipList.png)

Searching starts from a higher level and moves down when the next step would pass the target.

Expected search, insertion and removal complexity is O(log n).

2. ConcurrentSkipListSet

A thread-safe sorted Set.

Example:
```java
ConcurrentSkipListSet<Integer> employeeIds = new ConcurrentSkipListSet<>();

employeeIds.add(103);
employeeIds.add(101);
employeeIds.add(102);

System.out.println(employeeIds); // [101, 102, 103]
```
It is backed by a ConcurrentSkipListMap.

Use it when we need:
- Unique elements.
- Sorted ordering.
- Concurrent access.
- Range-based operations.

#### Concurrent sorted collections vs TreeMap and TreeSet

| Feature | TreeMap / TreeSet | ConcurrentSkipListMap / ConcurrentSkipListSet |
|---|---|---|
| Sorted | Yes | Yes |
| Thread-safe | No | Yes |
| Internal structure | Red-Black Tree | Skip List |
| Lookup | O(log n) | Expected O(log n) |
| Iterators | Fail-fast | Weakly consistent |
| Concurrent updates | Require external coordination | Supported |

#### Synchronized Collections vs Concurrent Collections
Java provides synchronized wrappers through the Collections utility class.

Examples:
```java
List<String> products =
        Collections.synchronizedList(new ArrayList<>());

Set<String> categories =
        Collections.synchronizedSet(new HashSet<>());

Map<Integer, String> productMap =
        Collections.synchronizedMap(new HashMap<>());
```
These wrappers synchronise access to the underlying collection.

How are synchronized wrappers different from concurrent collections?

| Feature | Synchronized wrappers | Concurrent collections |
|---|---|---|
| Example | `Collections.synchronizedMap()` | `ConcurrentHashMap` |
| Thread-safe operations | Yes, through synchronization | Yes, through implementation-specific mechanisms |
| Locking approach | Generally a common wrapper monitor | Varies by collection |
| Concurrent reads | Can contend for the same monitor | Often allows more concurrency |
| Iteration | Requires external synchronization on the wrapper | Depends on the collection |
| Iterator behaviour | Usually fail-fast | Often weakly consistent or snapshot-based |

#### Important: Synchronizing iteration
Consider:
````java
Map<Integer, String> products =
        Collections.synchronizedMap(new HashMap<>());

products.put(101, "Laptop");
products.put(102, "Keyboard");
products.put(103, "Mouse");
````

Correct traversal:
```java
synchronized (products) {

    for (Map.Entry<Integer, String> entry :
            products.entrySet()) {

        System.out.println(
            entry.getKey() + " : " + entry.getValue()
        );
    }
}
```
Why is synchronization necessary?

Because the synchronized wrapper does not automatically hold its monitor throughout an entire iteration.

Another thread could modify the Map between Iterator operations unless the traversal is coordinated.

#### When should we choose each?
Synchronized wrapper:
- We have an ordinary collection that needs synchronized access.
- We want a simple wrapper around an existing collection.
- We can coordinate compound operations and iteration properly.
  
Concurrent collection:
- Multiple threads frequently access the collection.
- We need concurrency-specific operations.
- We want suitable concurrent traversal behaviour.
- We want to avoid unnecessary contention from a single shared monitor.

#### Quick Comparison of Concurrent Collections
This table is useful for choosing the correct implementation.

| Collection | Ordering | Iteration | Best suited for |
|---|---|---|---|
| `ConcurrentHashMap` | No guaranteed order | Weakly consistent | Concurrent key-value access |
| `CopyOnWriteArrayList` | List order | Snapshot | Read-heavy List |
| `CopyOnWriteArraySet` | Insertion order | Snapshot | Read-heavy Set |
| `ConcurrentLinkedQueue` | FIFO | Weakly consistent | Non-blocking task Queue |
| `ConcurrentLinkedDeque` | Front-to-back or back-to-front | Weakly consistent | Concurrent Deque |
| `ArrayBlockingQueue` | FIFO | Weakly consistent | Bounded producer-consumer Queue |
| `LinkedBlockingQueue` | FIFO | Weakly consistent | Producer-consumer processing |
| `PriorityBlockingQueue` | Priority at the head | Weakly consistent; not sorted | Concurrent priority processing |
| `DelayQueue` | Earliest expiration at the head | Weakly consistent; not sorted | Delayed tasks |
| `SynchronousQueue` | Direct handoff; no stored elements | Empty iterator | Producer-consumer handoff |
| `ConcurrentSkipListMap` | Sorted keys | Weakly consistent | Concurrent sorted Map |
| `ConcurrentSkipListSet` | Sorted elements | Weakly consistent | Concurrent sorted Set |


### Real-World Application Examples
Let's connect these concepts to actual application development.

#### Scenario 1: Product cache
An application frequently reads product information, while multiple threads update the cache.

Suitable choice:
```java
ConcurrentHashMap<Integer, Product> productCache = new ConcurrentHashMap<>();
```
Reason:
- Concurrent key-value access.
- Atomic cache population methods.
- Good general-purpose concurrent Map.

#### Scenario 2: Event listener registry
An application frequently reads registered listeners, but listeners are added or removed only occasionally.

Suitable choice:
```java
CopyOnWriteArrayList<EventListener> listeners = new CopyOnWriteArrayList<>();
```
Reason:
- Frequent iteration.
- Snapshot traversal.
- Infrequent modifications.

#### Scenario 3: Background order processing
Multiple request threads generate orders, and background workers process them.

Suitable choice:
```java
BlockingQueue<Order> orderQueue = new ArrayBlockingQueue<>(500);
```
Reason:
- Bounded capacity.
- Producer-consumer coordination.
- Producers can wait when the Queue is full.
- Consumers can wait when the Queue is empty.

#### Scenario 4: Shared task queue without blocking
Multiple threads need to add and retrieve tasks, but blocking operations are not required.

Suitable choice:
```java
ConcurrentLinkedQueue<Task> tasks = new ConcurrentLinkedQueue<>();
```

#### Scenario 5: Concurrent sorted employee records
An application needs concurrent access to employee records ordered by employee ID.

Suitable choice:
```java
ConcurrentSkipListMap<Integer, Employee> employees = new ConcurrentSkipListMap<>();
```
Reason:
- Sorted keys.
- Concurrent access.
- Range operations.

#### Common Mistakes and Interview Traps

| Incorrect assumption | Correct understanding |
|---|---|
| `ConcurrentHashMap` allows null values. | It does not allow null keys or values. |
| `ConcurrentHashMap` uses segment locking in Java 8+. | Java 8+ uses CAS and bin-level synchronization mechanisms. |
| `ConcurrentHashMap` iterator is snapshot-based. | It is weakly consistent. |
| `CopyOnWriteArrayList` iterator sees later additions. | It uses a snapshot and does not see later additions. |
| `CopyOnWriteArrayList` is best for frequent writes. | It is best suited for frequent reads and infrequent writes because mutations typically copy the underlying array. |
| `ConcurrentLinkedQueue` blocks when empty. | `poll()` returns `null` when empty. |
| Every concurrent Queue is a `BlockingQueue`. | `ConcurrentLinkedQueue` is a non-blocking Queue. |
| `PriorityBlockingQueue` iterator is sorted. | Iteration is not guaranteed to be sorted; repeated `poll()` retrieves elements in priority order. |
| A thread-safe collection makes compound operations atomic. | Only operations with explicit atomicity guarantees are atomic; separate calls may require coordination. |
| A synchronized wrapper automatically makes iteration safe. | External synchronization on the wrapper is required during iteration. |
| Fail-fast and weakly consistent iterators are the same. | Fail-fast iterators may detect unexpected structural changes and throw `ConcurrentModificationException`; weakly consistent iterators tolerate concurrent updates. |

