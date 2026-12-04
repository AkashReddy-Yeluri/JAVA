## Initialization

### Field Initialization
Field initialization means assigning an initial value to a variable directly at the time of its declaration

In Java, class fields can be initialized directly when they are declared.

Consider:
```java
class Employee {

    int employeeId = 101;
    String employeeName = "Bob";
    double salary = 45000.00;
    boolean active = true;

}
```
Here:
- employeeId is initialized with 101.
- employeeName is initialized with "Bob".
- salary is initialized with 45000.00.
- active is initialized with true.

These are instance fields, so each object gets its own copy of these fields.
```java
public class Main {

    public static void main(String[] args) {

        Employee emp1 = new Employee();
        Employee emp2 = new Employee();

        System.out.println(emp1.employeeName); //Bob
        System.out.println(emp2.employeeName); //Bob
    }
}
```

### Types of Field Initialization
Fields can be initialized in two ways:

#### A. Instance Field Initialization
Instance fields belong to individual objects.
```java
class Employee {

    String department = "Engineering";
    double salary = 50000;
}
```
Every time an object is created, its instance fields are initialized.

#### B. Static Field Initialization
Static fields belong to the class rather than individual objects.
```java
class Employee {

    static String companyName = "Masthan IT solutions";

    String employeeName;
}
```
The companyName variable is shared among all Employee objects
```java
Employee emp1 = new Employee();
Employee emp2 = new Employee();

System.out.println(Employee.companyName); // Masthan IT solutions
```

#### Default Values vs Explicit Field Initialization
If we declare a field without assigning a value, Java automatically provides a default value.

| Data Type | Default Value |
|---|---|
| `byte`, `short`, `int`, `long` | `0` |
| `float`, `double` | `0.0` |
| `char` | `'\u0000'` |
| `boolean` | `false` |
| Reference types | `null` |

**Note**: Default initialization applies to instance and static fields. Local variables inside methods do not receive automatic default values.

#### Static Initialization Blocks
A static initialization block is a block of code declared using the static keyword.

It executes once when the JVM initializes the class, regardless of how many objects are created

Syntax:
```java
static {
    // Initialization logic
}
```
Consider an application that manages database configuration.
```java
class DatabaseConfig {

    static String databaseUrl;
    static String databaseName;

    static {

        databaseUrl = "jdbc:sqlserver://localhost:1433";

        databaseName = "EmployeeDB";

        System.out.println("Database configuration loaded");
    }
}
```
Here:
- The static block initializes the database configuration.
- It executes only once during class initialization.
- The initialized static fields are shared across all objects.

Example:
```java
public class Main {

    public static void main(String[] args) {

        System.out.println(DatabaseConfig.databaseName);

        DatabaseConfig db1 = new DatabaseConfig(); 
        DatabaseConfig db2 = new DatabaseConfig();
    }
}
```
```text
Database configuration loaded
EmployeeDB
```
Notice that the static block executes only once, even though two objects are created.

#### When Does a Static Block Execute?
A static block executes when the class is initialized, not necessarily when the class is first loaded.

Class initialization is triggered by active use, such as:
- Creating an instance of the class.
- Accessing a static field that is not a compile-time constant.
- Invoking a static method.
- Certain reflective operations.

Example:
```java
class ApplicationConfig {

    static {
        System.out.println("Static block executed");
    }

    ApplicationConfig() {
        System.out.println("Constructor executed");
    }
}
```
```java
public class Main {

    public static void main(String[] args) {

        System.out.println("Main method started");

        ApplicationConfig config1 = new ApplicationConfig();
        ApplicationConfig config2 = new ApplicationConfig();
    }
}
```
O/p:
```text
Main method started
Static block executed
Constructor executed
Constructor executed
```
The static block executes once before the first object is initialized.

#### Multiple Static Blocks
A class can contain multiple static initialization blocks.

They execute in the order in which they appear in the source code.
```java
class ApplicationConfig {

    static {
        System.out.println("Static block 1");
    }

    static {
        System.out.println("Static block 2");
    }

    static {
        System.out.println("Static block 3");
    }
}
```
O/p:
```text
Static block 1
Static block 2
Static block 3
```

