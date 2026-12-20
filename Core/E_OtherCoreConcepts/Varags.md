## Varags
Varags stands for Variable Arguments

It is a feature in Java that allows a method to accept a multiple number of arguments of the same type.

In simple terms:

Normally, when defining a method, we specify how many parameters it accepts.

But sometimes we don't know in advance how many arguments the caller will pass.

Varargs solves this problem.

Example: Without Varargs

Suppose we want to create a method to calculate the sum of numbers
```java
public class Main {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        System.out.println(add(10, 20)); //30

    }
}
```
But what if we want to add three numbers?

We need another method:
```java
public static int add(int a, int b, int c) {
    return a + b + c;
}
```
What if we want to add five numbers?

We need another method again.

This becomes inconvenient.

Example: With Varargs
```java
public class Main {

    public static int add(int... numbers) {

        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static void main(String[] args) {

        System.out.println(add(10, 20)); //30

        System.out.println(add(10, 20, 30)); //60

        System.out.println(add(10, 20, 30, 40, 50)); //150

    }
}
```
Notice that we called the same method with different numbers of arguments.

That's the main purpose of Varargs.

### Varargs Syntax
The syntax is:

```java
returnType methodName(dataType... variableName) {

    // Method body

}
```

Example:
```java
public static void display(int... numbers) {

    // Method body

}
```
Here:
- int represents the argument type.
- ... indicates Varargs.
- numbers is the parameter name.

**_Important_**: The three dots **(...)** are called the ellipsis.

Another example
```java
public static void printNames(String... names) {

    for (String name : names) {
        System.out.println(name);
    }

}
```

Calling the method:
```java
printNames("Alice");

printNames("Alice", "Bob");

printNames("Alice", "Bob", "Charlie");
```

### How Varargs work internally
Consider:
```java
public static void display(int... numbers) {

    for (int number : numbers) {
        System.out.println(number);
    }

}
```
When we call:
```java
display(10, 20, 30);
```
Java internally treats the arguments as an array.

Conceptually, the compiler converts the call into:
```java
display(new int[]{10, 20, 30});
```
In other words:

Varargs are implemented using arrays.

Let's visualize this.
![img.png](VaragsExample.png)


**Then Can we access Varargs like an array?**

Yes!
```java
public static void display(int... numbers) {

    System.out.println(numbers.length);

    System.out.println(numbers[0]);

    System.out.println(numbers[1]);

}
```
Calling:
```java
display(10, 20, 30);
```
O/p:
```text
3
10
20
```
We can use:
- length
- Array indexing
- Enhanced for loop
- Traditional for loop
  
Because Varargs are arrays internally.

### Varargs versus Arrays
Both can accept multiple values, but there is a difference in how we call the method.

`Using an array`
```java
public static void display(int[] numbers) {

    for (int number : numbers) {
        System.out.println(number);
    }

}
```
Calling:

```java
display(new int[]{10, 20, 30});
```
We must pass an array.

Using Varargs
```java
public static void display(int... numbers) {

    for (int number : numbers) {
        System.out.println(number);
    }

}
```
Calling:
```java
display(10, 20, 30);
```
We can pass individual arguments directly.


### Comparison
| Feature | Array Parameter | Varargs |
|---|---|---|
| Syntax | `int[]` | `int...` |
| Accept individual values directly | No | Yes |
| Accept an array | Yes | Yes |
| Internally represented as | Array | Array |
| Can accept zero arguments | Yes, by passing an empty array | Yes |
| Can accept variable argument count | Not directly | Yes |

**Important**: A Varargs parameter is essentially an array parameter with convenient calling syntax.

### Rules and restrictions of Varargs

`Rule 1: A method can have only one Varargs parameter`

Valid:
```java
public static void display(int... numbers) {

}
```

Invalid:
```java
public static void display(int... numbers, String... names) {

}
```
Why?

Because Java cannot determine how to divide the supplied arguments between two variable-length parameters.

`Rule 2: Varargs must be the last parameter`

Valid:
```java
public static void display(String name, int... numbers) {

}
```
Calling:

