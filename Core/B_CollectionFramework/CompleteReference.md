#### Lets see everything we learned at one place kanna

# 1. List
![img.png](ListHierarchy.png)

## List interface — common methods
These methods are available through the List interface, subject to the implementation's support for modification.

```java
List<Integer> list = new ArrayList<>();
```
| Method | Purpose | Small example | Time complexity |
| --- | --- | --- | --- |
| `add(E e)` | Append element | `list.add(10);` | Implementation-dependent |
| `add(int index, E e)` | Insert at index | `list.add(1, 20);` | Implementation-dependent |
| `get(int index)` | Retrieve element | `list.get(0);` | Implementation-dependent |
| `set(int index, E e)` | Replace element | `list.set(0, 50);` | Implementation-dependent |
| `remove(int index)` | Remove by position | `list.remove(0);` | Implementation-dependent |
| `remove(Object o)` | Remove first matching value | `list.remove(Integer.valueOf(10));` | Usually O(n) |
| `contains(Object o)` | Check membership | `list.contains(10);` | Usually O(n) |
| `indexOf(Object o)` | Find first occurrence | `list.indexOf(10);` | Usually O(n) |
| `lastIndexOf(Object o)` | Find last occurrence | `list.lastIndexOf(10);` | Usually O(n) |
| `addAll(Collection c)` | Append multiple elements | `list.addAll(List.of(20, 30));` | Implementation-dependent |
| `addAll(int index, Collection c)` | Insert multiple elements | `list.addAll(0, List.of(5, 6));` | Implementation-dependent |
| `removeAll(Collection c)` | Remove all matching values | `list.removeAll(List.of(10, 20));` | Depends on membership checks |
| `retainAll(Collection c)` | Keep only matching values | `list.retainAll(List.of(10, 20));` | Depends on membership checks |
| `removeIf(Predicate p)` | Remove matching elements | `list.removeIf(n -> n < 10);` | Typically O(n) for `ArrayList` |
| `replaceAll(UnaryOperator op)` | Transform every element | `list.replaceAll(n -> n * 2);` | Typically O(n) |
| `sort(Comparator c)` | Sort elements | `list.sort(Integer::compareTo);` | Typically O(n log n) |
| `size()` | Count elements | `list.size();` | O(1) in standard mutable lists |
| `isEmpty()` | Check if empty | `list.isEmpty();` | O(1) in standard lists |
| `clear()` | Remove all elements | `list.clear();` | Typically O(n) |
| `iterator()` | Forward traversal | `list.iterator();` | O(1) to create |
| `listIterator()` | Bidirectional traversal | `list.listIterator();` | O(1) to create |
| `listIterator(int index)` | Start at index | `list.listIterator(2);` | Implementation-dependent |
| `subList(int from, int to)` | View of a range | `list.subList(0, 2);` | Typically O(1) to create |
| `toArray()` | Convert to array | `list.toArray();` | O(n) |
| `toArray(T[] a)` | Convert to typed array | `list.toArray(new Integer[0]);` | O(n) |
| `forEach(Consumer action)` | Process each element | `list.forEach(System.out::println);` | O(n) |
| `stream()` | Create sequential stream | `list.stream();` | Typically O(1) to create |

## ArrayList
Use case: Frequent reading by index, iteration, and appending elements.
![img.png](ArrayListExample.png)
```java
ArrayList<Integer> list = new ArrayList<>();
list.add(10);
list.add(20);
list.add(30);
```

| Method | Purpose | Small example | Time complexity |
| --- | --- | --- | --- |
| `add(E e)` | Append element | `list.add(40);` | O(1) amortized |
| `add(int index, E e)` | Insert at index | `list.add(1, 50);` | O(n) |
| `addAll(Collection c)` | Append multiple elements | `list.addAll(List.of(40, 50));` | O(k) amortized per element; O(n + k) for a resizing call |
| `addAll(int index, Collection c)` | Insert multiple elements | `list.addAll(1, List.of(5, 6));` | O(n + k) |
| `get(int index)` | Read by index | `list.get(1);` | O(1) |
| `set(int index, E e)` | Replace by index | `list.set(0, 100);` | O(1) |
| `remove(int index)` | Remove by index | `list.remove(1);` | O(n) |
| `remove(Object o)` | Remove first matching value | `list.remove(Integer.valueOf(20));` | O(n) |
| `contains(Object o)` | Check existence | `list.contains(10);` | O(n) |
| `indexOf(Object o)` | Find first index | `list.indexOf(20);` | O(n) |
| `lastIndexOf(Object o)` | Find last index | `list.lastIndexOf(20);` | O(n) |
| `size()` | Number of elements | `list.size();` | O(1) |
| `isEmpty()` | Check empty | `list.isEmpty();` | O(1) |
| `clear()` | Remove all elements | `list.clear();` | O(n) |
| `removeIf(Predicate p)` | Remove matching elements | `list.removeIf(n -> n > 20);` | O(n) |
| `replaceAll(UnaryOperator op)` | Transform elements | `list.replaceAll(n -> n * 2);` | O(n) |
| `sort(Comparator c)` | Sort in place | `list.sort(Comparator.naturalOrder());` | O(n log n) worst case |
| `subList(int from, int to)` | Create range view | `list.subList(0, 2);` | O(1) to create |
| `toArray()` | Convert to array | `list.toArray();` | O(n) |
| `toArray(T[] a)` | Convert to typed array | `list.toArray(new Integer[0]);` | O(n) |
| `ensureCapacity(int min)` | Reserve capacity | `list.ensureCapacity(100);` | O(n) worst case |
| `trimToSize()` | Reduce unused capacity | `list.trimToSize();` | O(n) worst case |

#### Why insertion and removal are O(n)
![img.png](InsertionExample.png)
Elements after the insertion point shift right. Removing an element shifts later elements left.

Interview points:
- Appending is amortized O(1), but resizing an array costs O(n).
- get() and set() are O(1).
- set() replaces an existing element; it does not increase size.
- new ArrayList<>(100) reserves capacity but does not create 100 elements.
- Not thread-safe by default.
- remove(1) removes index 1, not the integer value 1.

## LinkedList
Java's LinkedList is a doubly linked list implementing both List and Deque

Types Of LinkedList
![img.png](LinkedListTypes.png)

Java does not provide separate standard collection classes for singly linked or circular linked lists. Those are custom data structures. Their complexities depend on whether we maintain a tail reference and already have the relevant node.

```java
LinkedList<Integer> list = new LinkedList<>();
list.add(10);
list.add(20);
list.add(30);
```
| Method | Purpose | Small example | Time complexity |
| --- | --- | --- | --- |
| `add(E e)` | Append element | `list.add(40);` | O(1) |
| `add(int index, E e)` | Insert at index | `list.add(1, 50);` | O(n) worst case |
| `addFirst(E e)` | Insert at front | `list.addFirst(5);` | O(1) |
| `addLast(E e)` | Insert at end | `list.addLast(40);` | O(1) |
| `get(int index)` | Retrieve by index | `list.get(1);` | O(n) worst case |
| `getFirst()` | Retrieve first | `list.getFirst();` | O(1) |
| `getLast()` | Retrieve last | `list.getLast();` | O(1) |
| `set(int index, E e)` | Replace by index | `list.set(1, 99);` | O(n) worst case |
| `remove(int index)` | Remove by index | `list.remove(1);` | O(n) worst case |
| `remove(Object o)` | Remove first match | `list.remove(Integer.valueOf(20));` | O(n) |
| `removeFirst()` | Remove first | `list.removeFirst();` | O(1) |
| `removeLast()` | Remove last | `list.removeLast();` | O(1) |
| `removeFirstOccurrence(Object o)` | Remove first match | `list.removeFirstOccurrence(20);` | O(n) |
| `removeLastOccurrence(Object o)` | Remove last match | `list.removeLastOccurrence(20);` | O(n) |
| `contains(Object o)` | Check membership | `list.contains(20);` | O(n) |
| `indexOf(Object o)` | Find first index | `list.indexOf(20);` | O(n) |
| `lastIndexOf(Object o)` | Find last index | `list.lastIndexOf(20);` | O(n) |
| `offer(E e)` | Enqueue at end | `list.offer(40);` | O(1) |
| `poll()` | Remove and return head | `list.poll();` | O(1) |
| `peek()` | Read head | `list.peek();` | O(1) |
| `push(E e)` | Push onto front | `list.push(50);` | O(1) |
| `pop()` | Remove and return front | `list.pop();` | O(1) |
| `offerFirst(E e)` | Insert at front | `list.offerFirst(5);` | O(1) |
| `offerLast(E e)` | Insert at end | `list.offerLast(40);` | O(1) |
| `pollFirst()` | Remove and return first | `list.pollFirst();` | O(1) |
| `pollLast()` | Remove and return last | `list.pollLast();` | O(1) |
| `peekFirst()` | Read first | `list.peekFirst();` | O(1) |
| `peekLast()` | Read last | `list.peekLast();` | O(1) |
| `descendingIterator()` | Traverse backward | `list.descendingIterator();` | O(1) to create |
| `size()` | Count elements | `list.size();` | O(1) |
| `clear()` | Remove all | `list.clear();` | O(n) |
| `addAll(Collection c)` | Append multiple elements | `list.addAll(List.of(40, 50));` | O(k) |
| `listIterator(int index)` | Traverse from position | `list.listIterator(1);` | O(n) worst case |

### Queue method pairs
| Operation | Exception-based | Special-value-based |
| --- | --- | --- |
| Insert | `add(10)` | `offer(10)` |
| Remove head | `remove()` | `poll()` |
| Read head | `element()` | `peek()` |
| Remove first | `removeFirst()` | `pollFirst()` |
| Remove last | `removeLast()` | `pollLast()` |
| Read first | `getFirst()` | `peekFirst()` |
| Read last | `getLast()` | `peekLast()` |

On an empty LinkedList, the removal and retrieval methods in the middle column throw NoSuchElementException; the corresponding methods in the right column return null. LinkedList itself permits null elements, so avoid storing null when using it as a queue.

Interview Note: Inserting in the middle of a linked list is not automatically O(1). Finding the position costs O(n). Insertion or deletion through an already-positioned ListIterator is O(1).

