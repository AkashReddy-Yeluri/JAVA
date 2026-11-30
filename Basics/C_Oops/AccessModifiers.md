## Access Modifiers

Access modifiers in Java are keywords that control where a class, variable, method, or constructor can be accessed from.

In simple terms, access modifiers define the visibility of Java members.

Imagine Yaashi has a lot of knowledge in her life.
- She can access every knowledge in her life.
- Her family might be allowed to access certain knowledge that she shares.
- Her friends might see only selected knowledge that she shows.
- Some knowledge might be publicly visible to everyone.

Java uses access modifiers to control similar levels of access.

Why do we need access modifiers?

Consider this class:
```java
class BankAccount {
double balance = 50000;
}
```
Anyone who can access the BankAccount object may directly modify its balance:

```java
BankAccount account = new BankAccount();

account.balance = -10000;
```
This is undesirable. A bank account should not allow arbitrary modifications to its balance.

We can restrict direct access:
```java
class BankAccount {
private double balance = 50000;
}
```
Now the balance can only be accessed directly from within the BankAccount class.

Access modifiers help us achieve:
- Data security: Restrict access to sensitive information.
- Encapsulation: Hide internal implementation details.
- Controlled access: Allow only intended operations.
- Maintainability: Prevent unintended modifications.
- Better design: Define clear boundaries between classes.

#### Types of Access Modifiers in Java
Java provides four access levels:

