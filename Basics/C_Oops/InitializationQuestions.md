Q: Can We Use a Static Block to Initialize Final Static Variables?

Answer:

Yes. A static final variable can be initialized inside a static block if it is not initialized at its declaration
```java
class ApplicationConfig {

    static final String ENVIRONMENT;

    static {

        ENVIRONMENT = "PRODUCTION";
    }
}
```
This is useful when the value requires some initialization logic rather than a simple constant expression.

Interview point: A static final blank variable must be assigned exactly once during class initialization.

Q: What will be the O/p?
```java
class Server {

    static {
        System.out.println("Static block");
    }

    {
        System.out.println("Instance block");
    }

    Server() {
        System.out.println("Constructor");
    }
}

public class Main {

    public static void main(String[] args) {

        Server s1 = new Server();
        Server s2 = new Server();
    }
}
```
Answer:
```text
Static block
Instance block
Constructor
Instance block
Constructor
```
Explanation: Static block executes once, whereas instance block and constructor execute for every object.

Q: What will be the output?
```java
class Application {

    static int count = 10;

    static {
        count = 20;
    }

    static {
        count = 30;
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println(Application.count);
    }
}
```
Answer: 30

Explanation: Static field initialization and static blocks execute in source-code order. The final assignment is 30.

Q. What will be the output?
```java
class Employee {

    int salary = 50000;

    {
        salary = 60000;
    }

    Employee() {
        salary = 70000;
    }
}

public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();

        System.out.println(emp.salary);
    }
}
```
Answer: 70000

Explanation:
1. Field initialization assigns 50000.
2. Instance block changes it to 60000.
3. Constructor changes it to 70000.

Q. What happens if an instance initialization block appears after the constructor?
```java
class Employee {

    Employee() {
        System.out.println("Constructor");
    }

    {
        System.out.println("Instance block");
    }
}
```
O/p:
```text
Instance block
Constructor
```
Explanation: Instance initialization blocks execute before the constructor body regardless of whether they appear before or after the constructor declaration.

Q. Can a static block access an instance available?
```java
class Employee {

    String name = "Bob";

    static {

        // System.out.println(name);
    }
}
```
Answer: No, not directly.

An instance variable belongs to an object, but a static block executes in the context of class initialization, without an automatically available object.

Q. What happens if a static block throws an exception?

Answer:

If a static initialization block throws an unchecked exception, class initialization fails. The JVM generally reports an ExceptionInInitializerError for the first failure, and subsequent attempts to use that class may result in NoClassDefFoundError.

This can cause serious application startup problems.

Q. What happens if a constructor calls another constructor using this()? Will instance blocks execute twice?

Answer: No. Instance field initializers and instance initialization blocks execute once for the object, not once for every constructor in the chain.

Q.What is the difference between class loading and class initialization?

Answer:
- Loading: The JVM finds the class definition and creates its runtime representation.
- Linking: Includes verification, preparation, and resolution.
- Initialization: Static field initializers and static blocks execute.

These are different stages of the JVM class lifecycle.

Q. What is the initialization problem when calling an overridable method from a constructor?

Answer:

Calling an overridable method from a constructor can execute a child-class method before the child class's instance fields and initialization blocks have completed

Example:
```java
class Device {

    Device() {
        displayDetails();
    }

    void displayDetails() {
        System.out.println("Device");
    }
}

class Laptop extends Device {

    String brand = "Dell";

    @Override
    void displayDetails() {
        System.out.println(brand);
    }
}

public class Main {

    public static void main(String[] args) {

        Laptop laptop = new Laptop();
    }
}
```
Output:null

Why?
1. Memory is allocated and brand initially receives its default value, null.
2. Parent constructor executes.
3. Parent constructor invokes the overridden child method.
4. Child field initializer has not executed yet.
5. Therefore, brand is still null.

After the parent constructor finishes, child field initialization happens and assigns "Dell".

Interview point: Avoid calling overridable methods from constructors because child-class state might not be initialized yet.

Q. Will a static block execute if we only declare a reference variable?
```java
class Employee {

    static {
        System.out.println("Static block");
    }
}

public class Main {

    public static void main(String[] args) {

        Employee emp;
    }
}
```
Answer: No.

Declaring a reference variable does not initialize the Employee class.

Q. Will accessing a compile-time constant trigger static initialization?
```java
class Application {

    static {
        System.out.println("Static block");
    }

    static final int VERSION = 10;
}

public class Main {

    public static void main(String[] args) {

        System.out.println(Application.VERSION);
    }
}
```
Output:10

The static block does not execute.

Why? 

**VERSION** is a compile-time constant variable. Its value can be inlined into the accessing class, so accessing it does not trigger initialization of Application.


