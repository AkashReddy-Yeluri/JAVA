## Stack
A Stack is a linear data structure that follows the LIFO (Last In, First Out) principle

This means the element inserted last will be removed first.

Think about a stack of chocolates I kept for you:
- You take a chocolate from the top.
- You cannot directly take the chocolate from the middle without first dealing with the chocolate above it.

(You can take from b/w as well anuko but stack kadha so ala follow avdham prasthutham....)
```java
Stack<String> chocolates = new Stack<>();

chocolates.push("Dairy Milk");
chocolates.push("5 Star");
chocolates.push("Snickers");
chocolates.push("KitKat");

// chelli steals chocolates
System.out.println(chocolates.pop()); // Snickers
System.out.println(chocolates.pop()); // KitKat
```
The lesson:

push() = annayya adds chocolates.

pop() = chelli steals the top chocolate.

peek() = chelli checks which chocolate is on top without stealing it.


Example: Application navigation history

Imagine a user navigates through these pages:
```text
Home
  ↓
Products
  ↓
Laptop Details
  ↓
Shopping Cart
```
If the user presses Back, the most recently visited page is removed from the top of the navigation history.
```text
Shopping Cart  ← Removed first
Laptop Details ← Removed second
Products       ← Removed third
Home           ← Last
```
This is LIFO behaviour.
### Stack Terminology

| Term | Meaning |
|---|---|
| Push | Insert an element onto the top of the Stack. |
| Pop | Remove the top element from the Stack. |
| Peek | View the top element without removing it. |
| Top | Position of the most recently inserted element. |
| Empty Stack | Stack containing no elements. |
| Overflow | Attempting to exceed a fixed Stack capacity. |
| Underflow | Attempting to remove an element from an empty Stack. |

Note: Java's legacy Stack class is dynamically resizable, so it does not have the same fixed-capacity overflow behaviour as a traditional fixed-size stack.

### How does Stack work?
Consider a stack storing product IDs.

Initially:
```java
Stack = []
```
Perform these operations:

Step 1: Push 101
```java
stack.push(101);
```
```text
TOP
101

Stack size = 1
```
Step 2: Push 102
```java
stack.push(102);
```
```text
TOP
102

101

Stack size = 2
```
Step 3: Push 103
```java
stack.push(103);
```
```text
TOP
103

102

101

Stack size = 3
```
Step 4: Pop
```java
int removed = stack.pop();
```
The value 103 is removed because it was inserted last
```text
Removed element = 103

Remaining Stack:
102
101
```
Step 5: Peek
```java
int top = stack.peek();
```
```text
top = 102
```
The element is not removed.

_Operation summary_
```text
Operation	Result
push(101)	[101]
push(102)	[101, 102]
push(103)	[101, 102, 103]
pop()	    Removes 103
peek()	    Returns 102 without removal
```
### Stack hierarchy in Java
Java provides a legacy class named Stack in the java.util package.

Its inheritance hierarchy is:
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
                  |
                Stack

```
Important observations:
1. Stack extends Vector.
2. Vector implements List.
3. Stack is therefore also a List.
4. Stack inherits many Vector methods, in addition to its own stack-specific methods.

Example:
```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);

// Stack-specific operation
stack.pop();

// Inherited List operation
stack.add(30);

// Inherited Vector operation
stack.addElement(40);
```
This is a significant design characteristic: Java's legacy Stack is not restricted to stack-only operations.

We can even access an element by index, which can violate the intended discipline of using only the top of a stack.

### Important Stack methods
The legacy Stack class provides five main stack-oriented methods.

#### push(E item)
Adds an element to the top of the Stack.
```java
Stack<String> history = new Stack<>();

history.push("Home");
history.push("Products");
history.push("Cart");

System.out.println(history); //[Home, Products, Cart]
```

#### pop()
Removes and returns the top element.
```java
Stack<String> history = new Stack<>();

history.push("Home");
history.push("Products");
history.push("Cart");

String removedPage = history.pop();

System.out.println(removedPage); //Cart
System.out.println(history); //[Home, Products]
```
Time complexity: O(1).

**Important**: Calling pop() on an empty Stack throws EmptyStackException.

#### peek()
Returns the top element without removing it.
```java
Stack<String> history = new Stack<>();

history.push("Home");
history.push("Products");

System.out.println(history.peek()); //Products
```
Time complexity: O(1)

#### empty()
Checks whether the Stack contains any elements.
```java
Stack<Integer> stack = new Stack<>();

System.out.println(stack.empty()); // true

stack.push(100);

System.out.println(stack.empty()); // false
```
Return type: boolean.

Time complexity: O(1).


#### search(Object o)
Searches for an element and returns its position measured from the top of the Stack.

This method is slightly different from indexOf().

Example:
```java
Stack<String> stack = new Stack<>();

stack.push("Home");
stack.push("Products");
stack.push("Cart");
stack.push("Payment");

System.out.println(stack.search("Payment")); //1
System.out.println(stack.search("Cart")); //2
System.out.println(stack.search("Home")); //4
```
Why?
![img.png](StackPosition.png)

search() counts from the top, beginning at position 1.

If the element is not found, it returns -1.
```java
System.out.println(stack.search("Wishlist")); // -1
```
Time complexity: O(n).

Interview trap: search() does not return the array index. It returns the one-based position from the top

### How does push() work internally?
```java
public synchronized E push(E item) {
    addElement(item);
    return item;
}
```
The actual implementation delegates to Vector's insertion functionality.

Steps:
1. Check whether the array has available capacity.
2. Resize the array if necessary.
3. Insert the element at the end.
4. Return the inserted element.

Example:
```text
Before push(40):

