## Queue
A Queue is a linear data structure that generally follows the FIFO (First In, First Out) principle.

FIFO means:

The element inserted first is generally the element removed first.

Consider an order-processing application. Orders arrive and wait to be processed in the order they are received.

![img.png](FIFO.png)

Suppose orders arrive in this sequence:
```text
Order-101
Order-102
Order-103
```
The processing order will be:
```text
First processed  : Order-101
Second processed : Order-102
Third processed  : Order-103
```

The two important ends of a Queue are:
- Rear (Tail): Where new elements are inserted.
- Front (Head): Where elements are removed.

### Basic Queue operations
```text
Operation	Meaning
Enqueue	    Insert an element into the Queue
Dequeue	    Remove an element from the Queue
Peek	    Examine the front element without removing it
```
In Java, we use methods such as offer(), poll() and peek() to perform these operations.

### Why do we need a Queue?
Queues are useful when elements need to be processed in a particular sequence.

Examples:
1. Processing customer orders.
2. Print job processing.
3. Background task execution.
4. Customer support ticket processing.
5. Breadth-First Search in graphs.
6. Processing messages in a messaging system.

#### Important characteristics
- A Queue can allow duplicate elements, depending on its implementation. Standard Java Queue implementations such as LinkedList and PriorityQueue allow duplicates.
- Null handling depends on the implementation.
- A Queue does not necessarily maintain insertion order in every implementation. PriorityQueue is an important exception.
- Queue is an interface in Java, not a concrete class.

### Simplified hierarchy of Queue
```text
Iterable
   |
Collection
   |
   +--- List
   |
   +--- Set
   |
   +--- Queue
          |
          +--- Deque
```
The important interfaces and classes are:

| Type | Purpose |
|---|---|
| `Queue` | Represents a Queue. |
| `Deque` | Represents a double-ended Queue. |
| `AbstractQueue` | Provides a skeletal implementation of the `Queue` interface. |
| `LinkedList` | Implements both `Queue` and `Deque`. |
| `PriorityQueue` | Implements a priority-based Queue. |
| `ArrayDeque` | Implements the `Deque` interface. |

**Note**: Queue is an interface. We cannot instantiate it directly.
```java
Queue<String> orders = new LinkedList<>();
```
Here:
- Queue<String> is the reference type.
- LinkedList<>() is the actual object.
- We are programming against the Queue interface.

Example:
```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Queue<String> orders = new LinkedList<>();

        // Enqueue (Add elements)
        orders.offer("Order 1");
        orders.offer("Order 2");
        orders.offer("Order 3");

        System.out.println(orders);

        // Dequeue (Remove first element)
        System.out.println("Removed: " + orders.poll());

        // Display remaining queue
        System.out.println("Queue: " + orders);

        // View front element
        System.out.println("Front: " + orders.peek());
    }
}
```
```text
[Order 1, Order 2, Order 3]
Removed: Order 1
Queue: [Order 2, Order 3]
Front: Order 2
```

### Queue Interface Methods
Java Queue provides six fundamental methods, divided into three pairs.

The six methods:

| Operation     | Throws Exception (If operation fails throws exception) | Returns Special Value |
|---------------|--------------------------------------------------------|---|
| Insert        | `add(e)`                                               | `offer(e)` |
| Remove head   | `remove()`                                             | `poll()` |
| Examine head  | `element()`                                            | `peek()` |

Let's understand each pair.

#### **add() vs offer()**
Both methods insert an element at the rear of the Queue.
```java
Queue<String> orders = new LinkedList<>();

orders.add("Order-101");
orders.offer("Order-102");

System.out.println(orders);
```
Output:`[Order-101, Order-102]`

What's the difference?

| Feature | `add()` | `offer()` |
|---|---|---|
| Purpose | Inserts an element. | Inserts an element. |
| If insertion fails | Throws an exception. | Returns `false`. |
| Typical usage | Used when insertion is expected to succeed. | Preferred for capacity-restricted Queues when insertion may fail. |

For an unbounded LinkedList Queue, both normally succeed because there is no size limit

####  **remove() vs poll()**
Both methods remove and return the front element.
```java
Queue<String> orders = new LinkedList<>();

orders.offer("Order-101");
orders.offer("Order-102");

String firstOrder = orders.remove();

System.out.println(firstOrder);
System.out.println(orders);
```
Output:
```text
Order-101
[Order-102]
```
Now lets compare their behaviour when the Queue is empty.

| Feature | `remove()` | `poll()` |
|---|---|---|
| Purpose | Removes and returns the front element. | Removes and returns the front element. |
| If Queue is empty | Throws `NoSuchElementException`. | Returns `null`. |

Scenario:
```java
Queue<String> orders = new LinkedList<>();

System.out.println(orders.poll()); // null
System.out.println(orders.remove()); // NoSuchElementException
```

#### **element() vs peek()**
Both methods examine the front element without removing it.
```java
Queue<String> orders = new LinkedList<>();

orders.offer("Order-101");
orders.offer("Order-102");

System.out.println(orders.element());
System.out.println(orders.peek());
System.out.println(orders);
```
OO/p:
```text
Order-101
Order-101
[Order-101, Order-102]
```
| Feature | `element()` | `peek()` |
|---|---|---|
| Purpose | Returns the front element. | Returns the front element. |
| If Queue is empty | Throws `NoSuchElementException`. | Returns `null`. |
| Removes the element? | No. | No. |

