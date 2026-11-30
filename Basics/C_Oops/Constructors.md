## Constructor

Java constructors are special types of methods that are used to initialize an object when it is created. It has the same name as its class and is syntactically similar to a method. However, constructors have no explicit return type.

#### Constructor Syntax and Rules
```java
class ClassName {

    ClassName() {

        // Constructor body

    }

}
```
Example:
```text
class Student {

    Student() {

        System.out.println("Student object created");

    }

}
```

#### Important Rules of Constructors

| Rule | Explanation |
|---|---|
| **Constructor Name** | Must be exactly the same as the class name |
| **Return Type** | Cannot have any return type, not even `void` |
| **Execution** | Invoked during object creation |
| **Access Modifiers** | Can use `public`, `protected`, `private`, or package-private access |
| **Overloading** | A class can have multiple constructors with different parameter lists |
| **Inheritance** | Constructors are not inherited by child classes |
| **Explicit Invocation** | Cannot be called like an ordinary method |
| **Abstract Classes** | Can have constructors |
| **Interfaces** | Cannot have constructors |


### Default Constructor
All classes have constructors, whether we define one or not because Java automatically provides a default constructor. However, once we define our constructor, the default constructor is no longer used.

First, lets understand what happens when we create a class without writing any constructor.

Example
```java
class Student {

    String name;
    int age;

}
```

We can still create an object:
```java
public class Main {

    public static void main(String[] args) {

        Student student = new Student();

    }
}
```

But we haven't written any constructor in the Student class.

How does new Student() work?

Java automatically provides a constructor if we don't declare any constructor ourselves.

This automatically provided constructor is called the default constructor.

Conceptually, Java provides something similar to:
```java
class Student {

    String name;
    int age;

    // Automatically provided by compiler
    Student() {

    }

}
```

