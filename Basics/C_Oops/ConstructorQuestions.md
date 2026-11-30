Q.1: Constructor vs Method

Answer:

| Constructor | Method |
|---|---|
| Initializes objects | Performs operations |
| Name must match the class name | Can have any valid method name |
| Has no return type, not even `void` | Must declare a return type, including `void` |
| Invoked during object creation | Called explicitly or through other code |
| Cannot be inherited | Can be inherited (subject to access and other rules) |
| Can be overloaded | Can be overloaded and overridden, depending on method type |
Example:
```java
class Student {

    // Constructor
    Student() {
        System.out.println("Constructor executed");
    }

    // Method
    void study() {
        System.out.println("Student is studying");
    }

}
```
Usage:
```text
Student student = new Student(); //Constructor executed

student.study(); //Student is studying
```
The constructor executes when the object is created. The method executes when we explicitly call it.

Q.2: When does Java provide a default constructor?

Answer: Java provides a default constructor only when we do not declare any constructor in the class.

Q.3: Difference b/w this() and super()

Answer:

| `this()` | `super()` |
|---|---|
| Calls another constructor in the same class | Calls a constructor of the immediate parent class |
| Used for constructor chaining within the same class | Used for constructor chaining across inheritance |
| Helps avoid duplicate initialization code | Helps initialize the parent-class portion of an object |
| Must be the first constructor invocation | Must be the first constructor invocation |
| Cannot be used together with `super()` in the same constructor | Cannot be used together with `this()` in the same constructor |

Q.4: Can constructors be private?

Answer: Yes.

A constructor can have a private access modifier.

Example:
```java
class DatabaseConnection {

    private DatabaseConnection() {

        System.out.println("Connection object created");

    }
}
```
Now we cannot create an object from another class using:
`DatabaseConnection db = new DatabaseConnection();`

This produces a compilation error because the constructor is private.

Q.5: Why would we make a constructor private?

Answer:
- One common reason is to prevent external classes from directly creating objects.
- This concept is used in the Singleton design pattern and utility classes.

Q.6: Can constructors be inherited?

Answer: No.

Constructors are not inherited by child classes.

However, a child constructor can invoke a parent constructor using **super()**.

Q.7: Can constructors be final?
Answer: No.

Constructors cannot be declared final.

The final keyword is used with fields, methods, and classes, but not constructors.

Q.8: Constructor Overloading vs Constructor Chaining

Answer:

| Constructor Overloading | Constructor Chaining |
|---|---|
| Defining multiple constructors in one class | Calling one constructor from another |
| Constructors have different parameter lists | Uses `this()` or `super()` |
| Provides different ways to create objects | Reuses constructor initialization logic |
| Selected based on supplied arguments | Controls constructor execution flow |

Q.9: Can a constructor call another constructor multiple times?

Answer:A constructor can contain only one explicit constructor invocation, either this() or super().

Q.10: What happens?
```java
class Student {

    Student(String name) {

        System.out.println(name);

    }

}

public class Main {

    public static void main(String[] args) {

        Student s = new Student();

        Student s2 = new Student("Yaashi");

    }

}
```

Answer: Compilation error

Explanation:

The class has no no-argument constructor. Java does not generate one because a parameterized constructor was declared by developer.
