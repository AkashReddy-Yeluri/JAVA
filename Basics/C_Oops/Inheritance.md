## Inheritance

Inheritance is a process where one class acquires the properties (methods and attributes) of another class

The class which inherits the properties of other is known as subclass (derived class, child class) and
the class whose properties are inherited is known as superclass (base class, parent class)

Inheritance helps achieve:
1. Code reusability.
2. Reduced code duplication.
3. Better code organization.
4. Easier maintenance.
5. Method overriding and runtime polymorphism.

Let's understand inheritance from the basics using real-world application-level examples, similar to what we are encountering 
while developing enterprise Java applications

Why do we need inheritance?
Consider an e-commerce application.

The application supports different types of users:
- Customer
- Admin
- DeliveryPartner

All three types of users have some common information and functionality.

| Common Properties | Common Behaviors |
|---|---|
| User ID | Login |
| Name | Logout |
| Email | Update profile |
| Password | View profile |

Without inheritance, we might create three separate classes.

Customer.java
```java
public class Customer {

    private int userId;
    private String name;
    private String email;

    public void login() {
        System.out.println("Customer logged in");
    }

    public void logout() {
        System.out.println("Customer logged out");
    }
}
```
Admin.java
```java
public class Admin {

    private int userId;
    private String name;
    private String email;

    public void login() {
        System.out.println("Admin logged in");
    }

    public void logout() {
        System.out.println("Admin logged out");
    }
}
```
DeliveryPartner.java
```java
public class DeliveryPartner {

    private int userId;
    private String name;
    private String email;

    public void login() {
        System.out.println("Delivery partner logged in");
    }

    public void logout() {
        System.out.println("Delivery partner logged out");
    }
}
```
What is the problem here?
- The same fields are repeated in multiple classes.
- The same methods are repeated.
- If we change the login implementation, we may need to update multiple classes.
- Maintaining the application becomes difficult.

We can solve this problem using inheritance.

Instead of repeating common functionality, we create a common parent class called **User**
```java
public class User {

    private int userId;
    private String name;
    private String email;

    public void login() {
        System.out.println("User logged in");
    }

    public void logout() {
        System.out.println("User logged out");
    }
}
```
Here, User is the parent class.

It contains common properties and behaviors required by different types of users.

Now, the Child classes will inherit the User class and implement remaining methods specific to that particular subclass

Example:
```java
public class Customer extends User {

    public void placeOrder() {
        System.out.println("Customer placed an order");
    }
}
```
```java
public class Admin extends User {

    public void manageProducts() {
        System.out.println("Admin managing products");
    }
}
```
```java
public class DeliveryPartner extends User {

    public void updateDeliveryStatus() {
        System.out.println("Delivery status updated");
    }
}
```
Here:
- Customer is a child class of User.
- Admin is a child class of User.
- DeliveryPartner is a child class of User.

All three child classes inherit the accessible functionality of User.

**Understanding the relationship**
![img.png](InheritanceRelationship.png)
The important point is that each child class can use the common functionality inherited from User while also defining its own functionality.

### extends keyword
Java provides the extends keyword to implement class inheritance.

Syntax:
```java
class ChildClass extends ParentClass {
// Child class members
}
```
so from above customer extends User example customer inherits the accessible members of user 

We can now create a Customer object and access both parent and child methods
```java
public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer();

        customer.login();      // Parent class method
        customer.placeOrder(); // Child class method
    }
}
```
O/p:
```text
Login successful
Order placed
```

### Inherited members
Inherited members are the accessible fields and methods of a parent class that a child class can use.

Let's understand what gets inherited and what does not

Consider:
```java
public class Employee {

    public String name = "Bob";
    protected double salary = 50000;
    String department = "IT";
    private String password = "emp123";

    public void displayName() {
        System.out.println(name);
    }

    protected void calculateSalary() {
        System.out.println("Calculating salary");
    }

    void displayDepartment() {
        System.out.println(department);
    }

    private void validatePassword() {
        System.out.println("Validating password");
    }
}
```
Child class:
```java
public class Manager extends Employee {

    public void displayDetails() {

        System.out.println(name);
        System.out.println(salary);
        System.out.println(department);

        displayName();
        calculateSalary();
        displayDepartment();

        // System.out.println(password); 
        // Not directly accessible

        // validatePassword();
        // Not directly accessible
    }
}
```
#### Which Members Are Inherited?

| Parent Member | Access Modifier | Accessible in Child? |
|---|---|---|
| `name` | public | Yes |
| `salary` | protected | Yes |
| `department` | Package-private | Yes, if in the same package |
| `password` | private | No direct access |
| `displayName()` | public | Yes |
| `calculateSalary()` | protected | Yes |
| `displayDepartment()` | Package-private | Yes, if in the same package |
| `validatePassword()` | private | No direct access |

### Constructor behavior in inheritance
Constructors are not inherited in Java.

However, when we create a child class object, the parent class constructor is executed before the child class constructor.

Why?

Because the parent portion of the child object must be initialized before the child-specific portion.

Example 1: Default constructor execution
```java
public class Employee {

    public Employee() {
        System.out.println("Employee constructor executed");
    }
}
```
```java
public class Manager extends Employee {

    public Manager() {
        System.out.println("Manager constructor executed");
    }
}
```
Main class:
```java
public class Main {

    public static void main(String[] args) {

        Manager manager = new Manager();
    }
}
```
O/p:
```text
Employee constructor executed
Manager constructor executed
```
Even though we only created a Manager object, the Employee constructor executed first.

