## Choosing the Right Collection

#### The fundamental decision-making framework
Never select a collection simply because it is familiar or because one operation is faster.

For example, ArrayList provides excellent indexed access, but if our application repeatedly needs to check whether a product ID exists, a HashSet may be a better choice.

#### Before selecting a collection, ask these questions:
![img.png](FundamentalQuestions.png)

These questions should be answered before selecting the implementation.

#### Collection selection decision tree
![img.png](CollectionSelection.png)

This is a starting point, not an absolute rule. After selecting the category, evaluate ordering, concurrency and operation costs.

### Factor 1 — Data access patterns
A data access pattern describes how our application reads, inserts, updates and removes data. 
The same collection can be excellent for one pattern and poor for another.

#### 1. Indexed access
Suppose an application displays a list of products and frequently retrieves a product by its position.

```java
List<String> products = new ArrayList<>(List.of("Keyboard", "Mouse", "Monitor"));

String product = products.get(1);
products.set(1, "Wireless Mouse");
```
An ArrayList stores references in a resizable array, so it can access an index directly. 
A LinkedList must traverse nodes from one end to reach an arbitrary index

![img.png](PreferArrayList.png)

Decision: Prefer ArrayList for frequent indexed access and general-purpose lists.

#### 2. Key-based access
Suppose an order service needs to retrieve an order using its unique order ID.

```java
Map<Long, String> ordersById = new HashMap<>();

ordersById.put(1001L, "Laptop");
ordersById.put(1002L, "Monitor");

String order = ordersById.get(1002L);
```
If we store orders only in a list, finding an order by ID generally requires scanning the list, unless we maintain a separate index or sorted structure.

| Implementation | Lookup | Best fit |
|---|---|---|
| `ArrayList` | O(n) by arbitrary ID; O(1) by index | Sequences and positional access |
| `HashMap` | O(1) average by key | Lookup by unique key |
| `LinkedHashMap` | O(1) average by key | Lookup with predictable iteration order |
| `TreeMap` | O(log n) by key | Sorted keys and range queries |
| `ConcurrentHashMap` | O(1) average by key | Concurrent key-based access |

A map is useful when we need an association between a key and a value. 
Remember that Map is part of the Collections Framework but does not extend Collection.

#### 3. Membership checking
Suppose we need to check whether an order has already been processed.

```java
Set<Long> processedOrderIds = new HashSet<>();

processedOrderIds.add(1001L);
processedOrderIds.add(1002L);

boolean alreadyProcessed = processedOrderIds.contains(1001L);
```

If we only need membership and not an associated value, a Set expresses the requirement more clearly than a map.
- ArrayList.contains() — O(n).
- HashSet.contains() — O(1) average.
- TreeSet.contains() — O(log n), with sorted operations available

If we have a large list and perform thousands of membership checks, consider building a HashSet once. Building it costs time and extra memory, so it may not be worthwhile for a single lookup on a small list.

#### 4. Access at the ends
If we repeatedly add or remove elements from the front or back, use a Deque.

```java
Deque<String> pendingOrders = new ArrayDeque<>();

pendingOrders.offerLast("ORDER-101");
pendingOrders.offerLast("ORDER-102");

String nextOrder = pendingOrders.pollFirst();
```
ArrayDeque provides amortized O(1) insertion and removal at either end. Removing an element from the middle is still O(n).

#### 5. Frequent insertion and removal in the middle
This is a common interview trap: LinkedList is not automatically faster than ArrayList for insertion and deletion.

| Operation | `ArrayList` | `LinkedList` |
|---|---|---|
| Insert at index `i` | O(n) shifting | O(n) traversal, then O(1) linking |
| Remove at index `i` | O(n) shifting | O(n) traversal, then O(1) unlinking |
| Insert at current `ListIterator` position | O(n) shifting | O(1) |
| Remove at current `ListIterator` position | O(n) shifting | O(1) |
| Get at index `i` | O(1) | O(n) |


A linked list can be useful when we already have a positioned ListIterator and repeatedly edit nearby nodes. 
For ordinary lists, start with ArrayList and measure before switching.

### Factor 2 — Uniqueness and duplicate handling
The business requirement determines whether duplicate elements are valid.

| Requirement | Suitable structure |
|---|---|
| Multiple identical items are valid | `List` |
| Each element must be unique | `Set` |
| Each key must be unique, with an associated value | `Map` |
| Unique elements in insertion order | `LinkedHashSet` |
| Unique elements in sorted order | `TreeSet` |
| Count occurrences of each value | `Map<T, Integer>` |

