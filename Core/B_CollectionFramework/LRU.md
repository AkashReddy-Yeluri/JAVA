`### LRU
**_LRU stands for Least Recently Used._**

It is a cache replacement strategy that removes the item which has not been accessed for the longest time when the cache reaches its maximum capacity.

#### **_How does LinkedHashMap help implement LRU?_**

Remember that LinkedHashMap supports two ordering modes:
1. Insertion order — maintains the order in which entries were inserted.
2. Access order — maintains the order in which entries were most recently accessed.

For LRU, we need access order.

We can create an access-order LinkedHashMap using this constructor:
```java
LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)
```
Now let's understand what happens.

_**Step 1: Insert three entries_**
```java
cache.put(101, "Laptop");
cache.put(102, "Mobile");
cache.put(103, "Keyboard");
```
Access order, from least recently used to most recently used:
```text
101 → 102 → 103
```
Step 2: Access an existing entry

```java
cache.get(101);
```
Because access order is enabled, entry 101 moves to the most recently used position.

New order:
```text
102 → 103 → 101
```

Step 3: Insert another entry
```java
cache.put(104, "Monitor");
```
If the cache capacity is 3, we need to remove entry 102, which is now the least recently used.

New order:
```text
103 → 101 → 104
```
Notice that simply calling get() changes the iteration order when access-order mode is enabled.

#### What is removeEldestEntry()?
LinkedHashMap provides a protected method

```java
protected boolean removeEldestEntry(
        Map.Entry<K, V> eldest
)
```
This method allows us to automatically remove the eldest entry after a new entry is inserted.

If it returns:
- true — the eldest entry is removed.
- false — no entry is removed.

For an access-order LinkedHashMap, the eldest entry is the least recently accessed entry.

We can override this method to enforce a maximum cache capacity.

#### Complete LRU Cache implementation

Let's implement an LRU cache with a maximum capacity of 3.
```java

import java.util.LinkedHashMap;
import java.util.Map;

class LRUCache<K, V> extends LinkedHashMap<K, V> {

    private final int capacity;

    public LRUCache(int capacity) {
        super(16, 0.75f, true);

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                "Capacity must be greater than zero"
            );
        }

        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(
            Map.Entry<K, V> eldest) {

        return size() > capacity;
    }
}

public class Main {

    public static void main(String[] args) {

        LRUCache<Integer, String> cache =
            new LRUCache<>(3);

        cache.put(101, "Laptop");
        cache.put(102, "Mobile");
        cache.put(103, "Keyboard");

        System.out.println("Initial cache: " + cache);

        // Access Laptop
        cache.get(101);

        System.out.println("After accessing 101: " + cache);

        // Insert Monitor
        cache.put(104, "Monitor");

        System.out.println("After inserting 104: " + cache);
    }
}

```
Expected output:
```text
Initial cache: {101=Laptop, 102=Mobile, 103=Keyboard}

After accessing 101: {102=Mobile, 103=Keyboard, 101=Laptop}

After inserting 104: {103=Keyboard, 101=Laptop, 104=Monitor}
```

Let's understand the most important line:

```java
return size() > capacity;
```
Why do we use > and not >=?

Suppose capacity is 3.
- When the third entry is inserted, size becomes 3.
- 3 > 3 is false, so nothing is removed.
- When the fourth entry is inserted, size becomes 4.
- 4 > 3 is true, so the eldest entry is removed.

This ensures that the cache never exceeds its configured capacity after insertion.

