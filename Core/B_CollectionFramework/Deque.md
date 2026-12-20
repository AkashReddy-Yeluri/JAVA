## Deque
Deque stands for Double-Ended Queue. 
Unlike a regular Queue, a Deque allows insertion and removal from both ends.
![img.png](DequeExample.png)

For example, consider a task-management application.

Initially:
```text
Front                         Rear
  |                             |
  v                             v
[Task-101] [Task-102] [Task-103]
```
We can:
- Add an urgent task at the front.
- Add a normal task at the rear.
- Remove a task from the front.
- Remove a task from the rear.

This flexibility is the main feature of a Deque.

### Why do we need Deque?
A normal Queue primarily supports insertion at the rear and removal from the front.

A Deque supports operations at both ends.

Practical applications include:
1. Adding and removing tasks from either end.
2. Sliding window algorithms.
3. Palindrome checking.
4. Maintaining recent activity.
5. Implementing a queue.
6. Implementing a stack.
7. Work-stealing task scheduling (using suitable concurrent Deque implementations).

### Deque in Java
Deque is an interface available in the java.util package.

It extends the Queue interface.
```text
Iterable
   |
Collection
   |
Queue
   |
Deque
```
Important implementations:
```text
Implementation	Internal structure
ArrayDeque	    Resizable circular array
LinkedList	    Doubly linked list
```
Example:
```java
Deque<String> tasks = new ArrayDeque<>();
```
Here:
- Deque is the interface.
- ArrayDeque is the implementation.

We cannot instantiate the Deque interface directly.

### Deque interface methods
Deque provides methods to insert, remove and examine elements at both ends.

| Operation | Front | Rear |
|---|---|---|
| Insert (throws exception) | `addFirst(e)` | `addLast(e)` |
| Insert (special value) | `offerFirst(e)` | `offerLast(e)` |
| Remove (throws exception) | `removeFirst()` | `removeLast()` |
| Remove (special value) | `pollFirst()` | `pollLast()` |
| Examine (throws exception) | `getFirst()` | `getLast()` |
| Examine (special value) | `peekFirst()` | `peekLast()` |

Let's understand each group.

#### Insertion methods
`addFirst() and addLast()`
```java
Deque<String> tasks = new ArrayDeque<>();

tasks.addFirst("Urgent Task");
tasks.addLast("Normal Task");
tasks.addFirst("Critical Task");

System.out.println(tasks);
```
Output:
```text
[Critical Task, Urgent Task, Normal Task]
```
Explanation:
1. Urgent Task is inserted at the front.
2. Normal Task is inserted at the rear.
3. Critical Task is inserted at the front.

`offerFirst() and offerLast()`

They perform the same insertion operations but return a boolean indicating success or failure instead of throwing an exception when insertion cannot be performed.

```java
Deque<String> tasks = new ArrayDeque<>();

boolean firstInserted = tasks.offerFirst("Urgent Task");
boolean lastInserted = tasks.offerLast("Normal Task");

System.out.println(firstInserted);
System.out.println(lastInserted);
```
Output:
```text
true
true
```
#### Removal methods
`removeFirst() and removeLast()`
```java
Deque<String> tasks = new ArrayDeque<>();

tasks.addLast("Task-101");
tasks.addLast("Task-102");
tasks.addLast("Task-103");

System.out.println(tasks.removeFirst());
System.out.println(tasks.removeLast());

System.out.println(tasks);
```
Output:
```text
Task-101
Task-103
[Task-102]
```
- removeFirst() removes the front element.
- removeLast() removes the rear element.

If the Deque is empty, both throw NoSuchElementException.

`pollFirst() and pollLast()`

They remove and return elements from their respective ends.

If the Deque is empty, they return null.
```java
Deque<String> tasks = new ArrayDeque<>();

System.out.println(tasks.pollFirst()); // null
System.out.println(tasks.pollLast());  // null
```

#### Examination methods
These methods return elements without removing them.

`getFirst() and getLast()`
```java
Deque<String> tasks = new ArrayDeque<>();

tasks.addLast("Task-101");
tasks.addLast("Task-102");

System.out.println(tasks.getFirst());
System.out.println(tasks.getLast());
```
O/p:
```text
Task-101
Task-102
```
If the Deque is empty, they throw NoSuchElementException.

`peekFirst() and peekLast()`
```java
Deque<String> tasks = new ArrayDeque<>();

tasks.addLast("Task-101");
tasks.addLast("Task-102");

System.out.println(tasks.peekFirst());
System.out.println(tasks.peekLast());
```
Output:
```text
Task-101
Task-102
```
If the Deque is empty, both return null.