#### 1. Duplicates in a List
```java
List<String> cartItems = new ArrayList<>();

cartItems.add("Keyboard");
cartItems.add("Keyboard");

System.out.println(cartItems);
// [Keyboard, Keyboard]
```
A shopping cart may contain two keyboards. If each occurrence represents a separate item, a list is valid. 
If the cart needs to track quantities by product ID, a Map<Long, Integer> may be more suitable.

#### 2. Uniqueness in a Set
```java
Set<String> categories = new HashSet<>();

System.out.println(categories.add("Electronics")); // true
System.out.println(categories.add("Electronics")); // false
```
For hash-based sets, uniqueness depends on equals() and hashCode(). 
For sorted sets such as TreeSet, uniqueness is determined by comparison: two elements that compare as zero are treated as equivalent.

#### 3. Unique keys in a Map
```java
Map<Integer, String> products = new HashMap<>();

products.put(101, "Keyboard");
products.put(101, "Mechanical Keyboard");

System.out.println(products.size()); // 1
System.out.println(products.get(101)); // Mechanical Keyboard
```
A repeated key replaces the existing value. Different keys may have the same value.

#### 4. Removing duplicates while preserving order
```java
List<Integer> productIds = List.of(103, 101, 103, 102, 101);

List<Integer> uniqueIds =
        new ArrayList<>(new LinkedHashSet<>(productIds));

System.out.println(uniqueIds); // [103, 101, 102]
```
Use LinkedHashSet when we want the first occurrence of each distinct element in the original order. A plain HashSet does not guarantee that order. A TreeSet would sort the unique values instead.

### Factor 3 — Ordering requirements
Ordering is not a single requirement. We need to identify exactly which order the application expects.

| Ordering requirement | Collection |
|---|---|
| No particular order required | `HashMap`, `HashSet` |
| Insertion order | `LinkedHashMap`, `LinkedHashSet` |
| Sorted elements | `TreeSet` |
| Sorted keys | `TreeMap` |
| Least recently accessed entries first | `LinkedHashMap` with `accessOrder = true` |
| Highest or lowest priority first | `PriorityQueue` with a suitable ordering |
| First in, first out (FIFO) | `ArrayDeque` used as a queue |
| Last in, first out (LIFO) | `ArrayDeque` used as a stack |

#### 1. Insertion order vs sorted order
```java
List<Integer> ids = List.of(30, 10, 20, 30);

Set<Integer> insertionOrder = new LinkedHashSet<>(ids);
Set<Integer> sortedOrder = new TreeSet<>(ids);

System.out.println(insertionOrder); // [30, 10, 20]
System.out.println(sortedOrder);    // [10, 20, 30]
```
A LinkedHashSet preserves the order in which distinct elements were first inserted. 
A TreeSet maintains sorted order as elements are added.

#### 2. When to choose TreeMap
Suppose we need to retrieve all transactions within a time range, or find the nearest available price below a target.

```java
NavigableMap<Integer, String> prices = new TreeMap<>();

prices.put(100, "Basic");
prices.put(200, "Standard");
prices.put(300, "Premium");

System.out.println(prices.floorKey(250));   // 200
System.out.println(prices.ceilingKey(250)); // 300

System.out.println(prices.subMap(100, true, 300, false));
// {100=Basic, 200=Standard}
```
TreeMap supports range and nearest-key operations. A HashMap does not provide those operations directly.

#### 3. Priority order
Suppose a support system must process critical tickets before normal tickets.

```java
record Ticket(int id, int priority) {}

PriorityQueue<Ticket> tickets = new PriorityQueue<>(
        Comparator.comparingInt(Ticket::priority)
                  .thenComparingInt(Ticket::id));

tickets.offer(new Ticket(101, 3));
tickets.offer(new Ticket(102, 1));
tickets.offer(new Ticket(103, 2));

System.out.println(tickets.poll().id()); // 102
```
Here, a smaller number represents higher priority. The ID breaks ties.

A PriorityQueue gives access to the highest-priority element according to its comparator, but iterating over it does not produce sorted order. Repeated poll() calls retrieve elements in priority order. 
If we need to preserve the queue, copy it before polling.

#### 4. Access order and LRU cache
A normal insertion-order LinkedHashMap and an access-order LinkedHashMap solve different problems.

```java
Map<Integer, String> recentProducts =
        new LinkedHashMap<>(16, 0.75f, true);

recentProducts.put(101, "Keyboard");
recentProducts.put(102, "Mouse");
recentProducts.put(103, "Monitor");

recentProducts.get(101);

System.out.println(recentProducts.keySet());
// [102, 103, 101]
```
The final constructor argument true enables access order. The least recently accessed entry is at the beginning of iteration order.

**_Deferred action item_**: The full LRU cache implementation using removeEldestEntry(), along with LinkedHashMap internals and update behaviour, remains assigned to Topic 10. 
It has not been marked completed.

