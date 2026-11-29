# Variables:

A variable is a named storage location used to hold a value that a program can use and potentially change during execution.

In simple words, a variable is like a container in which we store information.

Example: double salary = 100000.75;

- double is the data type
- salary is the variable name 
- 100000.75 is the value 
- = is the assignment operator 

## Declaration vs Initialization vs Assignment

| Concept | Meaning | Example |
|---|---|---|
| **Declaration** | Creating a variable by specifying its data type and name | `int age;` |
| **Initialization** | Giving a variable its first value | `age = 25;` |
| **Assignment** | Giving or updating a value in an already declared variable | `age = 26;` |

```java
public class Main {

    public static void main(String[] args) {
        double salary;           // Declaration
        salary = 100000.75;      // Initialization
        System.out.println(salary);
        salary = 150000.75;      // Reassignment
        System.out.println(salary);
    }
}
```
O/p:
```text
100000.75
150000.75
```

#### Variable Naming Conventions and Rules

When creating variables, we cannot choose names randomly. Java follows certain naming rules that make code readable and maintainable

Rules for Naming Variables

| Rule | Explanation | Example |
|---|---|---|
| **Cannot start with a digit** | The first character cannot be a number | `1age` ❌ |
| **Can start with a letter** | Alphabetic characters (A–Z, a–z) are allowed | `age` ✓ |
| **Can start with `_` or `$`** | Underscore and dollar sign are allowed, but generally discouraged | `_age` ✓ |
| **Cannot contain spaces** | Variable names must be continuous | `employee name` ❌ |
| **Can contain numbers** | Numbers are allowed after the first character | `employee1` ✓ |
| **Case-sensitive** | Uppercase and lowercase letters are treated differently | `age` ≠ `Age` |
| **Cannot use keywords** | Reserved Java keywords cannot be used as variable names | `int class` ❌ |

Java follows camelCase for varibles names

Examples:
```text
int age;
String employeeName;
double monthlySalary;
int totalEmployeeCount;
boolean isAccountActive;
```
Prefer meaningful names so that another developer can understand what the variable represents

Important naming conventions
- Variables: camelCase → employeeName
- Classes: PascalCase → EmployeeDetails
- Constants: UPPER_SNAKE_CASE → MAX_RETRY_COUNT
- Methods: camelCase → calculateSalary()

### Types of Variables in Java

Java variables are commonly classified into three categories based on where they are declared:
1. Local variables
2. Instance variables
3. Static variables


1. Local variables

A local variable is a variable declared inside a method, constructor, or block of code.

It can be accessed only within the scope in which it is declared.

Example:
```java
public class Employee {
    void calculateSalary() {
        int basicSalary = 30000;
        int bonus = 5000;
        int totalSalary = basicSalary + bonus;
        System.out.println(totalSalary);
    }
}
```
Here:
- basicSalary is a local variable.
- bonus is a local variable.
- totalSalary is a local variable.

Why?

Because all three variables are declared inside the calculateSalary() method

Important characteristics of local variables
1. Declared inside methods, constructors or blocks.
2. Accessible only within their declared scope.
3. Must be initialized before use.
4. They do not receive automatic default values.
5. They exist while their declaring execution context is active.
6. They are not automatically stored as separate objects in heap memory


2. Instance Variables

An instance variable is a variable declared inside a class but outside any method, constructor, or block, without using the static keyword.

It belongs to an individual object of the class.

Example:
```java
class Employee {

    // Instance variables
    int employeeId;
    String employeeName;
    double salary;

}
```
Here, employeeId, employeeName, and salary are instance variables.

How do instance variables work?

Let's create two employee objects.
```java
public class Main {

    public static void main(String[] args) {

        Employee emp1 = new Employee();

        emp1.employeeId = 101;
        emp1.employeeName = "Rahul";
        emp1.salary = 50000;

        Employee emp2 = new Employee();

        emp2.employeeId = 102;
        emp2.employeeName = "Saurav";
        emp2.salary = 60000;

        System.out.println(emp1.employeeId);
        System.out.println(emp2.employeeId);

    }
}
```
O/p:
```text
101
102
```
Important characteristics of instance variables
1. Declared inside a class but outside methods, constructors and blocks.
2. Do not use the static keyword.
3. Each object has its own instance variables.
4. Receive default values if not explicitly initialized.
5. Can be accessed through an object, subject to access control.
6. Their lifetime is associated with the object's existence and reachability; they become eligible for garbage collection when the object is no longer reachable.

Default Values of Instance Variables

If we declare instance variables without assigning values, Java automatically provides default values.

| Data Type | Default Value |
|---|---|
| byte | `0` |
| short | `0` |
| int | `0` |
| long | `0L` |
| float | `0.0f` |
| double | `0.0d` |
| char | `'\u0000'` |
| boolean | `false` |
| Reference types | `null` |
Example:
```java
class Employee {

    int age;
    String name;
    boolean isActive;
    void display() {
        System.out.println(age);
        System.out.println(name);
        System.out.println(isActive);
    }
}
```
O/p:
```text
0
null
false
```

3. Static variables

A static variable is a variable declared inside a class using the static keyword.

It belongs to the class rather than individual objects.

There is one shared class variable for that class (per class loader).

