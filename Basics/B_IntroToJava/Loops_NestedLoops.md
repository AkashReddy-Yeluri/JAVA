## Loop:

Loops in programming are used to execute a block of code repeatedly until a specified condition is met. They help reduce code duplication and make programs more efficient and readable. In Java, loops are essential for handling repetitive tasks.

A loop generally has four important parts:
1. Initialization – establishes the starting value.
2. Condition – determines whether the loop should execute.
3. Execution – runs the statements inside the loop.
4. Update – changes the loop variable so that the loop can eventually terminate.

![img.png](LoopFlowChart.png)

#### Types of Loops in Java
Java provides three primary looping statements:
1. for loop
2. while loop
3. do-while loop

There is also an enhanced for loop, commonly called the for-each loop.
![img.png](LoopClassification.png)

#### 1. For Loop
The for loop is generally used when you know how many times you want to execute a block of code.

Syntax:
```text
for (initialization; condition; update) {
        // Statements to execute
}
```   
How does a for loop execute?

Consider:
```text
for (int i = 1; i <= 3; i++) {
    System.out.println(i);
}
```
Execution order:
1. int i = 1 – initialization happens once.
2. i <= 3 – condition is checked.
3. If true, execute the loop body.
4. i++ – update the variable.
5. Check the condition again.
6. Repeat until the condition becomes false.

#### Multiple initialization and update expressions
Java allows multiple variables in a for loop.
```text
for (int i = 1, j = 10; i <= 5; i++, j--) {
    System.out.println("i = " + i + ", j = " + j);
}
```
O/p:
```text
i = 1, j = 10
i = 2, j = 9
i = 3, j = 8
i = 4, j = 7
i = 5, j = 6
```

#### 2. While Loop
The while loop is generally used when the number of iterations is not known in advance and execution depends on a condition

Syntax:
```text
initialization;

while (condition) {
    // Statements

    update;
}
```
Example:
```java
public class WhileLoopExample {
    public static void main(String[] args) {

        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }
    }
}
```
How does a while loop work?
1. Initialize i = 1.
2. Check i <= 5.
3. If true, execute the loop body.
4. Increment i.
5. Check the condition again.
6. Exit when the condition becomes false.

Important: The while loop may execute zero times

Example:
```text
int i = 10;

while (i <= 5) {
    System.out.println(i);
    i++;
}
```
Nothing is printed because the condition is false before the first iteration.

#### 3. Do-While Loop
The do-while loop executes the loop body first and checks the condition afterward.

This means the loop body executes at least once, even if the condition is false initially.

Syntax:
```text
initialization;

do {
    // Statements

    update;
} while (condition);
```
Example:
```java
public class DoWhileExample {
    public static void main(String[] args) {

        int i = 1;

        do {
            System.out.println(i);
            i++;
        } while (i <= 5);
    }
}
```
Real time example:
```java
public class Main {
    public static void main(String[] args) {

        int battery = 2;

        do {
            System.out.println("Warning: Your battery is low!");
        } while (battery > 10);

    }
}
```
Warning: Your battery is low!


#### Enhanced For Loop (For-Each Loop)

The enhanced for loop is used to iterate through elements of an array or an object implementing Iterable, such as an ArrayList.

It is particularly useful when we want to read every element without manually managing an index.

Syntax:
```text
for (dataType variable : collection) {
    // Use variable
}
```

Example:
```java
public class EnhancedForExample {
    public static void main(String[] args) {

        int[] prices = {100, 200, 300, 400, 500};

        for (int price : prices) {
            System.out.println(price);
        }
    }
}
```
How does it work?
- Java takes the first element from the array.
- Assigns it to price.
- Executes the loop body.
- Moves to the next element.
- Repeats until all elements are processed.

### Traditional for vs Enhanced for