## Vector
Use case: Legacy synchronized list with array-backed storage. Individual methods are synchronized, but a sequence of operations is not automatically atomic.

```java
Vector<Integer> vector = new Vector<>();
vector.add(10);
vector.add(20);
```
| Method | Purpose | Small example | Time complexity |
| --- | --- | --- | --- |
| `add(E e)` | Append | `vector.add(30);` | O(1) amortized |
| `addElement(E e)` | Legacy append | `vector.addElement(30);` | O(1) amortized with default growth |
| `insertElementAt(E e, int i)` | Insert at index | `vector.insertElementAt(15, 1);` | O(n) worst case |
| `add(int i, E e)` | Insert at index | `vector.add(1, 15);` | O(n) worst case |
| `get(int i)` | Read element | `vector.get(0);` | O(1) |
| `elementAt(int i)` | Legacy indexed read | `vector.elementAt(0);` | O(1) |
| `set(int i, E e)` | Replace element | `vector.set(0, 50);` | O(1) |
| `setElementAt(E e, int i)` | Legacy replacement | `vector.setElementAt(50, 0);` | O(1) |
| `firstElement()` | Read first | `vector.firstElement();` | O(1) |
| `lastElement()` | Read last | `vector.lastElement();` | O(1) |
| `remove(int i)` | Remove by index | `vector.remove(0);` | O(n) worst case |
| `remove(Object o)` | Remove first match | `vector.remove(Integer.valueOf(20));` | O(n) |
| `removeElement(Object o)` | Legacy remove by value | `vector.removeElement(20);` | O(n) |
| `removeElementAt(int i)` | Legacy remove by index | `vector.removeElementAt(0);` | O(n) worst case |
| `removeAllElements()` | Clear vector | `vector.removeAllElements();` | O(n) |
| `contains(Object o)` | Search | `vector.contains(10);` | O(n) |
| `indexOf(Object o)` | First matching index | `vector.indexOf(20);` | O(n) |
| `lastIndexOf(Object o)` | Last matching index | `vector.lastIndexOf(20);` | O(n) |
| `size()` | Count elements | `vector.size();` | O(1) |
| `capacity()` | Current array capacity | `vector.capacity();` | O(1) |
| `setSize(int n)` | Resize logical size | `vector.setSize(5);` | O(n + m) worst case |
| `ensureCapacity(int n)` | Reserve capacity | `vector.ensureCapacity(100);` | O(n) worst case |
| `trimToSize()` | Shrink backing array | `vector.trimToSize();` | O(n) worst case |
| `elements()` | Legacy enumeration | `vector.elements();` | O(1) to create |
| `clear()` | Remove all elements | `vector.clear();` | O(n) |


## Stack
Use case: Last In, First Out (LIFO). Stack extends Vector, so it also exposes indexed operations, although those are not typical stack operations.

```java
Stack<Integer> stack = new Stack<>();
```
| Method | Purpose | Small example | Time complexity |
| --- | --- | --- | --- |
| `push(E e)` | Add to top | `stack.push(10);` | O(1) amortized |
| `pop()` | Remove and return top | `stack.pop();` | O(1) |
| `peek()` | Read top | `stack.peek();` | O(1) |
| `empty()` | Check empty | `stack.empty();` | O(1) |
| `search(Object o)` | Find 1-based position from top | `stack.search(10);` | O(n) |
| `size()` | Count elements | `stack.size();` | O(1) |
| `clear()` | Remove all elements | `stack.clear();` | O(n) |
| `get(int i)` | Read by index (inherited) | `stack.get(0);` | O(1) |

search() returns -1 when not found. pop() and peek() throw EmptyStackException when empty.

Recommended alternative: ArrayDeque as a stack
```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
stack.pop();  // 20
```
| Operation | `Stack` | `ArrayDeque` |
| --- | --- | --- |
| Push | `push(e)` | `push(e)` |
| Pop | `pop()` | `pop()` |
| Peek | `peek()` | `peek()` |
| Empty check | `empty()` | `isEmpty()` |
| Thread-safe by default | Individual methods are synchronized | No |
| Null elements | Allowed | Not allowed |
| Empty peek | Throws `EmptyStackException` | Returns `null` |
| Empty pop | Throws `EmptyStackException` | Throws `NoSuchElementException` |
| Push | O(1) amortized | O(1) amortized |
| Pop | O(1) | O(1) |
| Peek | O(1) | O(1) |

Prefer ArrayDeque for ordinary single-threaded stack operations

### CopyOnWriteArrayList

Use case: Multiple threads frequently read or iterate over a list, while writes are relatively rare.
```java
List<Integer> list = new CopyOnWriteArrayList<>();
```
| Method | Purpose | Small example | Time complexity |
| --- | --- | --- | --- |
| `add(E e)` | Append element by copying the backing array | `list.add(10);` | O(n) |
| `add(int i, E e)` | Insert at index | `list.add(0, 20);` | O(n) |
| `get(int i)` | Read by index | `list.get(0);` | O(1) |
| `set(int i, E e)` | Replace element | `list.set(0, 30);` | O(n) worst case |
| `remove(int i)` | Remove by index | `list.remove(0);` | O(n) |
| `remove(Object o)` | Remove first matching value | `list.remove(Integer.valueOf(10));` | O(n) |
| `contains(Object o)` | Search | `list.contains(10);` | O(n) |
| `size()` | Count elements | `list.size();` | O(1) |
| `clear()` | Replace with empty array | `list.clear();` | O(1) |
| `addIfAbsent(E e)` | Add only if missing | `list.addIfAbsent(10);` | O(n) |
| `addAllAbsent(Collection c)` | Add only missing elements | `list.addAllAbsent(List.of(10, 20));` | O(nk + k²) worst case |
| `iterator()` | Snapshot traversal | `list.iterator();` | O(1) to create |

Iterators see the snapshot from creation time and do not support iterator removal. For frequent writes, copying arrays can be expensive.


# Set
![img.png](SetHierarchy.png)

## Set interface — common methods
A Set stores unique elements. Unlike a List, it does not provide index-based access such as get(0) or set(0, value).

```java
Set<Integer> set = new HashSet<>();
set.add(10);
set.add(20);
set.add(30);
```
| Method | Purpose | Small example | Time complexity |
| --- | --- | --- | --- |
| `add(E e)` | Add unique element | `set.add(40);` | Implementation-dependent |
| `addAll(Collection c)` | Add multiple elements | `set.addAll(List.of(40, 50));` | Depends on implementation |
| `remove(Object o)` | Remove element | `set.remove(20);` | Implementation-dependent |
| `removeAll(Collection c)` | Remove matching elements | `set.removeAll(List.of(10, 20));` | Depends on sizes and implementation |
| `retainAll(Collection c)` | Keep only common elements | `set.retainAll(List.of(10, 30));` | Depends on membership checks |
| `contains(Object o)` | Check element existence | `set.contains(10);` | Implementation-dependent |
| `containsAll(Collection c)` | Check all elements exist | `set.containsAll(List.of(10, 20));` | Depends on implementation |
| `removeIf(Predicate p)` | Remove matching elements | `set.removeIf(n -> n > 20);` | Typically O(n) traversal plus removal costs |
| `size()` | Count elements | `set.size();` | Usually O(1) |
| `isEmpty()` | Check empty | `set.isEmpty();` | Usually O(1) |
| `clear()` | Remove all elements | `set.clear();` | Implementation-dependent |
| `iterator()` | Traverse elements | `set.iterator();` | Usually O(1) to create |
| `forEach(Consumer c)` | Process elements | `set.forEach(System.out::println);` | O(n) for typical traversal |
| `toArray()` | Convert to array | `set.toArray();` | O(n) |
| `toArray(T[] a)` | Convert to typed array | `set.toArray(new Integer[0]);` | O(n) |
| `stream()` | Create stream | `set.stream();` | Usually O(1) to create |


### HashSet
```java
Set<Integer> set = new HashSet<>();
set.add(10);
set.add(20);
set.add(30);
```

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `add(E e)` | Add if absent | `set.add(40);` | O(1) average, amortized |
| `remove(Object o)` | Remove an element | `set.remove(20);` | O(1) average |
| `contains(Object o)` | Check membership | `set.contains(10);` | O(1) average |
| `addAll(Collection<? extends E> c)` | Add absent elements from a collection | `set.addAll(List.of(40, 50));` | O(k) average, amortized |
| `containsAll(Collection<?> c)` | Check whether all elements are present | `set.containsAll(List.of(10, 20));` | O(k) average |
| `removeAll(Collection<?> c)` | Remove elements present in the collection | `set.removeAll(List.of(10, 20));` | Depends on relative sizes and membership cost |
| `retainAll(Collection<?> c)` | Keep only elements present in the collection | `set.retainAll(List.of(10, 30));` | O((n + capacity) + n × membership cost) |
| `removeIf(Predicate<? super E> filter)` | Remove elements matching a condition | `set.removeIf(n -> n > 20);` | O(n + capacity) for a constant-time predicate |
| `size()` | Count elements | `set.size();` | O(1) |
| `isEmpty()` | Check whether the set is empty | `set.isEmpty();` | O(1) |
| `clear()` | Remove all elements | `set.clear();` | O(capacity) worst case |
| `iterator()` | Create an iterator | `set.iterator();` | O(1) to create; O(n + capacity) for full traversal |
| `toArray()` | Convert to an array | `set.toArray();` | O(n + capacity) |
| `forEach(Consumer<? super E> action)` | Process each element | `set.forEach(System.out::println);` | O(n + capacity), excluding action cost |

Here, capacity means the number of buckets in the backing hash table. Hash operations assume well-distributed hashes and constant-time hashCode() and equals().

Important behavior:
- Internally backed by a HashMap.
- Allows one null element.
- Does not guarantee iteration order.
- Uses hashCode() and equals() to determine uniqueness.
- Not thread-safe.
- A resize can make an individual insertion O(n).

### LinkedHashSet