Example:
```java
class Employee {

    int employeeId;

    String employeeName;

    // Static variable
    static String companyName = "Mastan IT solutions";

}
```
Here:
- employeeId is an instance variable.
- employeeName is an instance variable.
- companyName is a static variable.
![img.png](SharedStaticVariable.png)

How do static variables work?

With help of new Object of Employee
```text
Employee emp1 = new Employee();
System.out.println(Employee.companyName);
```

Important characteristics of static variables
1. Declared inside a class using the static keyword.
2. Belong to the class rather than individual objects.
3. Shared among instances of that class belonging to the same class loader.
4. Can be accessed using the class name.
5. Receive default values if not explicitly initialized.
6. Exist while their defining class remains loaded.
7. Commonly used for shared data and class-level information.


### One program to understand all three
```java
class Employee {

    // Instance variable
    int employeeId;
    // Static variable
    static String companyName = "Mastan IT solutions";

    void display() {
        // Local variable
        int bonus = 5000;
        System.out.println(employeeId);
        System.out.println(companyName);
        System.out.println(bonus);
    }
}
```
Here:
- employeeId → Instance variable.
- companyName → Static variable.
- bonus → Local variable.

### Scope and Lifetime of Variables

Scope answers: Where can I use this variable?

Types of scope
1. Local / Method Scope: A variable declared inside a method is accessible within that method.
2. Block Scope: A block is a section of code enclosed within curly braces { }
3. Class Scope: They can be accessed throughout the applicable class context, subject to access modifiers and static/instance restrictions.

Lifetime answers: How long does this variable exist?

Let's understand using our three variable types.

1. Local variable lifetime

A local variable's lifetime is associated with the execution of its declaring method or block.

When the method finishes, its local execution context ends.

2. Instance variable lifetime

An instance variable is associated with an object

When the object is created, it gets its own instance variables.

Those variables remain part of that object's state while the object exists.

When the object becomes unreachable, it becomes eligible for garbage collection.

Important: Garbage collection does not necessarily happen immediately.

3. Static variable lifetime

A static variable is associated with the class.

It is initialized when the class is initialized and remains available while its defining class loader keeps the class loaded.

It is not created separately for every object.


# Constants in Java
- A constant is a value that should remain unchanged throughout the relevant part of a program.
- Java does not have a separate constant keyword. We generally use final to create variables that cannot be reassigned.

The final keyword is used to restrict modification.

It can be applied to:
1. Variables
2. Methods
3. Classes

For now, let's focus on final variables.

Final variables
- Once a final variable has been assigned a value, we cannot assign another value to it

Example-1: Declaration and initialization together
```java
public class Main {

    public static void main(String[] args) {

        final int MAX_PERCENTAGE = 1000;

        System.out.println(MAX_PERCENTAGE);

        // MAX_PERCENTAGE = 105; // Compilation error
    }
}
```
Example-2: Declaration first, initialization later

Java also allows us to declare a final variable first and initialize it later.
```java
public class Main {

    public static void main(String[] args) {

        final int MAX_PERCENTAGE;
        MAX_PERCENTAGE = 100;
        System.out.println(MAX_PERCENTAGE);
        // MAX_PERCENTAGE = 105; // Compilation error
    }
}
```
However, we must initialize it before using it, and we cannot initialize it more than once.

### The static final keyword
static final combines two concepts:

| Keyword | Meaning |
|---|---|
| `static` | Belongs to the class and is shared by its instances |
| `final` | Cannot be reassigned after initialization |
| `static final` | A shared class-level variable that cannot be reassigned |

We can access it using the class name:
```java
public class Main {
    public static void main(String[] args) {
        System.out.println(Company.COMPANY_NAME);
    }
}
```
We don't need to create an object of Company to access COMPANY_NAME.

### Final variables vs immutable objects
The difference is:
- Final variable: You cannot assign a different value or reference to that variable after initialization.
- Immutable object(String): You cannot change the object's internal state after it has been created.

Example for Immutable object:

Case 1: Normal variable with a mutable object
```java
StringBuilder name = new StringBuilder("Test1");
name.append(" Sample"); // Allowed
name = new StringBuilder("Test2"); // Allowed
```

Case 2: Final variable with a mutable object
```java
final StringBuilder name = new StringBuilder("Test1");
name.append(" Sample"); // Allowed
name = new StringBuilder("Test2"); // Error
```

Case 3: Normal variable with an immutable object
```java
String name = "Test1";
name.concat(" Sample"); // Creates a new String
name = "Test2"; // Allowed
```

Case 4: Final variable with an immutable object
```java
final String name = "Test1";
name.concat(" Sample"); // Creates a new String, original unchanged
name = "Test2"; // Error
```

## Complete Comparison Table: Final Variable vs Immutable Object

| Feature | Final Variable | Immutable Object |
|---|---|---|
| **What does it restrict?** | Reassignment of the variable | Modification of the object's state |
| **Can the reference change?** | No | Depends on whether the reference is final |
| **Can the object change?** | Yes, if the object is mutable | No |
| **Applies to** | Variable/reference | Object |
| **Example** | `final StringBuilder sb` | `String` |
| **Java keyword** | `final` | No specific keyword |