### Method comparison and empty Deque behaviour
| Method | Empty Deque Behaviour |
|---|---|
| `addFirst()` | Depends on capacity; throws an exception if insertion fails. |
| `offerFirst()` | Returns `false` if insertion fails. |
| `removeFirst()` | Throws `NoSuchElementException`. |
| `pollFirst()` | Returns `null`. |
| `getFirst()` | Throws `NoSuchElementException`. |
| `peekFirst()` | Returns `null`. |
| `addLast()` | Depends on capacity; throws an exception if insertion fails. |
| `offerLast()` | Returns `false` if insertion fails. |
| `removeLast()` | Throws `NoSuchElementException`. |
| `pollLast()` | Returns `null`. |
| `getLast()` | Throws `NoSuchElementException`. |
| `peekLast()` | Returns `null`. |

**_Interview point_**: The offer, poll and peek methods are useful when we want to handle unsuccessful insertion or an empty Deque without relying on exceptions.


### Other important Deque methods
Deque also inherits methods from Collection and Queue.

| Method | Purpose |
|---|---|
| `size()` | Returns the number of elements. |
| `isEmpty()` | Checks whether the Deque is empty. |
| `contains(Object o)` | Checks whether an element exists. |
| `remove(Object o)` | Removes the first matching element. |
| `clear()` | Removes all elements. |
| `iterator()` | Iterates from front to rear. |
| `descendingIterator()` | Iterates from rear to front. |
| `push(e)` | Inserts an element at the front. |
| `pop()` | Removes and returns the element from the front. |

`push() and pop()`

These methods are provided by Deque and are useful for stack-style operations
```java
Deque<String> tasks = new ArrayDeque<>();

tasks.push("Task-101");
tasks.push("Task-102");

System.out.println(tasks);
System.out.println(tasks.pop());
System.out.println(tasks);
```
Output:
```text
[Task-102, Task-101]
Task-102
[Task-101]
```
Here, push() inserts at the front and pop() removes from the front.

We will revisit these methods in detail when we study Stack, including the Queue vs Stack comparison.(Stack topic)

### ArrayDeque
ArrayDeque is a resizable-array implementation of the Deque interface.

ArrayDeque uses an array internally and manages it as a circular array.

A circular array allows elements to be inserted and removed at either end without shifting all the remaining elements after every operation.

Conceptual representation:
```text
Index:  0    1    2    3    4    5
       [ ]  [A]  [B]  [C]  [D]  [ ]

```
The actual array positions used for the front and rear can move around the array.

#### Why circular array?
Imagine a normal array:
```java
[A] [B] [C] [D] [ ]
```

If we remove the first element and shift all remaining elements left, we perform unnecessary work.

A circular array avoids this by advancing the front position.

Conceptually:

```text
Before removal:

[A] [B] [C] [D] [ ]

After removing A:

[ ] [B] [C] [D] [ ]

Front moves to B.
```
The unused position can later be reused when the rear wraps around.

#### Circular movement
If an array has capacity 6 and the rear is currently at index 5, the next rear position wraps to index 0.

Conceptually:
```text
Index:  0    1    2    3    4    5
       [ ]  [B]  [C]  [D]  [E]  [A]
        ^
        |
    Next position
```
This is why it is called a circular array.

The exact internal implementation details vary by JDK version. 
We will use this model to understand its behaviour.
```java
public class CircularArray {

    int[] arr = new int[5];

    int head = 0;
    int tail = 0;
    int size = 0;

    // Insert at rear
    void add(int value) {

        if (size == arr.length) {
            System.out.println("Array is full");
            return;
        }

        arr[tail] = value;

        tail = (tail + 1) % arr.length;

        size++;
    }

    // Remove from front
    int remove() {

        if (size == 0) {
            throw new RuntimeException("Array is empty");
        }

        int value = arr[head];

        head = (head + 1) % arr.length;

        size--;

        return value;
    }
}
```
Suppose:
```java
int[] arr = new int[5];
```
Insert:
```java
add(10);
add(20);
add(30);
add(40);
add(50);
```
```text
Index:   0      1      2      3      4
        [10]   [20]   [30]   [40]   [50]

Head = 0
Tail = 0  (next insertion position, wraps around)
Size = 5
```
Now the array is full.

Next, remove two elements:
```java
remove(); // 10
remove(); // 20
```
Now head moves from index 0 to index 2.
```text
Index:   0      1      2      3      4
        [  ]   [  ]   [30]   [40]   [50]
                       ↑
                      Head
Head = 2
Tail = 0
Size = 3
```
Notice that we did not shift 30, 40 and 50 to the left!

Insert 2 more elements

Perform:
```java
add(60);
add(70);
```
First insertion:
- tail = 0
- Insert 60 at index 0.
- Move tail to index 1.

Second insertion:
- tail = 1
- Insert 70 at index 1.
- Move tail to index 2.

```text
Index:   0      1      2      3      4
        [60]   [70]   [30]   [40]   [50]
                       ↑
                      Head
```
Final circular array representation
![img.png](CircularArrayRep.png)