Use case: Remove duplicates while preserving insertion order.
```java
Set<Integer> set = new LinkedHashSet<>();
set.add(30);
set.add(10);
set.add(20);

System.out.println(set); // [30, 10, 20]
```

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `add(E e)` | Add if absent | `set.add(40);` | O(1) average, amortized |
| `remove(Object o)` | Remove an element | `set.remove(10);` | O(1) average |
| `contains(Object o)` | Check membership | `set.contains(20);` | O(1) average |
| `addAll(Collection<? extends E> c)` | Add absent elements | `set.addAll(List.of(40, 50));` | O(k) average, amortized |
| `containsAll(Collection<?> c)` | Check whether all elements are present | `set.containsAll(List.of(10, 20));` | O(k) average |
| `removeAll(Collection<?> c)` | Remove matching elements | `set.removeAll(List.of(10, 20));` | Depends on relative sizes and membership cost |
| `retainAll(Collection<?> c)` | Keep only common elements | `set.retainAll(List.of(10, 30));` | O(n × membership cost) |
| `removeIf(Predicate<? super E> filter)` | Remove matching elements | `set.removeIf(n -> n < 20);` | O(n) average for a constant-time predicate |
| `size()` | Count elements | `set.size();` | O(1) |
| `isEmpty()` | Check whether the set is empty | `set.isEmpty();` | O(1) |
| `clear()` | Remove all elements | `set.clear();` | O(capacity) worst case |
| `iterator()` | Traverse in insertion order | `set.iterator();` | O(1) to create; O(n) to traverse |
| `forEach(Consumer<? super E> action)` | Process in insertion order | `set.forEach(System.out::println);` | O(n), excluding action cost |
| `toArray()` | Convert to an array | `set.toArray();` | O(n) |

Adding an existing element does not move it to the end in the normal insertion-order usage.
```java
set.add(30);
System.out.println(set); // [30, 10, 20]
```
Important behavior:
- Backed by a LinkedHashMap.
- Allows one null.
- Maintains insertion order.
- Uses more memory than HashSet because it maintains linked ordering.
- Not thread-safe.

### SortedSet
Use case: Store unique elements in sorted order and access the boundaries of the set.

SortedSet is an interface. TreeSet is its most commonly used implementation.
```java
SortedSet<Integer> set = new TreeSet<>();
set.addAll(List.of(30, 10, 20, 40));
```
| Method | Purpose | Small example | Time complexity with `TreeSet` |
|---|---|---|---|
| `add(E e)` | Insert if absent, maintaining sorted order | `set.add(25);` | O(log n) |
| `remove(Object o)` | Remove an element | `set.remove(20);` | O(log n) |
| `contains(Object o)` | Check membership | `set.contains(30);` | O(log n) |
| `first()` | Return the first (lowest) element in sorted order | `set.first();` | O(log n) |
| `last()` | Return the last (highest) element in sorted order | `set.last();` | O(log n) |
| `headSet(E to)` | View elements strictly before `to` | `set.headSet(30);` | O(log n) or better to create view |
| `tailSet(E from)` | View elements from `from`, inclusive | `set.tailSet(20);` | O(log n) or better to create view |
| `subSet(E from, E to)` | View elements from `from` inclusive to `to` exclusive | `set.subSet(10, 30);` | O(log n) or better to create view |
| `comparator()` | Return the ordering comparator, or `null` for natural ordering | `set.comparator();` | O(1) |

For a TreeSet containing [10, 20, 30, 40]:
```java
set.headSet(30);    // [10, 20]
set.tailSet(20);    // [20, 30, 40]
set.subSet(10, 30); // [10, 20]
```
Range views are backed by the original set. Modifying a view can modify the original set.

first() and last() throw NoSuchElementException when empty.

### NavigableSet
Use case: Find the closest smaller or larger element, including or excluding an exact match.
```java
NavigableSet<Integer> set = new TreeSet<>();
set.addAll(List.of(10, 20, 30, 40));
```

| Method | Purpose | Small example | Time complexity with `TreeSet` |
|---|---|---|---|
| `lower(E e)` | Return the greatest element strictly less than `e` | `set.lower(20);` → `10` | O(log n) |
| `floor(E e)` | Return the greatest element less than or equal to `e` | `set.floor(20);` → `20` | O(log n) |
| `higher(E e)` | Return the smallest element strictly greater than `e` | `set.higher(20);` → `30` | O(log n) |
| `ceiling(E e)` | Return the smallest element greater than or equal to `e` | `set.ceiling(20);` → `20` | O(log n) |
| `pollFirst()` | Remove and return the first element | `set.pollFirst();` | O(log n) |
| `pollLast()` | Remove and return the last element | `set.pollLast();` | O(log n) |
| `descendingSet()` | Return a reverse-order backed view | `set.descendingSet();` | O(1) to create view |
| `descendingIterator()` | Traverse in reverse order | `set.descendingIterator();` | O(log n) worst case to create |
| `headSet(E to, boolean inclusive)` | Return an upper-bounded view | `set.headSet(30, true);` | O(log n) to create view |
| `tailSet(E from, boolean inclusive)` | Return a lower-bounded view | `set.tailSet(20, false);` | O(log n) to create view |
| `subSet(E from, boolean fromInclusive, E to, boolean toInclusive)` | Return a range view with explicit boundaries | `set.subSet(10, true, 30, false);` | O(log n) to create view |

![img.png](Navigational.png)

| Method | Input 20 | Input 25 |
|---|---|---|
| `lower()` | 10 | 20 |
| `floor()` | 20 | 20 |
| `ceiling()` | 20 | 30 |
| `higher()` | 30 | 30 |

These methods return null when no matching element exists. pollFirst() and pollLast() also return null when empty.

### TreeSet
Use case: Sorted unique elements, range queries, and finding nearest values.

```java
TreeSet<Integer> set = new TreeSet<>();
set.addAll(List.of(30, 10, 20));
```
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `add(E e)` | Insert a unique value in sorted order | `set.add(25);` | O(log n) |
| `remove(Object o)` | Remove a value | `set.remove(20);` | O(log n) |
| `contains(Object o)` | Check membership | `set.contains(10);` | O(log n) |
| `addAll(Collection<? extends E> c)` | Insert k elements | `set.addAll(List.of(40, 50));` | O(k log(n + k)) generally |
| `containsAll(Collection<?> c)` | Check whether all k elements exist | `set.containsAll(List.of(10, 20));` | O(k log n) |
| `first()` | Return the first element in sorted order | `set.first();` | O(log n) |
| `last()` | Return the last element in sorted order | `set.last();` | O(log n) |
| `lower(E e)` | Return strict predecessor | `set.lower(20);` | O(log n) |
| `floor(E e)` | Return predecessor or equal | `set.floor(20);` | O(log n) |
| `higher(E e)` | Return strict successor | `set.higher(20);` | O(log n) |
| `ceiling(E e)` | Return successor or equal | `set.ceiling(20);` | O(log n) |
| `pollFirst()` | Remove and return the first element | `set.pollFirst();` | O(log n) |
| `pollLast()` | Remove and return the last element | `set.pollLast();` | O(log n) |
| `headSet(E to)` | View elements strictly before `to` | `set.headSet(20);` | O(log n) or better to create |
| `tailSet(E from)` | View elements from `from`, inclusive | `set.tailSet(20);` | O(log n) or better to create |
| `subSet(E from, E to)` | View range `[from, to)` | `set.subSet(10, 30);` | O(log n) or better to create |
| `descendingSet()` | Return a reverse-order backed view | `set.descendingSet();` | O(1) to create |
| `size()` | Count elements | `set.size();` | O(1) |
| `isEmpty()` | Check whether the set is empty | `set.isEmpty();` | O(1) |
| `clear()` | Remove all elements | `set.clear();` | O(1) in OpenJDK |
| `iterator()` | Traverse in sorted order | `set.iterator();` | O(log n) worst case to create; O(n) for full traversal |
| `descendingIterator()` | Traverse in reverse sorted order | `set.descendingIterator();` | O(log n) worst case to create; O(n) for full traversal |

Custom sorting example:
```java
TreeSet<Integer> descendingSet =
        new TreeSet<>(Comparator.reverseOrder());

descendingSet.addAll(List.of(10, 30, 20));
System.out.println(descendingSet); // [30, 20, 10]
```
Important behavior:
- Backed by a TreeMap, which uses a red-black tree.
- Elements must be mutually comparable or supplied with a comparator.
- Natural ordering does not allow null. A comparator that explicitly supports null can allow it.
- Two elements comparing as zero are treated as duplicates, even if equals() returns false.
- Not thread-safe.

### EnumSet
Use case: Efficiently store unique values of a single enum type, such as permissions, days, or statuses.
```java
enum Permission {
    READ, WRITE, DELETE
}

EnumSet<Permission> permissions =
        EnumSet.of(Permission.READ, Permission.WRITE);
```

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `noneOf(Class<E> elementType)` | Create an empty enum set | `EnumSet.noneOf(Permission.class);` | O(1) for fixed enum type |
| `allOf(Class<E> elementType)` | Include all enum values | `EnumSet.allOf(Permission.class);` | O(1) for fixed enum type |
| `of(E first, E... rest)` | Create a set from specified values | `EnumSet.of(Permission.READ, Permission.WRITE);` | O(k) for k values |
| `copyOf(Collection<E> c)` | Copy enum values into a new set | `EnumSet.copyOf(permissions);` | O(k) for a general collection |
| `copyOf(EnumSet<E> s)` | Copy an existing enum set | `EnumSet.copyOf(permissions);` | O(1) for fixed enum type |
| `range(E from, E to)` | Include a range in declaration order, both ends inclusive | `EnumSet.range(Permission.READ, Permission.WRITE);` | O(1) for fixed enum type |
| `complementOf(EnumSet<E> s)` | Include all enum values absent from the given set | `EnumSet.complementOf(permissions);` | O(1) for fixed enum type |
| `add(E e)` | Add a permission if absent | `permissions.add(Permission.DELETE);` | O(1) |
| `remove(Object o)` | Remove a permission | `permissions.remove(Permission.READ);` | O(1) |
| `contains(Object o)` | Check whether a permission exists | `permissions.contains(Permission.WRITE);` | O(1) |
| `size()` | Count permissions | `permissions.size();` | O(1) for fixed enum type |
| `clear()` | Remove all permissions | `permissions.clear();` | O(1) for fixed enum type |
| `iterator()` | Traverse in enum declaration order | `permissions.iterator();` | O(1) to create for fixed enum type |

