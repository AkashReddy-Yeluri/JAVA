Q.1: Can we create a child class object without executing the parent constructor?

Answer:

No. A superclass constructor must execute before the subclass constructor.

Q.2: If we create an object of a child class, does the parent class object also get created separately?

Answer:

No. A single child object contains the inherited parent-class state as part of the same object. A separate parent object is not created.

Q.3: Can a parent class reference hold a child class object? 
Answer:

Yes 

`Employee employee = new Developer(101, "Rahul", 80000, "Java");`

This is called upcasting and is an important concept for runtime polymorphism.

Q.4: Can a child class override a private method of its parent?

Answer:

No. Private methods are not visible to child classes and cannot be overridden. A child can declare a method with the same name, but it is an entirely separate method.

Q.5: Are static variables inherited?

Answer:

Yes. Static fields can be accessed through a child class

Q.6: What happens when parent and child have fields with the same name?

Answer:

The child field hides the parent field.
```java
class Parent {
int salary = 50000;
}

class Child extends Parent {
int salary = 80000;
}
```
and We can access both using:
```java
Child obj = new Child();

System.out.println(obj.salary); //80000
System.out.println(super.salary); //50000
```

Q.7: Overriding with an upcast reference, Guess the O/p?
```java
class Account {

    void calculateInterest() {
        System.out.println("Account interest");
    }
}

class SavingsAccount extends Account {

    @Override
    void calculateInterest() {
        System.out.println("Savings interest");
    }
}

class CurrentAccount extends Account {

    @Override
    void calculateInterest() {
        System.out.println("Current account interest");
    }
}

public class Main {

    public static void main(String[] args) {

        Account account;

        account = new SavingsAccount();
        account.calculateInterest();

        account = new CurrentAccount();
        account.calculateInterest();
    }
}
```
Answer
```text
Savings interest
Current account interest
```
Explanation: The same parent reference can refer to different child objects. 
Runtime polymorphism chooses the appropriate overridden method.

Q.8: What is the Liskov Substitution Principle (LSP)?

Answer:

It states that objects of a child class should be usable wherever objects of the parent class are expected without breaking the correctness of the program.

Example:

If SavingsAccount extends BankAccount, it should behave consistently with the expected contract of BankAccount.

A child class should not violate the behavior promised by its parent.

Q.9: What is the fragile base class problem?

Answer:

It occurs when changes to a parent class unintentionally break the behavior of child classes.

For example, changing the implementation of a parent method may cause unexpected behavior in multiple subclasses that depend on it.

Q.10: Private method in parent and child, Guess the O/p?
```java
class Parent {

    private void display() {
        System.out.println("Parent");
    }

    void execute() {
        display();
    }
}

class Child extends Parent {

    void display() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Child obj = new Child();

        obj.execute();
        obj.display();
    }
}
```
Answer:
```text
Parent
Child
```
Explanation: 

The parent's private display() is not inherited or overridden. The parent's execute() calls its own private method.

The second call directly invokes the child's method.