Final values:
- Head = 2
- Tail = 2
- Size = 5

Logical order = 30, 40, 50, 60, 70

Important observation
- Even though the physical array starts with 60, 70, the actual queue starts with 30 because head is at index 2.

This is the advantage of a circular array: We reuse empty spaces at the beginning without shifting existing elements.

### Important characteristics of ArrayDeque

1. Implements the Deque interface.
2. Uses a resizable array internally.
3. Allows insertion and removal at both ends.
4. Does not allow null elements.
5. Allows duplicate elements.
6. Is not thread-safe.
7. Generally provides amortized O(1) insertion and removal at both ends.
8. Does not have a fixed capacity limit like a bounded queue, although it is constrained by available memory and implementation limits.
9. Supports forward and descending iteration.
10. Is generally a good choice when we need a non-thread-safe Deque.


### How ArrayDeque grows
When the internal array becomes full, ArrayDeque grows its storage.

Conceptually:
1. Allocate a larger array.
2. Copy existing elements into the new array.
3. Arrange the elements in the appropriate order.
4. Update the internal front and rear positions.
5. Continue operations using the new array.

A growth operation can take O(n) time, but insertions at the ends are amortized O(1).

### LinkedList as a Deque
LinkedList also implements the Deque interface.

It uses a doubly linked list internally.
![img.png](LinkedListDeque.png)

#### How it works
Each node stores:
- Element.
- Previous node reference.
- Next node reference.

When adding at the front:
```java
deque.addFirst("New Task");
```
A new node is linked before the current first node.

When adding at the rear:
```java
deque.addLast("New Task");
```
A new node is linked after the current last node.

Both operations take O(1) time.

Example
```java
Deque<String> tasks = new LinkedList<>();

tasks.addFirst("Task-102");
tasks.addFirst("Task-101");
tasks.addLast("Task-103");

System.out.println(tasks);

System.out.println(tasks.removeFirst());
System.out.println(tasks.removeLast());

System.out.println(tasks);
```
O/p:
```text
[Task-101, Task-102, Task-103]

Task-101
Task-103

[Task-102]
```

### Important characteristics
- Uses a doubly linked list.
- Allows null elements.
- Allows duplicates.
- Supports both-end insertion and removal.
- Does not require array resizing.
- Has additional memory overhead for node references.
- Is not thread-safe.

### ArrayDeque vs LinkedList

Both implement the `Deque` interface, but their internal structures are different.

| Feature | ArrayDeque | LinkedList |
|---|---|---|
| Internal structure | Resizable circular array | Doubly linked list |
| Insertion at front | Amortized O(1) | O(1) |
| Insertion at rear | Amortized O(1) | O(1) |
| Removal at front | O(1) | O(1) |
| Removal at rear | O(1) | O(1) |
| Access first element | O(1) | O(1) |
| Access last element | O(1) | O(1) |
| Null elements | Not allowed | Allowed |
| Duplicate elements | Allowed | Allowed |
| Thread-safe | No | No |
| Memory overhead | Generally lower | Higher due to node references |
| Resizing | Yes, when capacity needs to grow | No array resizing required |

### Why is ArrayDeque generally preferred?
Consider an application where we frequently add and remove tasks from both ends.

With ArrayDeque:
- Elements are stored in a contiguous array.
- No separate node object is required for every element.
- It generally has better memory locality.
- It avoids allocating a node for each insertion.
  
With LinkedList:
- Each insertion creates a node.
- Each node stores references to its neighbours.
- More memory is required for node management.

Therefore, ArrayDeque is generally preferred over LinkedList for Deque operations when null elements are not required.

This is not an absolute rule. The actual choice depends on application requirements.

### When should we use each?
| Requirement | Recommended Choice |
|---|---|
| General-purpose Deque | `ArrayDeque` |
| Frequent insertion/removal at both ends | `ArrayDeque` |
| Need to store null elements | `LinkedList` |
| Need both List and Deque operations on the same object | `LinkedList` |
| Want lower node-allocation overhead | `ArrayDeque` |

### Additional Deque methods
Two methods should also be included in our Deque:
- removeFirstOccurrence(Object o) — removes the first matching occurrence when searching from the front.
- removeLastOccurrence(Object o) — removes the last matching occurrence when searching from the front (equivalently, the first matching occurrence from the rear).
  
Example:
```java
Deque<Integer> numbers = new ArrayDeque<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);
numbers.add(20);
numbers.add(40);
numbers.add(20);

//[10, 20, 30, 20, 40, 20]

numbers.removeFirstOccurrence(20);

System.out.println(numbers);
// [10, 30, 20, 40, 20]

numbers.removeLastOccurrence(20);

System.out.println(numbers);
// [10, 30, 20, 40]
```
Both methods take O(n) time in the general case.