EnumSet uses a bit-vector representation. For a fixed enum type, the number of machine words is bounded; for very large enum types, bulk operations and initialization may depend on that number of words.
- Only enum values of one type are allowed.
- Does not allow null.
- Iterates in enum declaration order.
- Usually more efficient than a HashSet for enum values.

### CopyOnWriteArraySet
Use case: Small sets with frequent reads and iteration but infrequent modifications, such as a collection of event listeners.
```java
Set<Integer> set = new CopyOnWriteArraySet<>();
set.add(10);
set.add(20);
```
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `add(E e)` | Add if absent | `set.add(30);` | O(n) |
| `remove(Object o)` | Remove a value | `set.remove(10);` | O(n) |
| `contains(Object o)` | Check membership | `set.contains(20);` | O(n) |
| `addAll(Collection<? extends E> c)` | Add up to k new values | `set.addAll(List.of(30, 40));` | O(nk + k²) worst case |
| `containsAll(Collection<?> c)` | Check whether all k values exist | `set.containsAll(List.of(10, 20));` | O(nk) worst case |
| `removeAll(Collection<?> c)` | Remove matching values | `set.removeAll(List.of(10, 20));` | O(n × membership cost + n) |
| `retainAll(Collection<?> c)` | Keep only matching values | `set.retainAll(List.of(20));` | O(n × membership cost + n) |
| `removeIf(Predicate<? super E> filter)` | Remove values matching a condition | `set.removeIf(n -> n < 20);` | O(n) for a constant-time predicate |
| `size()` | Count elements | `set.size();` | O(1) |
| `isEmpty()` | Check whether the set is empty | `set.isEmpty();` | O(1) |
| `clear()` | Replace the backing array with an empty array | `set.clear();` | O(1) |
| `iterator()` | Create a snapshot iterator | `set.iterator();` | O(1) to create; O(n) to traverse |
| `toArray()` | Copy elements into a new array | `set.toArray();` | O(n) |

Important behavior:
- Thread-safe individual operations.
- Internally uses CopyOnWriteArrayList.
- Allows one null.
- Iterators do not reflect later modifications and do not support remove().
- Avoid for large sets with frequent writes.

### ConcurrentSkipListSet
Use case: Thread-safe sorted unique values with concurrent range and navigation operations.

```java
NavigableSet<Integer> set = new ConcurrentSkipListSet<>();
set.addAll(List.of(30, 10, 20));
```

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `add(E e)` | Add sorted value | `set.add(25);` | O(log n) expected |
| `remove(Object o)` | Remove value | `set.remove(10);` | O(log n) expected |
| `contains(Object o)` | Check membership | `set.contains(20);` | O(log n) expected |
| `first()` | Smallest value | `set.first();` | O(1) typically |
| `last()` | Largest value | `set.last();` | O(log n) expected |
| `lower(E e)` | Strict predecessor | `set.lower(20);` | O(log n) expected |
| `floor(E e)` | Predecessor or equal | `set.floor(20);` | O(log n) expected |
| `higher(E e)` | Strict successor | `set.higher(20);` | O(log n) expected |
| `ceiling(E e)` | Successor or equal | `set.ceiling(20);` | O(log n) expected |
| `pollFirst()` | Remove smallest | `set.pollFirst();` | O(log n) expected |
| `pollLast()` | Remove largest | `set.pollLast();` | O(log n) expected |
| `subSet(E a, boolean ai, E b, boolean bi)` | Range view | `set.subSet(10, true, 30, false);` | O(1) to create view |
| `descendingSet()` | Reverse-order view | `set.descendingSet();` | O(1) to create view |
| `size()` | Count elements | `set.size();` | O(1) |
| `iterator()` | Weakly consistent traversal | `set.iterator();` | O(1) typically |

Does not allow null. Iterators are weakly consistent rather than snapshots. Bulk operations are not necessarily atomic.

### Immutable and unmodifiable sets

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `Set.of(E... elements)` | Create an unmodifiable set | `Set.of(10, 20, 30);` | Typically O(n) expected |
| `Set.copyOf(Collection<? extends E> c)` | Create an unmodifiable set from a collection | `Set.copyOf(List.of(10, 20));` | Typically O(n) expected |
| `Collections.emptySet()` | Return an empty set | `Collections.emptySet();` | O(1) |
| `Collections.singleton(T o)` | Create an unmodifiable one-element set | `Collections.singleton(10);` | O(1) |
| `Collections.unmodifiableSet(Set<? extends T> s)` | Create an unmodifiable view of a set | `Collections.unmodifiableSet(set);` | O(1) to create |
| `Collections.synchronizedSet(Set<T> s)` | Create a synchronized wrapper | `Collections.synchronizedSet(new HashSet<>());` | O(1) to create |

```java
Set<Integer> fixed = Set.of(10, 20, 30);
// fixed.add(40); // UnsupportedOperationException
```
Set.of() rejects duplicate arguments and null values. Set.copyOf() rejects null but collapses duplicates from the input collection. Neither guarantees insertion order.

An unmodifiable view is different from a snapshot: changes made through the original set remain visible through the view. For synchronized wrappers, synchronize on the wrapper during iteration.

### Set operations — practical examples

Union — combine unique elements
```java
Set<Integer> first = new HashSet<>(Set.of(10, 20, 30));
Set<Integer> second = Set.of(20, 30, 40);

first.addAll(second);
// Contains 10, 20, 30, 40
```

Intersection — common elements
```java
Set<Integer> first = new HashSet<>(Set.of(10, 20, 30));
Set<Integer> second = new HashSet<>(Set.of(20, 30, 40));

first.retainAll(second);
// Contains 20, 30
```

Difference — elements present only in the first set
```java
Set<Integer> first = new HashSet<>(Set.of(10, 20, 30));
Set<Integer> second = new HashSet<>(Set.of(20, 40));

first.removeAll(second);
// Contains 10, 30
```
| Operation | Method | Complexity for typical `HashSet` usage |
|---|---|---|
| Union | `addAll()` | O(k) average, amortized |
| Intersection | `retainAll()` | O(n) average with hash-based membership and normal capacity |
| Difference | `removeAll()` | O(n + k) or better on average with hash-based membership and normal capacity |
| Check subset | `containsAll()` | O(k) average |

Here n is the first set's size and k is the second set's size

# Queue
Queue is an interface. Most queues follow FIFO (First In, First Out), but priority queues order elements by priority rather than insertion time.

## Queue interface — common methods
```java
Queue<Integer> queue = new ArrayDeque<>();
queue.offer(10);
queue.offer(20);
queue.offer(30);
```
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `add(E e)` | Insert an element. Throws an exception if insertion fails. | `queue.add(40);` | Implementation-dependent |
| `offer(E e)` | Insert an element. Returns `false` if insertion fails. | `queue.offer(40);` | Implementation-dependent |
| `remove()` | Remove and return the head. Throws an exception if the queue is empty. | `queue.remove();` | Implementation-dependent |
| `poll()` | Remove and return the head, or `null` if the queue is empty. | `queue.poll();` | Implementation-dependent |
| `element()` | Return the head without removing it. Throws an exception if empty. | `queue.element();` | Implementation-dependent |
| `peek()` | Return the head without removing it, or `null` if empty. | `queue.peek();` | Implementation-dependent |
| `remove(Object o)` | Remove a matching element. | `queue.remove(20);` | Usually `O(n)` |
| `contains(Object o)` | Check whether an element exists. | `queue.contains(20);` | Usually `O(n)` |
| `addAll(Collection<? extends E> c)` | Insert all elements from another collection. | `queue.addAll(List.of(40, 50));` | Depends on implementation and number of elements |
| `removeIf(Predicate<? super E> filter)` | Remove all elements matching a condition. | `queue.removeIf(n -> n > 20);` | Usually `O(n)` |
| `size()` | Return the number of elements. | `queue.size();` | Usually `O(1)` |
| `isEmpty()` | Check whether the queue is empty. | `queue.isEmpty();` | Usually `O(1)` |
| `clear()` | Remove all elements. | `queue.clear();` | Usually `O(n)` |
| `iterator()` | Create an iterator to traverse the queue. | `queue.iterator();` | Usually `O(1)` to create |

### Exception-based vs special-value methods

| Operation | Exception-based | Special-value-based |
|---|---|---|
| Insert | `add(e)` | `offer(e)` |
| Remove head | `remove()` | `poll()` |
| Read head | `element()` | `peek()` |
| Empty queue removal | Throws `NoSuchElementException` | Returns `null` |
| Empty queue reading | Throws `NoSuchElementException` | Returns `null` |
| Full bounded queue insertion | Throws `IllegalStateException` | Returns `false` |

```java
Queue<Integer> queue = new ArrayDeque<>();

queue.offer(10);
queue.offer(20);
queue.offer(30);

System.out.println(queue.peek()); // 10
System.out.println(queue.poll()); // 10
System.out.println(queue);        // [20, 30]
```
Prefer offer(), poll() and peek() when an empty or full queue is an expected condition. These methods can still throw exceptions for invalid elements, such as null where prohibited.

### PriorityQueue
Use case: Scheduling tasks, finding the smallest or largest elements, top-K problems, and processing items by priority.

Java's PriorityQueue is backed by a binary heap. By default, the smallest element is at the head
```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

minHeap.offer(30);
minHeap.offer(10);
minHeap.offer(20);

System.out.println(minHeap.peek()); // 10
System.out.println(minHeap.poll()); // 10
```
![img.png](MinHeap.png)

### PriorityQueue methods
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `offer(E e)` | Insert an element into the priority queue. | `minHeap.offer(15);` | O(log n) |
| `add(E e)` | Insert an element. Throws an exception if insertion fails. | `minHeap.add(25);` | O(log n) |
| `peek()` | Read the smallest element without removing it, or return `null` if empty. | `minHeap.peek();` | O(1) |
| `element()` | Read the head without removing it. Throws an exception if empty. | `minHeap.element();` | O(1) |
| `poll()` | Remove and return the smallest element, or return `null` if empty. | `minHeap.poll();` | O(log n) |
| `remove()` | Remove and return the head. Throws an exception if empty. | `minHeap.remove();` | O(log n) |
| `remove(Object o)` | Remove a specific matching element. | `minHeap.remove(20);` | O(n) |
| `contains(Object o)` | Check whether an element exists. | `minHeap.contains(25);` | O(n) |
| `size()` | Return the number of elements. | `minHeap.size();` | O(1) |
| `isEmpty()` | Check whether the queue is empty. | `minHeap.isEmpty();` | O(1) |
| `clear()` | Remove all elements. | `minHeap.clear();` | O(n) |
| `addAll(Collection<? extends E> c)` | Insert multiple elements. | `minHeap.addAll(List.of(5, 8));` | O(k log(n + k)) upper bound |
| `toArray()` | Copy heap elements into an array. | `minHeap.toArray();` | O(n) |
| `iterator()` | Create an iterator to traverse elements in unspecified order. | `minHeap.iterator();` | O(1) to create |