| Access Modifier | Visibility                                                                |
|---|---------------------------------------------------------------------------|
| private | Only within the same class                                                |
| Package-private (default) | Within the same package(basically it has no explicit keyword              |
| protected | Within the same package and through inheritance in other packages         |
| public | Accessible from anywhere, subject to other access and module restrictions |


### Private access modifier
Methods, variables, and constructors that are declared private can only be accessed within the declared class itself.

Private access modifier is the most restrictive access level. Class and interfaces cannot be private.

Variables that are declared private can be accessed outside the class, if public getter methods are present in the class.

Using the private modifier is the main way that an object encapsulates itself and hides data from the outside world.

Example 1

The following class uses private access control −
```java
public class Logger {
    private String format;

    public String getFormat() {
        return this.format;
    }

    public void setFormat(String format) {
        this.format = format;
    }
}
```
Here, the format variable of the Logger class is private, so there's no way for other classes to retrieve or set its value directly.

So, to make this variable available to the outside world, we defined two public methods: getFormat(), which returns the value of format, and setFormat(String), which sets its value.

Example 2

In this example, the data members and class methods of the Logger class are private. We are trying to access those class methods in another class Main.
```java
class Logger {
  private String format;

  private String getFormat() {
    return this.format;
  }

  private void setFormat(String format) {
    this.format = format;
  }
}

public class Main {
  public static void main(String[] args) {
    // Creating an object 
    Logger log = new Logger();
    // Setting the value
    log.setFormat("Text");
    // Getting the value
    System.out.println(log.getFormat());

  }
}
```
O/p:
```text
Main.java:18: error: setFormat(String) has private access in Logger
    log.setFormat("Text");
       ^
Main.java:20: error: getFormat() has private access in Logger
    System.out.println(log.getFormat());
                          ^
2 errors
```
Important points about private
- A private field cannot be directly accessed outside its declaring class.
- A private method cannot be directly called outside its declaring class.
- Private constructors restrict object creation from outside the declaring class.
- Private members are not inherited as accessible members by subclasses.
- A private method cannot be overridden.

Important: A nested class can access private members of its enclosing class, and the enclosing class can access private members of its nested class.

Example:
```java
class Outer {

    private int outerValue = 100;

    // Nested class
    class Inner {

        private int innerValue = 200;

        // Inner class accessing private member of Outer
        void displayOuter() {
            System.out.println("Outer value: " + outerValue);
        }
    }

    // Outer class accessing private member of Inner
    void displayInner() {
        Inner obj = new Inner();

        System.out.println("Inner value: " + obj.innerValue);
    }
}

public class Main {
    public static void main(String[] args) {

        Outer outer = new Outer();

        // Accessing Outer class's private member through Inner
        Outer.Inner inner = outer.new Inner();
        inner.displayOuter();

        // Accessing Inner class's private member through Outer
        outer.displayInner();
    }
}
```
O/p:
```text
Outer value: 100
Inner value: 200
```
Explanation
1. outerValue is private in the Outer class. The Inner class can access it directly.
2. innerValue is private in the Inner class. The Outer class can access it using an Inner object.

Normally, private members cannot be accessed from unrelated classes, but Java allows access between a nested class and its enclosing class in both directions.

### Package-private (default) Modifier
When we don't specify any access modifier, Java applies package-private access.

It means the member is accessible only within the same package.

### Protected Access Modifier
Variables, methods, and constructors, which are declared protected in a superclass can be accessed only by the subclasses in other package or any class within the package of the protected members' class.

The protected access modifier cannot be applied to class and interfaces. Methods, fields can be declared protected, however methods and fields in an interface cannot be declared protected.

Protected access gives the subclass a chance to use the helper method or variable, while preventing an unrelated class from trying to use it.

Example 1: Same package
```java
package com.company;

class Employee {

    protected double salary = 50000;
}

class Manager {

    public void displaySalary() {

        Employee employee = new Employee();

        System.out.println(employee.salary); //5000.0
    }
}
```
Both classes belong to the same package, so Manager can access the protected field.

Example 2: Different package using inheritance

Suppose we have:
```java
Employee.java
package com.company;

public class Employee {

    protected double salary = 50000;
}
```

Manager.java
```
package com.management;

import com.company.Employee;

public class Manager extends Employee {

    public void displaySalary() {

        System.out.println(salary);
    }
}
```
This works because Manager extends Employee.

The protected field is accessible through inheritance.

### Important restriction: Access through a reference
Consider:
```java
package com.management;

import com.company.Employee;

public class Manager extends Employee {

    public void displaySalary() {

        System.out.println(salary); // Valid

        Manager manager = new Manager();

        System.out.println(manager.salary); // Valid

        Employee employee = new Employee();

        // System.out.println(employee.salary); // Error
    }
}
```
Why is the last line invalid?

Because Manager is in a different package from Employee.

In a cross-package subclass, protected instance members are accessible through the subclass's own inherited context or through a reference whose compile-time type is that subclass (or its subclass), not through an arbitrary parent-class reference.

This restriction is about the reference type, not the actual object type.

Important points about protected
- Accessible within the same package.
- Accessible in subclasses in different packages through inheritance.
- Cannot be accessed from an unrelated class in a different package.
- A protected member does not become public just because a subclass inherits it.

**Note**: protected is not simply "accessible to all child classes everywhere." The cross-package reference restriction matters.

### Public access modifier
A class, method, constructor, interface, etc. declared public can be accessed from any other class. Therefore, fields, methods, blocks declared inside a public class can be accessed from any class belonging to the Java Universe.

However, if the public class we are trying to access is in a different package, then the public class still needs to be imported. Because of class inheritance, all public methods and variables of a class are inherited by its subclasses.

Example:
```java
// Class One
class One {
  public void printOne() {
    System.out.println("printOne method of One class.");
  }
}

public class Main {
  public static void main(String[] args) {
    // Creating an object of class One
    One obj = new One();

    // Calling printOne() method of class One
    obj.printOne();
  }
}
```

Important points about public
- Accessible from any package.
- Can be accessed by unrelated classes.
- Can be accessed by subclasses.
- Commonly used for APIs and methods intended for external use.
- Public access does not bypass other restrictions, such as an inaccessible enclosing class or Java module boundaries.


### Comparison of All Four Access Modifiers

| Access Location | private | Package-private | protected | public |
|---|:-------:|:---:|:---------:|:------:|
| Same class |   Yes   | Yes |    Yes    |  Yes   |
| Same package, different class |   No    | Yes |    Yes    |  Yes   |
| Different package, subclass |   No    | No |   Yes*    |  Yes   |
| Different package, non-subclass |   No    | No |    No     |  Yes   |


### Trick to remember
| Access Modifier | Remember This |
|---|---|
| `package-private` | Same package |
| `protected` | Same package + subclass |
| `public` | Everywhere |