Why does the parent constructor execute first?

Java automatically inserts super() as the first statement of a constructor when no explicit constructor invocation is provided.

So the previous example behaves conceptually like this:
```java
public class Manager extends Employee {
    public Manager() {

        super();

        System.out.println("Manager constructor executed");
    }
}
```
super() calls the parent class's no-argument constructor.

Example 2: Parameterized constructor

Now consider that the parent class has a parameterized constructor.
```java
public class Employee {

    private int employeeId;
    private String employeeName;

    public Employee(int employeeId, String employeeName) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;

        System.out.println("Employee constructor executed");
    }
}
```
Child class:
```java
public class Manager extends Employee {

    private int teamSize;

    public Manager(int employeeId, String employeeName, int teamSize) {

        super(employeeId, employeeName);

        this.teamSize = teamSize;

        System.out.println("Manager constructor executed");
    }
}
```
Main class:
```java
public class Main {

    public static void main(String[] args) {

        Manager manager = new Manager(101, "Rahul", 10);
    }
}
```
O/p:
```text
Employee constructor executed
Manager constructor executed
```
Here: `super(employeeId, employeeName);`

passes values to the parent class constructor.

This ensures that the parent class fields are initialized properly.

Example 3: What happens if we don't call super()?

Consider:
```java
public class Employee {

    public Employee(int employeeId) {
        System.out.println("Employee ID: " + employeeId);
    }
}
```
```java
public class Manager extends Employee {

    public Manager() {
        System.out.println("Manager constructor");
    }
}
```
Will this code compile?

No. we will get Compilation error

Why?

Because Java automatically tries to insert: `super();`

But Employee does not have a no-argument constructor.

It only has: `Employee(int employeeId)`

Therefore, the child constructor must explicitly call the available parent constructor.

Correct implementation:
```java
public class Manager extends Employee {

    public Manager() {

        super(101);

        System.out.println("Manager constructor");
    }
}
```

**Remember**: If a parent class has no accessible no-argument constructor, the child constructor
must explicitly invoke an appropriate parent constructor.

### Types of inheritance supported in Java
In Java, there are mainly three types of inheritances **Single**, **Multilevel**, and **Hierarchical**. 
JAVA does not support **Multiple** and **Hybrid** inheritance.

![img.png](InheritanceTypes.png)

#### Single Inheritance
The inheritance that inherits data from only one base class to only one derived class is known as single inheritance
```java
class Employee {
    void work() {
        System.out.println("Employee working");
    }
}

class Manager extends Employee {
    void manageTeam() {
        System.out.println("Managing team");
    }
}
```
Relationship: `Employee -> Manager`

#### Multilevel Inheritance
The inheritance in which a base class is inherited to a derived class and that derived class is further inherited to another derived class is known as multi-level inheritance. 
Multilevel inheritance involves multiple base classes.
```java
class Person {
    void eat() {
        System.out.println("Thinking");
    }
}

class Employee extends Person {
    void work() {
        System.out.println("Working");
    }
}

class Manager extends Employee {
    void manage() {
        System.out.println("Managing");
    }
}
```
Relationship: `Person -> Employee -> Manager`

A Manager object can access the accessible methods of all three classes.

#### Hierarchical Inheritance
The inheritance in which a base class is inherited to multiple derived classes is known as hierarchical inheritance
```java
class Payment {

    void processPayment() {
        System.out.println("Processing payment");
    }
}

class CreditCardPayment extends Payment {

    void applyCardCharges() {
        System.out.println("Applying card charges");
    }
}

class UPIPayment extends Payment {

    void verifyUPI() {
        System.out.println("Verifying UPI");
    }
}
```
Relationship:

`Payment -> CreditCardPayment`

`Payment -> UPIPayment`

Both child classes inherit processPayment().

#### Multiple inheritance
Multiple inheritance means one child class inherits from multiple parent classes.

Java does not support multiple inheritance through classes.

For example, the following is not allowed:
```java
class Printer {
    void print() {}
}

class Scanner {
    void scan() {}
}

// Not allowed in Java
class MultiFunctionMachine extends Printer, Scanner {
}
```
Why does Java restrict this?

One important reason is to avoid ambiguity in cases such as the diamond problem, where multiple parent classes provide the same method.

but but...., Java supports multiple inheritance of type through interfaces.
```java
interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionMachine implements Printable, Scannable {

    public void print() {
        System.out.println("Printing document");
    }

    public void scan() {
        System.out.println("Scanning document");
    }
}
```
A class can implement multiple interfaces.

### Important Rules to Remember

| Rule | Explanation |
|---|---|
| Constructors are not inherited | Child classes do not inherit parent constructors |
| Parent constructor executes first | Parent initialization happens before child initialization |
| `super()` | Calls the parent no-argument constructor |
| `super(arguments)` | Calls a matching parameterized parent constructor |
| Private members | Cannot be accessed directly from child classes |
| Public and protected members | Can be accessed by child classes, subject to access rules |
| One class can extend only one class | Java does not support multiple class inheritance |
| Child class can add members | It can define its own fields and methods |
| Inheritance uses `extends` | Used for class-to-class inheritance |