#### Min-heap vs max-heap
```java
// Min-heap: smallest first
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

// Max-heap: largest first
PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Comparator.reverseOrder());

maxHeap.offer(10);
maxHeap.offer(30);
maxHeap.offer(20);

System.out.println(maxHeap.poll()); // 30
```
| Operation | Min-heap | Max-heap |
|---|---|---|
| Head | Smallest element | Largest element |
| Insert | O(log n) | O(log n) |
| Read head | O(1) | O(1) |
| Remove head | O(log n) | O(log n) |
| Search arbitrary element | O(n) | O(n) |

### Custom object priority
```java
record Task(String name, int priority) {}

PriorityQueue<Task> tasks = new PriorityQueue<>(
        Comparator.comparingInt(Task::priority)
);

tasks.offer(new Task("Email", 3));
tasks.offer(new Task("Production issue", 1));

System.out.println(tasks.poll().name());
// Production issue
```
Important behavior:
- Allows duplicates, but not null.
- Not thread-safe.
- Equal-priority elements do not necessarily come out in insertion order.
- Iterating over a PriorityQueue does not produce sorted order.
- Changing a stored object's priority does not automatically reheapify it.
- An individual insertion may cost O(n) when the backing array grows.

### ArrayDeque as a Queue
Use case: General-purpose FIFO queue when we do not need concurrent access or blocking operations.
```java
Queue<Integer> queue = new ArrayDeque<>();

queue.offer(10);
queue.offer(20);
queue.offer(30);

System.out.println(queue.poll()); // 10
System.out.println(queue.peek()); // 20
```
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `offer(E e)` | Insert an element at the tail. | `queue.offer(40);` | O(1) amortized |
| `add(E e)` | Insert an element at the tail. | `queue.add(50);` | O(1) amortized |
| `poll()` | Remove and return the head, or return `null` if empty. | `queue.poll();` | O(1) amortized |
| `remove()` | Remove and return the head, or throw an exception if empty. | `queue.remove();` | O(1) amortized |
| `peek()` | Read the head without removing it, or return `null` if empty. | `queue.peek();` | O(1) |
| `element()` | Read the head without removing it, or throw an exception if empty. | `queue.element();` | O(1) |
| `remove(Object o)` | Remove the first occurrence of a matching element. | `queue.remove(30);` | O(n) |
| `contains(Object o)` | Check whether an element exists. | `queue.contains(20);` | O(n) |
| `size()` | Return the number of elements. | `queue.size();` | O(1) |
| `isEmpty()` | Check whether the deque is empty. | `queue.isEmpty();` | O(1) |
| `clear()` | Remove all elements. | `queue.clear();` | O(n) |
| `iterator()` | Create an iterator to traverse from head to tail. | `queue.iterator();` | O(1) to create |

ArrayDeque uses a resizable circular array. It does not allow null and is not thread-safe. Its deque-specific methods are covered in the next section.

### LinkedList as a Queue
Use case: A queue that also needs list operations or linked-node operations at both ends.

```java
Queue<Integer> queue = new LinkedList<>();

queue.offer(10);
queue.offer(20);
queue.offer(30);

System.out.println(queue.poll()); // 10
```
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `offer(E e)` | Add an element at the tail. | `queue.offer(40);` | O(1) |
| `add(E e)` | Add an element at the tail. | `queue.add(50);` | O(1) |
| `poll()` | Remove and return the head, or return `null` if empty. | `queue.poll();` | O(1) |
| `remove()` | Remove and return the head, or throw an exception if empty. | `queue.remove();` | O(1) |
| `peek()` | Read the head without removing it, or return `null` if empty. | `queue.peek();` | O(1) |
| `element()` | Read the head without removing it, or throw an exception if empty. | `queue.element();` | O(1) |
| `remove(Object o)` | Remove the first occurrence of a matching element. | `queue.remove(20);` | O(n) |
| `contains(Object o)` | Search for an element. | `queue.contains(30);` | O(n) |
| `size()` | Return the number of elements. | `queue.size();` | O(1) |
| `isEmpty()` | Check whether the queue is empty. | `queue.isEmpty();` | O(1) |
| `clear()` | Remove all nodes. | `queue.clear();` | O(n) in OpenJDK |

Although LinkedList permits null, avoid storing it when using poll() or peek() because null also indicates an empty queue.

### ConcurrentLinkedQueue
Use case: Thread-safe, non-blocking FIFO queues for producers and consumers when waiting for capacity or data is not required.

```java
Queue<Integer> queue = new ConcurrentLinkedQueue<>();

queue.offer(10);
queue.offer(20);

Integer next = queue.poll(); // 10
```

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `offer(E e)` | Enqueue an element at the tail. | `queue.offer(30);` | O(1) typical, excluding contention |
| `add(E e)` | Enqueue an element at the tail. | `queue.add(40);` | O(1) typical, excluding contention |
| `poll()` | Remove and return the head, or return `null` if empty. | `queue.poll();` | O(1) typical, excluding contention |
| `peek()` | Read the head without removing it, or return `null` if empty. | `queue.peek();` | O(1) typical |
| `remove(Object o)` | Remove a matching element. | `queue.remove(20);` | O(n) typical |
| `contains(Object o)` | Search for an element. | `queue.contains(20);` | O(n) |
| `size()` | Count the elements by traversal. | `queue.size();` | O(n) |
| `isEmpty()` | Check whether the queue is empty. | `queue.isEmpty();` | O(1) |
| `iterator()` | Create a weakly consistent iterator. | `queue.iterator();` | O(1) to create |
| `addAll(Collection<? extends E> c)` | Append elements from another collection. | `queue.addAll(List.of(30, 40));` | O(k) typical |

Important behavior:
- Thread-safe and unbounded in the API sense.
- Does not allow null.
- size() can be inaccurate if other threads modify the queue during traversal.
- poll() returns immediately when empty; it does not wait.
- Iterators are weakly consistent, not snapshots.
- Concurrent contention can cause retries, so individual operation latency is not guaranteed constant.

### BlockingQueue
Use case: Producer-consumer systems where a producer may need to wait for space or a consumer may need to wait for an element.

```java
BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

queue.offer(10);
queue.offer(20);
boolean added = queue.offer(30); // false
```
BlockingQueue method table

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `add(E e)` | Insert an element or throw an exception if the queue is full. | `queue.add(30);` | Implementation-dependent |
| `offer(E e)` | Insert an element or return `false` if the queue is full. | `queue.offer(30);` | Implementation-dependent |
| `put(E e)` | Wait until space becomes available, then insert. | `queue.put(30);` | Operation cost plus waiting |
| `offer(E e, long timeout, TimeUnit unit)` | Wait up to the specified timeout for space to become available. | `queue.offer(30, 1, TimeUnit.SECONDS);` | Operation cost plus waiting |
| `remove()` | Remove and return the head, or throw an exception if empty. | `queue.remove();` | Implementation-dependent |
| `poll()` | Remove and return the head, or return `null` if empty. | `queue.poll();` | Implementation-dependent |
| `take()` | Wait until an element becomes available, then remove and return it. | `queue.take();` | Operation cost plus waiting |
| `poll(long timeout, TimeUnit unit)` | Wait up to the specified timeout for an element. | `queue.poll(1, TimeUnit.SECONDS);` | Operation cost plus waiting |
| `peek()` | Read the head without removing it, or return `null` if empty. | `queue.peek();` | Implementation-dependent |
| `element()` | Read the head without removing it, or throw an exception if empty. | `queue.element();` | Implementation-dependent |
| `remainingCapacity()` | Return the estimated number of additional elements the queue can accept without blocking. | `queue.remainingCapacity();` | Usually O(1) |
| `drainTo(Collection<? super E> c)` | Transfer available elements into another collection. | `queue.drainTo(new ArrayList<>());` | Implementation-dependent |
| `drainTo(Collection<? super E> c, int maxElements)` | Transfer up to the specified number of elements into another collection. | `queue.drainTo(new ArrayList<>(), 2);` | Implementation-dependent |

put(), take() and timed operations can throw InterruptedException

#### Four ways to insert and remove

| Behavior | Insert | Remove |
|---|---|---|
| Throw on failure | `add(e)` | `remove()` |
| Return special value | `offer(e)` | `poll()` |
| Wait indefinitely | `put(e)` | `take()` |
| Wait with timeout | `offer(e, t, unit)` | `poll(t, unit)` |

For removal, the failure condition is an empty queue. Some implementations have additional rules, such as delayed availability.

### ArrayBlockingQueue
Use case: Bounded FIFO queue with a fixed capacity and backpressure

```java
BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);

queue.offer(10);
queue.offer(20);
queue.offer(30);

System.out.println(queue.offer(40)); // false
```
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `offer(E e)` | Insert an element if space is available; otherwise return `false`. | `queue.offer(40);` | O(1) |
| `put(E e)` | Wait until space is available, then insert the element. | `queue.put(40);` | O(1) plus waiting |
| `poll()` | Remove and return the head if present; otherwise return `null`. | `queue.poll();` | O(1) |
| `take()` | Wait until an element is available, then remove and return it. | `queue.take();` | O(1) plus waiting |
| `peek()` | Read the head without removing it, or return `null` if empty. | `queue.peek();` | O(1) |
| `remainingCapacity()` | Return the number of additional elements that can be inserted without blocking. | `queue.remainingCapacity();` | O(1) |
| `size()` | Return the current number of elements. | `queue.size();` | O(1) |
| `contains(Object o)` | Search for an element. | `queue.contains(20);` | O(n) |
| `remove(Object o)` | Remove a matching element. | `queue.remove(20);` | O(n) |
| `drainTo(Collection<? super E> c)` | Transfer available elements into another collection. | `queue.drainTo(new ArrayList<>());` | O(n), assuming constant-time destination insertion |
| `clear()` | Remove all elements. | `queue.clear();` | O(n) |