#### Static Block vs Static Field Initialization
Both static field initialization and static blocks execute during class initialization.

Their execution follows source-code order.
```java
class ServerConfig {

    static String serverName = initializeServer();

    static {
        System.out.println("Static block executed");
    }

    static String initializeServer() {

        System.out.println("Static field initialized");

        return "Production Server";
    }
}
```
Output when the class is initialized:
```text
Static field initialized
Static block executed
```
If the static block appeared before the field declaration, it would execute first.

### Instance Initialization Blocks
An instance initialization block is a block of code declared inside a class without the static keyword.

It executes every time an object is created.

Syntax:
```java
{
    // Instance initialization logic
}
```
Consider an application that manages employee access cards
```java
class AccessCard {

    String cardStatus;

    {
        cardStatus = "ACTIVE";

        System.out.println("Access card initialized");
    }

    AccessCard() {

        System.out.println("Access card constructor executed");
    }
}
```
Example:
```java
public class Main {

    public static void main(String[] args) {

        AccessCard card1 = new AccessCard();

        AccessCard card2 = new AccessCard();
    }
}
```
O/p:
```text
Access card initialized
Access card constructor executed
Access card initialized
Access card constructor executed
```
The instance initialization block executes separately for every object.

#### Why Do We Need Instance Initialization Blocks?
Suppose multiple constructors need to execute the same initialization logic.

Without an instance initialization block:
````java
class Employee {

    String department;

    Employee() {

        department = "Engineering";
    }

    Employee(String name) {

        department = "Engineering";
    }

    Employee(String name, double salary) {

        department = "Engineering";
    }
}
````
The same initialization logic is repeated in every constructor

We can avoid this repetition using an instance initialization block
```java
class Employee {

    String department;

    {
        department = "Engineering";

        System.out.println("Common initialization executed");
    }

    Employee() {

        System.out.println("Default constructor");
    }

    Employee(String name) {

        System.out.println("Parameterized constructor");
    }

    Employee(String name, double salary) {

        System.out.println("Two-parameter constructor");
    }
}
```
Now, regardless of which constructor is called, the common initialization logic executes.

#### Multiple Instance Initialization Blocks
A class can contain multiple instance initialization blocks.

They execute in source-code order whenever an object is created.
```java
class Employee {

    {
        System.out.println("Instance block 1");
    }

    {
        System.out.println("Instance block 2");
    }

    Employee() {

        System.out.println("Constructor");
    }

    {
        System.out.println("Instance block 3");
    }
}
```
O/p:
```text
Instance block 1
Instance block 2
Instance block 3
Constructor
```
Notice that instance blocks execute according to their position in the class, not according to their position relative to the constructor invocation

### Constructor Execution Order

#### What Happens When an Object Is Created?
When Java creates an object, it follows a defined initialization sequence.

Consider:
```java
class Employee {

    String department = "Engineering";

    {
        System.out.println("Instance initialization block");
    }

    Employee() {

        System.out.println("Constructor");
    }
}
```
```java
public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();
    }
}
```
O/p:
```text
Instance initialization block
Constructor
```
The field initialization happens before the instance initialization block, but there is no output for the field assignment.

#### Complete Object Initialization Order
For a class without inheritance, the important sequence is:

Object initialization sequence
1. Memory allocation

   Memory is allocated for the object, and instance fields receive their default values.
2. Explicit instance field initializers

   Field assignments execute in source-code order.
3. Instance initialization blocks

   They execute in source-code order, interleaved with field initializers.
4. Constructor execution

   The constructor body executes after instance initialization.

Before the first initialization of a class, Java also initializes its static fields and executes static initialization blocks.

The static initialization sequence is:
1. Static fields receive default values.
2. Static field initializers and static blocks execute in source-code order.
3. Class initialization completes.