| Feature | Traditional `for` | Enhanced `for` |
|---|---|---|
| **Syntax** | Uses initialization, condition and update | Uses a variable and an array or collection |
| **Index access** | Directly available | No direct index |
| **Iteration control** | More control over iteration | Less control over iteration |
| **Best use** | When an index is needed | When processing every element |
| **Can iterate arrays?** | Yes | Yes |
| **Can iterate ArrayList?** | Yes | Yes |

**Note**: An enhanced for loop is not suitable when you need to modify the collection structure while iterating. That can cause a ConcurrentModificationException with many standard collection iterators.

### Nested Loops in Java
nested loop means placing one loop inside another loop.

For example:
- A for loop inside another for loop.
- A while loop inside a for loop.
- A for loop inside a while loop.

Syntax:
```text
for (initialization; condition; update) {

    for (initialization; condition; update) {
        // Inner loop statements
    }

}
```
There are two loops:
- Outer loop – controls the number of times the inner loop runs.
- Inner loop – executes completely for every iteration of the outer loop.

How does nested loop execution work?

Let's understand it carefully.
```text
for (int i = 1; i <= 3; i++) {

    for (int j = 1; j <= 2; j++) {
        System.out.println(i + " " + j);
    }
}
```
The outer loop starts with i = 1.

The inner loop starts with j = 1 and executes until j = 2.

Only after the inner loop finishes does the outer loop increment i.

Then the inner loop starts again from its initialization.

**Note**: For a nested loop, if the outer loop runs m times and the inner loop runs n times per outer iteration, the inner body executes m × n times.

### Loop Control Statements
Loop control statements change the normal execution of a loop.

Java provides three important control statements:
1. break
2. continue
3. return (exits the current method, not just the loop)


1. Break Statement

The break statement immediately terminates the nearest enclosing loop.

Example:
```text
for (int i = 1; i <= 10; i++) {

    if (i == 5) {
        break;
    }

    System.out.println(i);
}
```
O/p:
```text
1
2
3
4
```
When i becomes 5, the break statement terminates the loop.

2. Continue Statement

The continue statement skips the remaining statements in the current iteration and moves to the next iteration.

Example:
```text
for (int i = 1; i <= 5; i++) {

    if (i == 3) {
        continue;
    }

    System.out.println(i);
}
```
O/p
```text
1
2
4
5
```
When i becomes 3, the print statement is skipped for that iteration.

3. Return Statement

return terminates the current method immediately.

Example:
```java
public static void printNumbers() {

    for (int i = 1; i <= 5; i++) {

        if (i == 3) {
            return;
        }

        System.out.println(i);
    }

    System.out.println("Loop completed");
}
```
O/p: when printNumbers() is called
```text
1
2
```
Unlike break, return exits the entire method. Therefore, "Loop completed" is not printed

### Time Complexity of Loops

Time complexity describes how the number of operations grows as the input size increases.

#### Single loop: O(n)
```text 
for (int i = 0; i < n; i++) {
System.out.println(i);
}
```

If n = 10, the loop executes 10 times.

If n = 100, it executes 100 times.

Time complexity: O(n).

#### Nested loops: O(n²)
```text
for (int i = 0; i < n; i++) {

    for (int j = 0; j < n; j++) {
        System.out.println(i + " " + j);
    }
}
```
The inner loop executes n times for each of the n outer iterations.

n x n = n²

Time complexity: O(n²).

#### Two loops one after another: O(n)
```text
for (int i = 0; i < n; i++) {
    System.out.println(i);
}

for (int j = 0; j < n; j++) {
    System.out.println(j);
}
```
Total operations:

n + n = 2n

In Big-O notation, constants are ignored.

Time complexity: O(n).

#### Loop that doubles its variable each time: O(log n)
```text
int n = 100;

for (int i = 1; i < n; i = i * 2) {
       System.out.println(i);
}
```
Initially, i = 1

Each iteration, i is multiplied by 2.

The loop stops when i becomes greater than or equal to n.

Time complexity: O(log n)

**Note:**
- i++ → O(n)
- i = i * 2 → O(log n)
- i = i * 3 → O(log n)
- i = i * 5 → O(log n)