```java
// Optional fair ordering for waiting threads
BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(100, true);
```
Fixed capacity, FIFO element order, no null elements. Fairness concerns waiting threads, not element priority. Complexity excludes lock contention and waiting.

### DelayQueue
Use case: Delayed task execution, expiration processing and time-based scheduling. Elements must implement Delayed.
```java
DelayQueue<Delayed> queue = new DelayQueue<>();
```
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `offer(E e)` | Insert an element with a delay. | `queue.offer(task);` | O(log n) |
| `put(E e)` | Insert an element with a delay. | `queue.put(task);` | O(log n) |
| `peek()` | Read the element with the earliest expiration time, even if it has not expired. | `queue.peek();` | O(1) |
| `poll()` | Remove and return the head if its delay has expired; otherwise return `null`. | `queue.poll();` | O(log n) if removed; O(1) otherwise |
| `take()` | Wait until the head element's delay expires, then remove and return it. | `queue.take();` | O(log n) plus waiting |
| `poll(long timeout, TimeUnit unit)` | Wait up to the specified timeout for an expired element. | `queue.poll(1, TimeUnit.SECONDS);` | O(log n) if removed, plus waiting |
| `size()` | Return the number of elements, including elements whose delays have not expired. | `queue.size();` | O(1) |
| `remove(Object o)` | Remove a specific matching element. | `queue.remove(task);` | O(n) |
| `drainTo(Collection<? super E> c)` | Transfer currently available (expired) elements into another collection. | `queue.drainTo(new ArrayList<>());` | O(k log n) typical |
| `clear()` | Remove all elements, including unexpired elements. | `queue.clear();` | O(n) |


Example:
```java
class DelayedTask implements Delayed {
    private final long deadline;
    private final String name;

    DelayedTask(String name, long delayMillis) {
        this.name = name;
        this.deadline = System.nanoTime()
                + TimeUnit.MILLISECONDS.toNanos(delayMillis);
    }

    @Override
    public long getDelay(TimeUnit unit) {
        return unit.convert(
                deadline - System.nanoTime(),
                TimeUnit.NANOSECONDS
        );
    }

    @Override
    public int compareTo(Delayed other) {
        DelayedTask task = (DelayedTask) other;
        return Long.compare(deadline, task.deadline);
    }

    @Override
    public String toString() {
        return name;
    }
}
```
```java
DelayQueue<DelayedTask> queue = new DelayQueue<>();
queue.offer(new DelayedTask("Send reminder", 5000));

DelayedTask task = queue.take(); // waits until expired
```

# Deque
A Deque (Double-Ended Queue) is a linear data structure in which elements can be inserted and removed from both ends: the front and the rear.

Unlike a normal Queue (FIFO), a Deque supports both queue-style and stack-style operations.
```text
Queue (Interface)
│
└── Deque (Interface)
    │
    ├── ArrayDeque (Class)
    │
    ├── LinkedList (Class)
    │
    └── ConcurrentLinkedDeque (Class)
```
Important relationships:
- Deque extends Queue.
- ArrayDeque implements Deque.
- LinkedList implements both Deque and List.
- ConcurrentLinkedDeque implements Deque and supports concurrent access.
- BlockingDeque extends both Deque and BlockingQueue.
- LinkedBlockingDeque implements BlockingDeque.


The most important concept in Deque is that many operations have two versions:
- One operates at the front.
- One operates at the rear.

### Insertion methods
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `addFirst(E e)` | Insert at the front; throws an exception if insertion fails. | `deque.addFirst(10);` | O(1) for ArrayDeque and LinkedList |
| `offerFirst(E e)` | Insert at the front; returns `false` if insertion fails. | `deque.offerFirst(10);` | O(1) for ArrayDeque and LinkedList |
| `addLast(E e)` | Insert at the rear; throws an exception if insertion fails. | `deque.addLast(20);` | O(1) for ArrayDeque and LinkedList |
| `offerLast(E e)` | Insert at the rear; returns `false` if insertion fails. | `deque.offerLast(20);` | O(1) for ArrayDeque and LinkedList |
| `add(E e)` | Insert at the rear; inherited from `Queue`. | `deque.add(30);` | O(1) for ArrayDeque and LinkedList |
| `offer(E e)` | Insert at the rear; inherited from `Queue`. | `deque.offer(30);` | O(1) for ArrayDeque and LinkedList |

### Removal methods
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `removeFirst()` | Removes the front element; throws `NoSuchElementException` if empty | `deque.removeFirst();` | O(1) |
| `pollFirst()` | Removes the front element; returns `null` if empty | `deque.pollFirst();` | O(1) |
| `removeLast()` | Removes the rear element; throws `NoSuchElementException` if empty | `deque.removeLast();` | O(1) |
| `pollLast()` | Removes the rear element; returns `null` if empty | `deque.pollLast();` | O(1) |
| `remove()` | Removes the front element; throws `NoSuchElementException` if empty | `deque.remove();` | O(1) |
| `poll()` | Removes the front element; returns `null` if empty | `deque.poll();` | O(1) |

### Retrieval methods (without removing)
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `getFirst()` | Retrieves the front element; throws `NoSuchElementException` if empty | `deque.getFirst();` | O(1) |
| `peekFirst()` | Retrieves the front element; returns `null` if empty | `deque.peekFirst();` | O(1) |
| `getLast()` | Retrieves the rear element; throws `NoSuchElementException` if empty | `deque.getLast();` | O(1) |
| `peekLast()` | Retrieves the rear element; returns `null` if empty | `deque.peekLast();` | O(1) |
| `element()` | Retrieves the front element; inherited from `Queue`; throws `NoSuchElementException` if empty | `deque.element();` | O(1) |
| `peek()` | Retrieves the front element; inherited from `Queue`; returns `null` if empty | `deque.peek();` | O(1) |

### Stack-style methods
Deque can also be used as a Stack.
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `push(E e)` | Inserts an element at the front (top of the stack) | `deque.push(10);` | O(1) amortized |
| `pop()` | Removes and returns the front element; throws `NoSuchElementException` if empty | `deque.pop();` | O(1) |

### Other useful methods
| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `size()` | Returns the number of elements | `deque.size();` | O(1) |
| `isEmpty()` | Checks whether the deque is empty | `deque.isEmpty();` | O(1) |
| `contains(Object o)` | Checks whether an element exists | `deque.contains(20);` | O(n) |
| `removeFirstOccurrence(Object o)` | Removes the first matching element, searching from the front; returns `true` if removed | `deque.removeFirstOccurrence(20);` | O(n) |
| `removeLastOccurrence(Object o)` | Removes the last matching element, searching from the rear; returns `true` if removed | `deque.removeLastOccurrence(20);` | O(n) |
| `iterator()` | Returns an iterator from front to rear | `deque.iterator();` | O(1) to create; O(n) to traverse |
| `descendingIterator()` | Returns an iterator from rear to front | `deque.descendingIterator();` | O(1) to create; O(n) to traverse |


## ArrayDeque
Resizable-array implementation of the Deque interface. It uses a circular array internally and grows when required.

Important characteristics
- Uses a resizable array internally.
- Supports insertion and removal at both ends.
- Does not allow null elements.
- Not thread-safe.
- Usually faster than Stack when used as a stack.
- Does not provide a fixed capacity.
- Iterators are fail-fast on a best-effort basis.

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `addFirst(E e)` | Inserts at the front | `deque.addFirst(10);` | O(1) amortized |
| `addLast(E e)` | Inserts at the rear | `deque.addLast(20);` | O(1) amortized |
| `removeFirst()` | Removes and returns the front element; throws if empty | `deque.removeFirst();` | O(1) |
| `removeLast()` | Removes and returns the rear element; throws if empty | `deque.removeLast();` | O(1) |
| `peekFirst()` | Reads the front element without removing it; returns `null` if empty | `deque.peekFirst();` | O(1) |
| `peekLast()` | Reads the rear element without removing it; returns `null` if empty | `deque.peekLast();` | O(1) |
| `contains(Object o)` | Checks whether a matching element exists | `deque.contains(20);` | O(n) |
| `remove(Object o)` | Removes the first matching element from the front; returns `true` if removed | `deque.remove(20);` | O(n) |
| `size()` | Returns the number of elements | `deque.size();` | O(1) |
| `clear()` | Removes all elements | `deque.clear();` | O(n) |

Example:
```java
import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeExample {

    public static void main(String[] args) {

        Deque<Integer> deque = new ArrayDeque<>();

        // Insert elements at both ends
        deque.addFirst(10);
        deque.addLast(20);
        deque.addFirst(5);

        // Deque: [5, 10, 20]

        System.out.println(deque);          // [5, 10, 20]

        System.out.println(deque.peekFirst()); // 5
        System.out.println(deque.peekLast());  // 20

        deque.removeFirst();
        deque.removeLast();

        // Deque: [10]
        System.out.println(deque);          // [10]
    }
}
```

## LinkedList as a Deque
LinkedList implements both List and Deque. Internally, it uses a doubly linked list.

Important characteristics
- Uses a doubly linked list internally.
- Supports insertion and removal at both ends.
- Allows duplicate elements and null.
- Not thread-safe.
- Can be used as a List, Queue, Deque, or Stack.
- Requires additional memory for node links.

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `addFirst(E e)` | Inserts at the front | `list.addFirst(10);` | O(1) |
| `addLast(E e)` | Inserts at the rear | `list.addLast(20);` | O(1) |
| `removeFirst()` | Removes and returns the front element; throws `NoSuchElementException` if empty | `list.removeFirst();` | O(1) |
| `removeLast()` | Removes and returns the rear element; throws `NoSuchElementException` if empty | `list.removeLast();` | O(1) |
| `getFirst()` | Reads the front element without removing it; throws `NoSuchElementException` if empty | `list.getFirst();` | O(1) |
| `getLast()` | Reads the rear element without removing it; throws `NoSuchElementException` if empty | `list.getLast();` | O(1) |
| `get(int index)` | Retrieves the element at the specified index | `list.get(2);` | O(n) |
| `contains(Object o)` | Checks whether a matching element exists | `list.contains(20);` | O(n) |
| `remove(Object o)` | Removes the first matching element; returns `true` if removed | `list.remove(Integer.valueOf(20));` | O(n) |
| `size()` | Returns the number of elements | `list.size();` | O(1) |