```java
display("Alice", 10, 20, 30);
```

Invalid:
```java
public static void display(int... numbers, String name) {

}
```
Why?

Because Java needs to know where the Varargs arguments begin and end.

`Rule 3: Varargs can accept zero arguments`

Example:
```java
public static void display(int... numbers) {

    System.out.println(numbers.length);

}
```
Calling:
```java
display(); //0
```
Java supplies an empty array.

`Rule 4: Varargs can accept an existing array`

Valid
```java
int[] numbers = {10, 20, 30};

display(numbers);
```

`Rule 5: Varargs and arrays cannot be overloaded together based on their parameter syntax`

Consider:
```java
public static void display(int[] numbers) {

}

public static void display(int... numbers) {

}
```
Compilation error

Why?

Because both declarations have the same method signature after Varargs is treated as an array.

The compiler sees both as:
```java
display(int[] numbers)
```

### Varargs with other parameters
Suppose we want to print an employee's name along with their project IDs.

We know the employee name is always one value, but the number of project IDs can vary
```java
public class Main {

    public static void displayEmployee(String employeeName, int... projectIds) {

        System.out.println("Employee: " + employeeName);

        System.out.println("Projects:");

        for (int projectId : projectIds) {
            System.out.println(projectId);
        }
    }

    public static void main(String[] args) {

        displayEmployee("Alice", 101, 102, 103);

        displayEmployee("Bob", 201, 202);

    }
}
```
Output:
```text
Employee: Alice
Projects:
101
102
103

Employee: Bob
Projects:
201
202
```
Notice that the fixed parameter comes before the Varargs parameter.

### Varargs with Method Overloading
Java allows method overloading with Varargs.

However, method selection follows Java's overload resolution rules.

Let's understand with examples.

Example 1: Fixed parameter versus Varargs
```java
public class Main {

    public static void display(int number) {

        System.out.println("Fixed parameter");

    }

    public static void display(int... numbers) {

        System.out.println("Varargs parameter");

    }

    public static void main(String[] args) {

        display(10);

    }
}
```
O/p: `Fixed parameter`

Why?

Both methods can accept one integer.

But Java prefers the fixed-parameter method because it is more specific for this invocation.

Example 2: Calling with multiple arguments
```java
public static void display(int number) {

    System.out.println("Fixed parameter");

}

public static void display(int... numbers) {

    System.out.println("Varargs parameter");

}
```
Calling:
```java
display(10, 20, 30);
```
O/p: `Varargs parameter`

Why?

The fixed-parameter method accepts only one argument.

The Varargs method can accept multiple arguments.

Example 3: Overloading with different Varargs types
```java
public class Main {

    public static void display(int... numbers) {

        System.out.println("Integer Varargs");

    }

    public static void display(String... names) {

        System.out.println("String Varargs");

    }

    public static void main(String[] args) {

        display(10, 20);

        display("Alice", "Bob");

    }
}
```
Output:
```text
Integer Varargs
String Varargs
```
This works because the argument types determine the matching method.

But be careful with this: `display();`

Compilation error: Ambiguous method call

Why?

Both methods can accept zero arguments.

Java cannot determine whether the call is intended for the integer Varargs method or the String Varargs method.

### Varargs and Ambiguity
```java
public class Main {

    public static void display(int... numbers) {

        System.out.println("Integer Varargs");

    }

    public static void display(double... numbers) {

        System.out.println("Double Varargs");

    }

    public static void main(String[] args) {

        display(10, 20);

    }
}
```
Which method executes?

Output: `Integer Varags`

Why?

The arguments are integers, so the integer Varargs method is more appropriate.

But: `display();`

Results in ambiguity because both methods can accept zero arguments.

Interview takeaway: Varargs overloading can lead to ambiguous method calls, especially when multiple Varargs overloads are applicable

### Varargs with null
This is another interesting interview trap.
```java
public class Main {

    public static void display(String... names) {

        System.out.println(names == null);

    }

    public static void main(String[] args) {

        display((String[]) null);

    }
}
```
Output:
```text
true
```
Why?

Here we explicitly pass a null array reference.

