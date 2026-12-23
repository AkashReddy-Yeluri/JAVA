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
The Iterator may observe "Monitor", but you must not depend on it being observed.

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