### Factor 4 — Concurrency and thread safety
First determine whether multiple threads access the same collection and whether any of them modify it. 
A collection used by only one thread does not need synchronization simply because the application is multithreaded.

| Requirement | Suitable choice |
|---|---|
| Single-threaded list | `ArrayList` |
| Shared list, simple synchronized operations | `Collections.synchronizedList()` |
| Shared list, frequent reads and rare writes | `CopyOnWriteArrayList` |
| Shared key-value store | `ConcurrentHashMap` |
| Concurrent access with sorted keys | `ConcurrentSkipListMap` |
| Concurrent non-blocking FIFO queue | `ConcurrentLinkedQueue` |
| Concurrent double-ended queue | `ConcurrentLinkedDeque` |
| Producer-consumer with waiting | `BlockingQueue` implementation |
| Bounded producer-consumer buffer | `ArrayBlockingQueue` |

#### 1. Thread-safe collection does not mean every operation sequence is atomic
Consider a shared map used to count requests.
```java
Map<String, Integer> counts = new ConcurrentHashMap<>();

// Unsafe as a compound operation when multiple threads run it.
int current = counts.getOrDefault("LOGIN", 0);
counts.put("LOGIN", current + 1);
```
Two threads could read the same value and both write the same incremented value, losing one update.

Use an atomic map operation for this particular requirement:
```java
counts.merge("LOGIN", 1, Integer::sum);
```
For very high-contention counters, ConcurrentHashMap<String, LongAdder> is another option worth evaluating. Its sum() is not an atomic snapshot of concurrent updates.

#### 2. Read-heavy vs write-heavy workloads
Suppose an application maintains a list of event listeners. Events are frequent, but listeners are registered or removed rarely.
```java
List<Runnable> listeners = new CopyOnWriteArrayList<>();

listeners.add(() -> System.out.println("Order updated"));

for (Runnable listener : listeners) {
    listener.run();
}
```
CopyOnWriteArrayList is suitable because iteration uses a snapshot and does not require locking the entire traversal. Writes generally copy the underlying array, so it is a poor default for a frequently modified large list.

#### 3. Blocking vs non-blocking queues
A producer-consumer system may need to wait when there is no work or when the buffer is full.

```java
BlockingQueue<String> workQueue = new ArrayBlockingQueue<>(100);

// Producer: waits if the queue is full.
workQueue.put("ORDER-101");

// Consumer: waits if the queue is empty.
String nextOrder = workQueue.take();
```
These calls can throw InterruptedException, which the enclosing method must handle or declare.

Use a blocking queue when waiting and capacity management are part of the requirement. Use ConcurrentLinkedQueue when non-blocking FIFO operations are sufficient, and we do not need built-in capacity bounds or waiting.

#### Synchronized wrapper vs concurrent collection
| Feature | Synchronized wrapper | Concurrent collection |
| --- | --- | --- |
| Example | `Collections.synchronizedMap()` | `ConcurrentHashMap` |
| Coordination | Common wrapper mutex | Implementation-specific concurrency mechanisms |
| Traversal | Usually requires external synchronization | Depends on implementation; often weakly consistent or snapshot-based |
| Null support | Depends on backing collection | Depends on implementation |
| Compound operations | May require explicit locking | Use supported atomic operations where appropriate |

Do not assume that concurrent collections all use the same locking strategy or iterator semantics. Also, thread safety of a collection does not automatically make the mutable objects stored inside it thread-safe.

### Factor 5 — Time and space complexity

#### Choosing between List, Set, Queue and Map
| Requirement | Interface | Default implementation |
| --- | --- | --- |
| Ordered sequence with duplicates | `List` | `ArrayList` |
| Unique elements | `Set` | `HashSet` |
| Unique elements in insertion order | `Set` | `LinkedHashSet` |
| Unique sorted elements | `NavigableSet` | `TreeSet` |
| Key-value lookup | `Map` | `HashMap` |
| Key-value lookup in insertion order | `Map` | `LinkedHashMap` |
| Sorted key-value lookup | `NavigableMap` | `TreeMap` |
| FIFO processing | `Queue` | `ArrayDeque` |
| LIFO processing | `Deque` | `ArrayDeque` |
| Priority processing | `Queue` | `PriorityQueue` |
| Concurrent key-value lookup | `ConcurrentMap` | `ConcurrentHashMap` |
| Blocking work queue | `BlockingQueue` | `ArrayBlockingQueue` or `LinkedBlockingQueue` |

These are defaults, not mandatory choices. For example, EnumSet and EnumMap are specialized options when the elements or keys are enum constants. Also consider null restrictions: ArrayDeque and ConcurrentHashMap reject null elements or keys/values, respectively.