#### Practical Example: Application User Session
Let's combine field initialization, static blocks, instance blocks, and constructors.
```java
class UserSession {

    static String applicationName = "Employee Portal";

    static {
        System.out.println("1. Application initialized");
    }

    String username = "Guest";

    {
        System.out.println("3. User session initialized");
    }

    UserSession() {

        System.out.println("4. User session constructor");
    }

    public static void displayApplication() {

        System.out.println("2. " + applicationName);
    }
}
```
```java
public class Main {

    public static void main(String[] args) {

        UserSession.displayApplication();

        UserSession session1 = new UserSession();

        UserSession session2 = new UserSession();
    }
}
```
O/p:
```text
1. Application initialized
2. Employee Portal
3. User session initialized
4. User session constructor
3. User session initialized
4. User session constructor
```
Notice:
- Static initialization happens once.
- Instance initialization happens for every object.
- The constructor executes for every object.

#### Initialization Order in Inheritance
When a child object is created, Java must initialize both the parent and child portions of the object.

Consider an application with an employee hierarchy.
```java
class Person {

    static {
        System.out.println("1. Person static block");
    }

    {
        System.out.println("3. Person instance block");
    }

    Person() {

        System.out.println("4. Person constructor");
    }
}

class Employee extends Person {

    static {
        System.out.println("2. Employee static block");
    }

    {
        System.out.println("5. Employee instance block");
    }

    Employee() {

        System.out.println("6. Employee constructor");
    }
}
```
```java
public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();
    }
}
```
O/p:
```text
1. Person static block
2. Employee static block
3. Person instance block
4. Person constructor
5. Employee instance block
6. Employee constructor
```

#### Why Does This Happen?
When the child class is initialized for the first time:
1. Parent class static initialization executes.
2. Child class static initialization executes.
   
When the child object is created:
1. Memory is allocated for the complete object.
2. All instance fields receive default values.
3. Parent instance field initializers and instance blocks execute.
4. Parent constructor executes.
5. Child instance field initializers and instance blocks execute.
6. Child constructor executes.

**Note**: This is a simplified sequence. The super() constructor invocation is part of the constructor process. It is what causes the parent constructor to execute before the child constructor body.

#### Initialization with Multilevel Inheritance
Consider:
```java
class Device {

    Device() {
        System.out.println("Device constructor");
    }
}

class Computer extends Device {

    Computer() {
        System.out.println("Computer constructor");
    }
}

class Laptop extends Computer {

    Laptop() {
        System.out.println("Laptop constructor");
    }
}
```
```java
public class Main {

    public static void main(String[] args) {

        Laptop laptop = new Laptop();
    }
}
```
O/p:
```text
Device constructor
Computer constructor
Laptop constructor
```
Parent constructors execute from the topmost parent to the child.

### Constructor Chaining and Initialization Blocks
Constructor chaining means calling one constructor from another constructor using this() or calling a parent constructor using super().

Consider:
```java
class Employee {

    {
        System.out.println("Instance initialization block");
    }

    Employee() {

        this("Rahul");

        System.out.println("Default constructor");
    }

    Employee(String name) {

        System.out.println("Parameterized constructor: " + name);
    }
}
```
```java
public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();
    }
}
```
O/p:
```text
Instance initialization block
Parameterized constructor: Rahul
Default constructor
```

#### Why does the instance block execute only once?

Because this() does not create another object. It invokes another constructor on the same object.

The instance initialization blocks and instance field initializers execute once as part of that object's initialization, before the constructor body of the constructor that ultimately invokes the superclass constructor.

Important interview distinction:
- this() calls another constructor in the same class.
- super() calls a constructor in the immediate parent class.
- Neither creates a new object.
- A constructor invocation using this() or super() must be the first statement in a constructor in Java versions before Java 25; Java 25 permits certain restricted statements before it.

#### Important Difference

| Feature | Static Block | Instance Block | Constructor |
|---|---|---|---|
| Keyword | `static` | None | Class name |
| Execution | Once per class initialization | Every time an object is created | Every constructor invocation |
| Purpose | Class-level initialization | Common object initialization | Object-specific initialization |
| Can access static fields? | Yes | Yes | Yes |
| Can directly access instance fields? | No | Yes | Yes |
| Can use `this`? | No | Yes | Yes |
| Can have parameters? | No | No | Yes |
| Can be overloaded? | No | No | Yes |