Example
```java
import java.util.Deque;
import java.util.LinkedList;

public class LinkedListDequeExample {

    public static void main(String[] args) {

        Deque<Integer> deque = new LinkedList<>();

        deque.addFirst(10);
        deque.addLast(20);
        deque.addFirst(5);

        // Deque: [5, 10, 20]

        System.out.println(deque);

        deque.removeFirst();
        deque.removeLast();

        // Deque: [10]
        System.out.println(deque);
    }
}
```

## ConcurrentLinkedDeque
Thread-safe, non-blocking implementation of Deque, designed for concurrent access.

Important characteristics
- Implements Deque.
- Uses a concurrent linked-node structure.
- Supports multiple threads without requiring external synchronization for ordinary operations.
- Non-blocking: operations do not wait for space to become available.
- Does not allow null.
- Weakly consistent iterators.
- Does not have a fixed capacity.

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `addFirst(E e)` | Inserts at the front | `deque.addFirst(10);` | O(1) |
| `addLast(E e)` | Inserts at the rear | `deque.addLast(20);` | O(1) |
| `offerFirst(E e)` | Inserts at the front; returns `true` on success | `deque.offerFirst(10);` | O(1) |
| `offerLast(E e)` | Inserts at the rear; returns `true` on success | `deque.offerLast(20);` | O(1) |
| `pollFirst()` | Removes and returns the front element; returns `null` if empty | `deque.pollFirst();` | O(1) typically |
| `pollLast()` | Removes and returns the rear element; returns `null` if empty | `deque.pollLast();` | O(1) typically |
| `peekFirst()` | Reads the front element; returns `null` if empty | `deque.peekFirst();` | O(1) typically |
| `peekLast()` | Reads the rear element; returns `null` if empty | `deque.peekLast();` | O(1) typically |
| `contains(Object o)` | Searches for a matching element | `deque.contains(20);` | O(n) |
| `size()` | Counts the elements by traversal | `deque.size();` | O(n) |

Note: Concurrent operations are designed for efficient constant-time end operations, but exact complexity guarantees are implementation-dependent. size() is O(n), not constant-time.

```java
import java.util.concurrent.ConcurrentLinkedDeque;

public class ConcurrentDequeExample {

    public static void main(String[] args) {

        ConcurrentLinkedDeque<Integer> deque =
                new ConcurrentLinkedDeque<>();

        deque.addFirst(10);
        deque.addLast(20);

        System.out.println(deque); // [10, 20]

        deque.pollFirst();

        System.out.println(deque); // [20]
    }
}
```

# Stack
The Stack class follows the LIFO (Last In, First Out) principle. The element inserted most recently is the first one removed.

In Java, we can implement stack behavior in two ways:
- Using the legacy Stack class.
- Using the Deque interface with ArrayDeque (generally preferred).

## Stack class – important methods

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `push(E item)` | Inserts and returns the element at the top | `stack.push(10);` | O(1) amortized |
| `pop()` | Removes and returns the top element; throws `EmptyStackException` if empty | `stack.pop();` | O(1) |
| `peek()` | Returns the top element without removing it; throws `EmptyStackException` if empty | `stack.peek();` | O(1) |
| `empty()` | Checks whether the stack is empty | `stack.empty();` | O(1) |
| `search(Object o)` | Returns the 1-based position of the nearest match from the top, or -1 if absent | `stack.search(20);` | O(n) |

push() can take O(n) when the backing array needs to grow. The amortized cost across many pushes is O(1).

### Understanding search()
Unlike indexOf(), search() starts counting from the top of the stack, beginning at 1.

```text
        Top
         ↓
      ┌────┐
      │ 30 │  search(30) = 1
      ├────┤
      │ 20 │  search(20) = 2
      ├────┤
      │ 10 │  search(10) = 3
      └────┘
```
```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.search(30)); // 1
System.out.println(stack.search(20)); // 2
System.out.println(stack.search(10)); // 3
System.out.println(stack.search(50)); // -1

System.out.println(stack.indexOf(20)); // 1
```
If there are duplicates, search() returns the position of the matching element closest to the top.

### Inherited methods
Because Stack extends Vector, it inherits many methods that are not part of the basic stack abstraction.

| Method | Purpose | Small example | Time complexity |
|---|---|---|---|
| `size()` | Returns the number of elements | `stack.size();` | O(1) |
| `isEmpty()` | Checks whether the stack is empty | `stack.isEmpty();` | O(1) |
| `get(int index)` | Retrieves the element at an index, counting from the bottom | `stack.get(0);` | O(1) |
| `set(int index, E e)` | Replaces the element at an index and returns the old element | `stack.set(0, 50);` | O(1) |
| `add(E e)` | Appends an element at the top | `stack.add(40);` | O(1) amortized |
| `add(int index, E e)` | Inserts an element at a specific index, shifting later elements | `stack.add(1, 15);` | O(n) |
| `contains(Object o)` | Checks whether a matching element exists | `stack.contains(20);` | O(n) |
| `indexOf(Object o)` | Returns the first matching index from the bottom, or -1 if absent | `stack.indexOf(20);` | O(n) |
| `remove(int index)` | Removes and returns the element at an index, shifting later elements | `stack.remove(0);` | O(n) |
| `remove(Object o)` | Removes the first matching element from the bottom; returns whether it was removed | `stack.remove(Integer.valueOf(20));` | O(n) |
| `clear()` | Removes all elements | `stack.clear();` | O(n) |

Important interview point: With Stack<Integer>, stack.remove(1) removes the element at index 1, not the value 1. Use stack.remove(Integer.valueOf(1)) to remove that value.

```java
import java.util.Stack;

public class StackExample {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        // Insert elements at the top
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack);          // [10, 20, 30]

        // Read the top without removing it
        System.out.println(stack.peek());   // 30
        System.out.println(stack.size());   // 3

        // Remove and return the top element
        int removedElement = stack.pop();

        System.out.println(removedElement); // 30
        System.out.println(stack);          // [10, 20]

        // Search from the top, starting at position 1
        System.out.println(stack.search(10)); // 2

        System.out.println(stack.empty());  // false

        stack.pop();
        stack.pop();

        System.out.println(stack.empty());  // true
    }
}
```

### Using ArrayDeque as a Stack
For new single-threaded code, prefer Deque<E> with ArrayDeque<E> over the legacy Stack class

| Operation | `Stack` | `ArrayDeque` | Time complexity |
|---|---|---|---|
| Insert at top | `stack.push(10);` | `deque.push(10);` | O(1) amortized |
| Remove top | `stack.pop();` | `deque.pop();` | O(1) |
| Read top | `stack.peek();` | `deque.peek();` | O(1) |
| Check empty | `stack.empty();` / `stack.isEmpty();` | `deque.isEmpty();` | O(1) |
| Count elements | `stack.size();` | `deque.size();` | O(1) |
| Check membership | `stack.contains(10);` | `deque.contains(10);` | O(n) |
| Clear | `stack.clear();` | `deque.clear();` | O(n) |
| Search position | `stack.search(10);` | No direct equivalent | O(n) for `Stack.search()` |

push() and pop() on a deque operate at the front, so the top is the first element in iteration order.

```java
import java.util.ArrayDeque;
import java.util.Deque;

public class DequeAsStackExample {

    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Top is at the front
        System.out.println(stack);        // [30, 20, 10]

        System.out.println(stack.peek()); // 30
        System.out.println(stack.pop());  // 30
        System.out.println(stack.pop());  // 20
        System.out.println(stack.pop());  // 10

        System.out.println(stack.isEmpty()); // true
        System.out.println(stack.peek());    // null
    }
}
```
Notice that Stack prints elements from bottom to top, whereas ArrayDeque prints them from front to rear. Both examples still remove elements in LIFO order.

# Map
A Map<K, V> stores data as key-value pairs. Each key must be unique according to the map's key comparison rules, but multiple keys can map to the same value.

Unlike List, Set, and Queue, Map does not extend the Collection interface. It is a separate branch of the Java Collections Framework.

## Map interface — important methods
### Insertion and updating
Complexities in the following tables assume a HashMap unless stated otherwise. Other implementations may differ.

| Method | Purpose | Small example | Typical complexity |
|---|---|---|---|
| `put(K key, V value)` | Inserts or replaces a mapping; returns the previous value, or `null` if none | `map.put(1, "A");` | O(1) average, amortized |
| `putIfAbsent(K key, V value)` | Inserts if the key is absent or mapped to `null` | `map.putIfAbsent(1, "A");` | O(1) average |
| `putAll(Map m)` | Copies mappings from another map, replacing existing values for matching keys | `map.putAll(other);` | O(m) average, amortized for m entries |
| `replace(K key, V value)` | Replaces the value only if the key exists; returns the previous value | `map.replace(1, "B");` | O(1) average |
| `replace(K key, V oldValue, V newValue)` | Replaces only if the current value matches; returns `boolean` | `map.replace(1, "A", "B");` | O(1) average |

### Retrieval and checking

Retrieval and checking

| Method | Purpose | Small example | Typical complexity |
|---|---|---|---|
| `get(Object key)` | Returns the value for a key, or `null` if absent | `map.get(1);` | O(1) average |
| `getOrDefault(Object key, V defaultValue)` | Returns the mapped value, or the default if the key is absent | `map.getOrDefault(1, "N/A");` | O(1) average |
| `containsKey(Object key)` | Checks whether the key exists | `map.containsKey(1);` | O(1) average |
| `containsValue(Object value)` | Searches for a matching value | `map.containsValue("A");` | O(capacity + n) worst case |
| `size()` | Returns the number of mappings | `map.size();` | O(1) |
| `isEmpty()` | Checks whether the map is empty | `map.isEmpty();` | O(1) |

