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