The compiler-generated default constructor:
- Has no parameters.
- Has an empty body.
- Has the same accessibility as the class (subject to the class's accessibility).
- Invokes the superclass's no-argument constructor.

### No-Argument Constructor
A no-argument constructor is a constructor that does not accept any parameters.

Example:
```java
class Student {

    String name;
    int age;

    Student() {

        name = "Unknown";
        age = 0;

    }

}
```
**Note**: Remember:

Every default constructor is a no-argument constructor, but every no-argument constructor is not a default constructor.

#### Default Constructor vs No-Argument Constructor

| Default Constructor | No-Argument Constructor |
|---|---|
| Automatically provided by the Java compiler | Can be written by the programmer |
| Provided only when no constructor is declared | Can exist alongside other constructors |
| Has no parameters | Has no parameters |
| Has an empty body (apart from the implicit superclass constructor invocation) | Can contain initialization logic |
| Compiler-generated | Programmer-defined or compiler-generated |


### Parameterized Constructor
A constructor with one or more arguments is called a parameterized constructor.

Most often, we will need a constructor that accepts one or more parameters. Parameters are added to a constructor in the same way that they are added to a method, just declare them inside the parentheses after the constructor's name.

Example:
```java
class Student {

    String name;
    int age;
    String course;

    Student(String studentName, int studentAge, String studentCourse) {

        name = studentName;
        age = studentAge;
        course = studentCourse;

    }

}
```
Object creation:
```java
public class Main {

    public static void main(String[] args) {

        Student student1 = new Student("Bob", 22, "Java");

        Student student2 = new Student("Alice", 24, "Python");

        System.out.println(student1.name); //Bob
        System.out.println(student2.name); //Alice

    }
}
```
The following happens conceptually:
1. Java allocates memory for a new Student object.
2. Instance fields receive their default values.
3. The constructor is executed.
4. Constructor parameters receive the supplied arguments.
5. The constructor assigns those values to the object's fields.
6. The object reference is returned and assigned to student1.


### Understanding this in Constructors
**this** is a reference to the current object.

It helps us refer to the current object's instance members.

Why do we need this?

Consider this example:
```java
class Student {

    String name;
    int age;

    Student(String name, int age) {

        name = name;
        age = age;

    }

}
```
At first glance, this code looks correct.

But there is a problem.

The constructor parameters and instance fields have the same names.

Inside the constructor:
```text
name = name;
```
Both occurrences of name refer to the parameter.

The instance field is not being assigned the intended value.

Correct approach using **this**
```java
class Student {

    String name;
    int age;

    Student(String name, int age) {

        this.name = name;
        this.age = age;

    }

}
```
| Expression | Meaning |
|---|---|
| `this.name` | Instance field of the current object |
| `name` | Constructor parameter |
| `this.age` | Instance field of the current object |
| `age` | Constructor parameter |

### Constructor Overloading
Constructor overloading means defining multiple constructors in the same class with different parameter lists.

Why do we need this?

Imagine that we want to create Student objects in different ways:
- Sometimes we know only the student's name.
- Sometimes we know the student's name and age.
- Sometimes we know the student's name, age, and course.

Instead of creating separate classes, we can define multiple constructors in the same class.

Example:
```java
class Student {

    String name;
    int age;
    String course;

    // Constructor 1: No arguments
    Student() {

        name = "Unknown";
        age = 0;
        course = "Not Assigned";

    }

    // Constructor 2: One parameter
    Student(String name) {

        this.name = name;

    }

    // Constructor 3: Two parameters
    Student(String name, int age) {

        this.name = name;
        this.age = age;

    }

    // Constructor 4: Three parameters
    Student(String name, int age, String course) {

        this.name = name;
        this.age = age;
        this.course = course;

    }

}
```
Creating objects using overloaded constructors:
```java
public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Alice");

        Student s3 = new Student("Bob", 24);

        Student s4 = new Student("Eve", 23, "Java");

    }
}
```
Each constructor initializes the object differently.
```text
OBJECT 1

new Student()
Constructor 1
No arguments
```
```text
OBJECT 2

new Student("Alice")
Constructor 2
One String argument
```
```text
OBJECT 3

new Student("Bob", 24)
Constructor 3
String and int arguments
```
```text
OBJECT 4

new Student("Eve", 23, "Java")
Constructor 4
String, int, and String arguments
```

#### Constructors can be overloaded by changing:
- Number of parameters
- Data types of parameters
- Order of parameter types

#### Constructor Chaining
Constructor chaining means calling one constructor from another constructor.

**Why is this useful?**

Imagine that we have four overloaded constructors.

Each constructor may contain some common initialization logic.

If we repeat that logic in every constructor, our code becomes unnecessarily repetitive.

Instead, one constructor can call another constructor.

This is called constructor chaining.

There are two ways to achieve constructor chaining:
1. Using this().
2. Using super().

#### Constructor chaining using this()
**this()** is used to call another constructor of the same class

Example:
```java
class Student {

    String name;
    int age;
    String course;

    // Constructor 1
    Student() {

        this("Unknown");

    }

    // Constructor 2
    Student(String name) {

        this(name, 0);

    }

    // Constructor 3
    Student(String name, int age) {

        this(name, age, "Not Assigned");

    }

    // Constructor 4
    Student(String name, int age, String course) {

        this.name = name;
        this.age = age;
        this.course = course;

    }

}
```
Suppose we create an object:
`Student student = new Student();`

Execution happens as follows:
![img.png](ConstructorFlow.png)
Notice that all initialization is ultimately handled by the last constructor.

This avoids repeating initialization code.
Important rules of this()
1. It calls another constructor of the same class.
2. It must be the first statement in the constructor.
3. It cannot be used inside a static context.
4. It cannot directly or indirectly create a circular constructor chain.
5. A constructor cannot call itself directly.

#### Constructor chaining using super()
**super()** is used to call the constructor of the immediate parent class.

We need to understand inheritance first at a basic level.

Suppose we have:
- Parent class: Person
- Child class: Student

A Student is a Person, so Student can inherit properties and methods from Person.

Example:
```java
class Person {

    String name;

    Person(String name) {

        this.name = name;

    }

}

class Student extends Person {

    int age;

    Student(String name, int age) {

        super(name);

        this.age = age;

    }

}
```
Object creation: `Student student = new Student("Bob", 22);`

Important rules of super()
1. It calls the immediate parent class constructor.
2. It must be the first statement in the constructor.
3. It cannot be used in a static context.
4. Constructors are not inherited by child classes.
5. If we don't explicitly write super() or this() in a constructor, Java inserts an implicit super() where permitted.

**Note**: Important: Both this() and super() cannot be explicitly called inside the same constructor because both require the first position.

However, constructor chaining can happen across multiple classes.

For example:
```java
class Person {

    Person() {
        System.out.println("Person constructor");
    }

}

class Student extends Person {

    Student() {
        this("Yaashi");
        System.out.println("Student no-arg constructor");
    }

    Student(String name) {
        super();
        System.out.println("Student she will argue constructor");
    }

}
```
Execution: `Student student = new Student();`

O/p:
```text
Person constructor
Student she will argue constructor
Student no-arg constructor
```
Why?
1. Student() calls this("Yaashi").
2. Student(String name) calls super().
3. Person() executes.
4. Control returns to Student(String name).
5. Control returns to Student().

This demonstrates that this() and super() can participate in the same overall constructor chain, even though they cannot both be explicitly written in one constructor.