#### Complete method comparison
| Method | Queue Has Elements | Queue Is Empty |
|---|---|---|
| `add(e)` | Inserts the element. | Depends on capacity; may throw an exception if insertion fails. |
| `offer(e)` | Inserts the element. | Depends on capacity; returns `false` if insertion fails. |
| `remove()` | Removes and returns the head. | Throws `NoSuchElementException`. |
| `poll()` | Removes and returns the head. | Returns `null`. |
| `element()` | Returns the head without removing it. | Throws `NoSuchElementException`. |
| `peek()` | Returns the head without removing it. | Returns `null`. |

**Note**: Generally, offer(), poll() and peek() are convenient because they handle capacity or empty-Queue conditions without throwing exceptions.

### LinkedList as a Queue

Java's LinkedList implements both **List** and **Deque**, and therefore also implements **Queue**.

#### Internal structure
LinkedList uses a doubly linked list.

Each node contains:
1. The element.
2. A reference to the previous node.
3. A reference to the next node.
![img.png](DoublyLinkedList.png)

Conceptual structure:
```text
head                                      tail
 |                                          |
 v                                          v
[Order-101] <--> [Order-102] <--> [Order-103]
```
When LinkedList is used as a Queue:
- Insertion happens at the tail.
- Removal happens at the head.

#### Creating a Queue using LinkedList
```java
import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {

    public static void main(String[] args) {

        Queue<String> orders = new LinkedList<>();

        orders.offer("Order-101");
        orders.offer("Order-102");
        orders.offer("Order-103");

        System.out.println(orders);
        System.out.println("Processing: " + orders.poll());
        System.out.println("Remaining: " + orders);
    }
}
```
O/p:
```text
[Order-101, Order-102, Order-103]
Processing: Order-101
Remaining: [Order-102, Order-103]
```

#### Internal working of `offer()`
Suppose we execute:
```java
orders.offer("Order-104");
```
Conceptually:
1. Create a new node.
2. Store Order-104 inside it.
3. Link its previous reference to the current tail.
4. Update the current tail's next reference.
5. Update the tail pointer to the new node.

The insertion takes O(1) time.

#### Internal working of `poll()`
Suppose we execute:
```java
orders.poll();
```
Conceptually:
1. Check whether the Queue is empty.
2. Get the head node.
3. Store its element for returning.
4. Move the head pointer to the next node.
5. Clear the new head's previous reference.
6. Return the removed element.

The removal takes O(1) time.

#### Internal working of `peek()`
Conceptually:
1. Check whether the Queue is empty.
2. Access the head node.
3. Return its element.
4. Do not modify the Queue.

Time complexity: O(1).

#### Important LinkedList behaviours
- Allows duplicate elements.
- Allows null elements.
- Does not have a fixed capacity.
- Does not use an internal array.
- Does not provide thread safety by default.

### LinkedList Queue complexity
| Operation | Time Complexity |
|---|---|
| `offer()` | O(1) |
| `add()` | O(1) |
| `poll()` | O(1) |
| `remove()` | O(1) |
| `peek()` | O(1) |
| `element()` | O(1) |
| `contains()` | O(n) |
| `remove(Object)` | O(n) |

### PriorityQueue
A PriorityQueue is a Queue in which elements are processed according to their priority rather than simply their insertion order.

For example, imagine a hospital emergency system.

Patients may arrive in this order:
```text
Patient A - Normal priority
Patient B - Critical priority
Patient C - Medium priority
```
A priority-based processing system should process the critical patient first, even though that patient arrived second.

#### Important distinction
A PriorityQueue does not necessarily follow FIFO.

Its head is determined by the priority ordering.

For Java's natural ordering, the **_smallest element_** is at the head.

Example:
```java
import java.util.PriorityQueue;

public class PriorityQueueExample {

    public static void main(String[] args) {

        PriorityQueue<Integer> numbers = new PriorityQueue<>();

        numbers.offer(40);
        numbers.offer(10);
        numbers.offer(30);
        numbers.offer(20);

        System.out.println(numbers.peek());

        while (!numbers.isEmpty()) {
            System.out.println(numbers.poll());
        }
    }
}
```
O/p: Notice that the smallest element is removed first.
```text
10
10
20
30
40
```
#### Min Heap
By default, Java PriorityQueue uses a Min Heap.

A Min Heap is a complete binary tree in which every parent is less than or equal to its children.
![img.png](MinHeapTree.png)
The smallest element is always at the root.

**Note**: A Heap is not a completely sorted binary tree. It only maintains the parent-child priority property.

#### Max Heap

A Max Heap maintains the opposite property.

Every parent is greater than or equal to its children.
```text
          70
        /    \
       50     60
      /  \   /  \
     10  20 30  40
```
Java PriorityQueue can be configured as a Max Heap using a reverse-order Comparator.
```java
PriorityQueue<Integer> numbers = new PriorityQueue<>(Comparator.reverseOrder());

numbers.offer(40);
numbers.offer(10);
numbers.offer(30);
numbers.offer(20);

while (!numbers.isEmpty()) {
    System.out.println(numbers.poll());
}
```
O/p:
```text
40
30
20
10
```
We will study Comparator properly in the later Ordering topic.

#### PriorityQueue Internal Working
Java PriorityQueue uses an array-based binary heap.

**_Why an array?_**

A complete binary tree can be efficiently represented using an array.

Example:
```text
Heap:

          10
        /    \
       20     30
      /  \
     40  50
```
Array representation:
```text
Index:  0   1   2   3   4
Value: 10  20  30  40  50
```
We do not need separate node objects and left/right pointers.

#### Parent and child index calculations