Null pitfall: get() returning null does not necessarily mean the key is absent. Use containsKey() to distinguish an absent key from a key mapped to null. getOrDefault() returns the default only when the key is absent.

### Removal

| Method | Purpose | Small example | Typical complexity |
|---|---|---|---|
| `remove(Object key)` | Removes the mapping and returns its previous value, or `null` if absent | `map.remove(1);` | O(1) average |
| `remove(Object key, Object value)` | Removes only if both key and value match; returns `boolean` | `map.remove(1, "A");` | O(1) average |
| `clear()` | Removes all mappings | `map.clear();` | O(capacity) for a nonempty HashMap |

### Views and iteration

| Method | Purpose | Small example | Typical complexity |
|---|---|---|---|
| `keySet()` | Returns a set view of the keys | `map.keySet();` | O(1) to obtain view |
| `values()` | Returns a collection view of the values | `map.values();` | O(1) to obtain view |
| `entrySet()` | Returns a set view of key-value entries | `map.entrySet();` | O(1) to obtain view |
| `forEach(BiConsumer action)` | Processes each key-value mapping | `map.forEach((k, v) -> System.out.println(k + ": " + v));` | O(capacity + n) for traversal, excluding action cost |

These views are backed by the map, not independent copies. Removing an entry through a supported view removes the corresponding mapping from the map.

```java
for (Map.Entry<Integer, String> entry : map.entrySet()) {
    System.out.println(entry.getKey() + ": " + entry.getValue());
}
```
For key and value together, entrySet() avoids a separate lookup for every key.

### Functional update methods (Java 8+)

| Method | Purpose | Small example | Typical complexity |
|---|---|---|---|
| `computeIfAbsent(K key, Function mappingFunction)` | Computes and stores a value if the key is absent or mapped to `null`; does not store a `null` result | `map.computeIfAbsent(key, k -> new ArrayList<>());` | O(1) average |
| `computeIfPresent(K key, BiFunction remappingFunction)` | Recomputes the value if the key is mapped to a non-null value | `map.computeIfPresent(key, (k, v) -> v + 1);` | O(1) average |
| `compute(K key, BiFunction remappingFunction)` | Computes a new value whether the key exists or not | `map.compute(key, (k, v) -> v == null ? 1 : v + 1);` | O(1) average |
| `merge(K key, V value, BiFunction remappingFunction)` | Inserts the supplied value if absent or mapped to `null`; otherwise combines it with the existing value | `map.merge(key, 1, Integer::sum);` | O(1) average |
| `replaceAll(BiFunction function)` | Replaces the value of every mapping using the function | `map.replaceAll((k, v) -> v + 1);` | O(capacity + n) |

For HashMap, the single-key operations are typically O(1) average, excluding callback work; replaceAll() traverses the table. A remapping function returning null can remove a mapping; computeIfAbsent() returning null simply leaves it uninserted. merge() requires a non-null supplied value.


## HashMap
The most commonly used general-purpose map implementation. It uses hashing to locate entries and does not guarantee iteration order.

Characteristics
- Allows one null key and multiple null values.
- Allows duplicate values, but not duplicate keys.
- Not thread-safe.
- Uses buckets internally; collisions can occur.
- Default initial capacity is 16 when allocated, and default load factor is 0.75.
- In Java 8+, heavily collided buckets may become balanced trees when conditions are met.

| Operation | Example | Typical complexity |
|---|---|---|
| Insert | `map.put(1, "A");` | O(1) average, amortized |
| Retrieve by key | `map.get(1);` | O(1) average |
| Remove by key | `map.remove(1);` | O(1) average |
| Search by value | `map.containsValue("A");` | O(capacity + n) worst case |
| Traverse all entries | `map.entrySet().iterator();` | O(capacity + n) for full traversal |

A resize can take O(n). Collisions can make operations slower; tree bins improve many heavily collided cases, but do not assume every possible lookup is guaranteed O(log n).

Key rules:

If two keys are equal according to equals(), they must have the same hashCode(). Different keys may share a hash code.

Avoid changing fields used by equals() or hashCode() while a key is stored in a HashMap, because subsequent lookups may fail.

Best use: Fast lookup, frequency counting, grouping and key-based updates.

## LinkedHashMap
Extends HashMap and maintains a linked ordering of entries.

| Feature                      | Behavior                                      |
|------------------------------|-----------------------------------------------|
| Default ordering             | Insertion order                               |
| Optional ordering            | Access order                                  |
| Null key and values          | One null key and multiple null values allowed |
| Basic lookup and insertion   | O(1) average                                  |
| Full iteration               | O(n)                                          |
| Thread-safe                  | No                                            |

```java
Map<Integer, String> map = new LinkedHashMap<>();

map.put(3, "C");
map.put(1, "A");
map.put(2, "B");

System.out.println(map.keySet()); // [3, 1, 2]
```
Updating an existing key does not change its insertion position in the default mode. 
In access-order mode, operations such as get() move the accessed entry toward the most recently used end

#### LRU cache example
LRU means Least Recently Used. An access-order LinkedHashMap can evict the least recently used entry when capacity is exceeded.

```java
import java.util.LinkedHashMap;
import java.util.Map;

public class LruCache<K, V> extends LinkedHashMap<K, V> {

    private final int maxSize;

    public LruCache(int maxSize) {
        // true enables access order
        super(16, 0.75f, true);

        if (maxSize <= 0) {
            throw new IllegalArgumentException("Size must be positive");
        }

        this.maxSize = maxSize;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > maxSize;
    }

    public static void main(String[] args) {
        LruCache<Integer, String> cache = new LruCache<>(2);

        cache.put(1, "A");
        cache.put(2, "B");

        // Key 1 becomes the most recently accessed
        cache.get(1);

        // Key 2 is evicted
        cache.put(3, "C");

        System.out.println(cache); // {1=A, 3=C}
    }
}
```
Average get() and put() are O(1). This implementation is not thread-safe.

#### SortedMap, NavigableMap and TreeMap
SortedMap maintains keys in sorted order. NavigableMap adds methods to find nearby keys and navigate ranges. TreeMap implements both using a red-black tree.

| Method               | Purpose                          | Example                   | Complexity |
|----------------------|----------------------------------|---------------------------|------------|
| `firstKey()`         | Returns the smallest key         | `map.firstKey();`         | O(log n)   |
| `lastKey()`          | Returns the largest key          | `map.lastKey();`          | O(log n)   |
| `lowerKey(k)`        | Greatest key strictly below k     | `map.lowerKey(20);`       | O(log n)   |
| `floorKey(k)`        | Greatest key at or below k       | `map.floorKey(20);`       | O(log n)   |
| `ceilingKey(k)`      | Smallest key at or above k       | `map.ceilingKey(20);`     | O(log n)   |
| `higherKey(k)`       | Smallest key strictly above k    | `map.higherKey(20);`      | O(log n)   |
| `pollFirstEntry()`   | Removes and returns smallest entry | `map.pollFirstEntry();` | O(log n)   |
| `pollLastEntry()`    | Removes and returns largest entry | `map.pollLastEntry();`   | O(log n)   |
| `descendingMap()`    | Returns a reverse-order view     | `map.descendingMap();`    | O(1)       |


```java
NavigableMap<Integer, String> map = new TreeMap<>();

map.put(10, "A");
map.put(20, "B");
map.put(30, "C");

System.out.println(map.floorKey(20));   // 20
System.out.println(map.lowerKey(20));   // 10
System.out.println(map.ceilingKey(21)); // 30
System.out.println(map.higherKey(20));  // 30

System.out.println(map.subMap(10, true, 30, false));
// {10=A, 20=B}
```

### Hashtable
A legacy synchronized map class.
- Does not allow null keys or values.
- Synchronizes individual operations.
- Does not guarantee sorted or insertion order.
- Average lookup and insertion are O(1), with possible collision and resize costs.
- A sequence of operations is not automatically atomic just because individual methods are synchronized

```java
Map<Integer, String> map = new Hashtable<>();

map.put(1, "Java");
System.out.println(map.get(1)); // Java
```
| Feature                | Hashtable                                 | `Collections.synchronizedMap()`                    | ConcurrentHashMap |
|------------------------|-------------------------------------------|----------------------------------------------------|-------------------|
| Thread-safe operations | Yes                                       | Yes, through wrapper                              | Yes               |
| Null keys/values       | No                                        | Depends on backing map                             | No                |
| Iteration              | Legacy enumerations / fail-fast iterators | External synchronization required during iteration | Weakly consistent |
| Typical use            | Legacy code                               | Synchronized wrapper around an existing map        | Concurrent access |


### ConcurrentHashMap
A thread-safe map designed for concurrent access.
- Does not allow null keys or values.
- Supports concurrent reads and updates.
- Java 8+ uses techniques including CAS and synchronization at bucket level for updates, rather than locking the entire map for every operation.
- Iterators are weakly consistent, not fail-fast.
- Provides atomic per-key operations such as putIfAbsent(), compute() and merge().

```java
ConcurrentMap<String, Integer> counts = new ConcurrentHashMap<>();

// Atomically update the mapping for this key
counts.merge("Java", 1, Integer::sum);
```
Avoid get() followed by put() for a concurrent increment: two threads could read the same old value and lose an update.


| Method                 | Purpose                                   | Typical complexity                |
|------------------------|-------------------------------------------|-----------------------------------|
| `putIfAbsent()`        | Atomically insert if the key is absent    | O(1) average                      |
| `computeIfAbsent()`    | Compute and insert a value if absent      | O(1) average, excluding callback |
| `merge()`              | Atomically combine values for a key       | O(1) average, excluding callback |
| `mappingCount()`       | Return estimated mapping count as a long  | O(1) typical                      |

### EnumMap
A specialized map whose keys must belong to one enum type.
```java
enum Status {
    NEW, IN_PROGRESS, DONE
}

Map<Status, Integer> counts = new EnumMap<>(Status.class);

counts.put(Status.NEW, 5);
counts.put(Status.DONE, 10);

System.out.println(counts); // {NEW=5, DONE=10}
```

- Uses an array-based representation indexed by enum ordinal.
- Iterates in enum declaration order.
- Does not allow null keys; allows null values.
- Basic key operations are O(1).
- Not thread-safe.

Best use: Status counts, configuration and mappings keyed by enum constants.