[10, 20, 30]

After push(40):

[10, 20, 30, 40]
                 ↑
                TOP
```

### How does pop() work internally?
Conceptually:
```java
public synchronized E pop() {
    E obj;
    int len = size();

    obj = peek();
    removeElementAt(len - 1);

    return obj;
}
```
Steps:
1. Check whether the Stack is empty.
2. Read the last element.
3. Remove the last element.
4. Return the removed element.

Example:
```text
Before pop():

[10, 20, 30]
          ↑
         TOP

After pop():

[10, 20]
      ↑
     TOP

Returned value = 30
```
Notice that Stack does not need to shift all remaining elements when popping. It removes the last array element.

#### How does peek() work internally?
It reads the last element without modifying the array.

Conceptually:
```java
public synchronized E peek() {
    int len = size();

    if (len == 0) {
        throw new EmptyStackException();
    }

    return elementAt(len - 1);
}
```
This is why peek() takes O(1) time

### Stack vs Queue
Both Stack and Queue are linear data structures, but their processing order is different.

| Feature | Stack | Queue |
|---|---|---|
| Principle | LIFO | FIFO |
| Full form | Last In, First Out | First In, First Out |
| Insertion | Top | Rear |
| Removal | Top | Front |
| Main insertion method | `push()` | `offer()` / `add()` |
| Main removal method | `pop()` | `poll()` / `remove()` |
| Examine next element | `peek()` | `peek()` |
| Example | Undo history | Order processing |

### Stack vs Deque
This comparison is especially important because Java's legacy Stack is generally not the preferred modern implementation.

| Feature | Stack | Deque |
|---|---|---|
| Type | Concrete class | Interface |
| LIFO support | Yes | Yes |
| FIFO support | Not its intended use | Yes |
| Insert at both ends | Not standard Stack behaviour | Yes |
| Remove at both ends | Not standard Stack behaviour | Yes |
| Main implementation | Vector-based | `ArrayDeque`, `LinkedList` |
| Synchronization | Individual Stack methods are synchronized | Depends on implementation |
| Modern recommendation | Generally avoid for new code | Prefer `ArrayDeque` for ordinary Stack use |


A Deque (Double-Ended Queue) allows insertion and removal at both ends.

This makes it suitable for implementing either:
- A Stack (LIFO).
- A Queue (FIFO).

For stack operations, we can use:
```java
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.pop());  // 30
System.out.println(stack.peek()); // 20
```
Notice that the methods are named push(), pop() and peek() here too.

Deque provides these methods specifically for stack-style operations.

### Implementing Stack using ArrayDeque

#### Why use ArrayDeque?
ArrayDeque is backed by a resizable array and supports efficient operations at both ends.

Advantages:
1. No synchronization overhead from built-in synchronized methods.
2. Efficient insertion and removal at the ends.
3. Generally performs better than legacy Stack for typical stack operations.
4. Supports both Stack and Queue behaviour.
5. It is part of the modern Collections Framework.

#### implementation
```java
import java.util.ArrayDeque;
import java.util.Deque;

public class StackUsingArrayDeque {

    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        // Push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // View top element
        System.out.println(stack.peek());

        // Remove top element
        System.out.println(stack.pop());

        // Check remaining elements
        System.out.println(stack);
    }
}
```
```text
30
30
[20, 10]
```
#### Mapping Stack methods to Deque methods

| Stack Method | Deque Method | Purpose |
|---|---|---|
| `push(e)` | `push(e)` | Insert at the front |
| `pop()` | `pop()` | Remove from the front |
| `peek()` | `peek()` | Examine the front without removing it |
| `empty()` | `isEmpty()` | Check whether the Stack/Deque is empty |
| `search(e)` | No direct equivalent | Search manually if required |

**_Important_**: ArrayDeque does not allow null elements. Legacy Stack, because it inherits from Vector, permits null elements.

### Stack applications in real-world development

#### Balanced parentheses
Consider:
```text
((A + B) * (C - D))
```
We can use a Stack to check whether opening and closing parentheses match correctly.

Main logic:
1. When an opening bracket appears, push it.
2. When a closing bracket appears, check the top.
3. If the top contains its matching opening bracket, pop it.
4. If there is no matching opening bracket, the expression is invalid.
5. At the end, the Stack must be empty.

Example:
```text
Expression: (A + B)

Read '(' → Push
Read 'A' → Ignore
Read '+' → Ignore
Read 'B' → Ignore
Read ')' → Pop '('

Stack is empty → Balanced
```

#### Depth First Search (DFS)
Graph traversal algorithms often use a Stack.

DFS explores one path deeply before backtracking.

example:
```text
A
|
B
| \
C  D
```
DFS can use a Stack to track the next node to explore.

This is useful in:
- Graph traversal.
- Maze solving.
- Dependency exploration.
- Pathfinding algorithms.

#### Recursion and the call stack
When a Java method calls another method, the JVM maintains method invocation information using the thread's JVM stack.

Example:
```java
public static void first() {
    second();
}

public static void second() {
    third();
}

public static void third() {
    System.out.println("Inside third");
}
```
Conceptually:
```text
TOP
 |
 v
third()
second()
first()
main()
```
When third() finishes, its invocation is removed first.

Important distinction: The JVM's method-call stack is not the same thing as java.util.Stack. They both follow stack-like behaviour, but they are different concepts and mechanisms.
