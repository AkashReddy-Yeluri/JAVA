## Keywords

Keywords in Java are reserved words that represent predefined actions, internal processes etc. Because of this, keywords cannot be used as names of variables, functions, objects etc.

The main difference between keywords and identifiers is that keywords are reserved words that represent predefined actions while identifiers are the names of variables, functions, objects etc.


There are many keywords in java:

| Keyword | Keyword | Keyword | Keyword |
|:---:|:---:|:---:|:---:|
| `abstract` | `assert` | `boolean` | `break` |
| `byte` | `case` | `catch` | `char` |
| `class` | `const` | `continue` | `default` |
| `do` | `double` | `else` | `enum` |
| `extends` | `final` | `finally` | `float` |
| `for` | `goto` | `if` | `implements` |
| `import` | `instanceof` | `int` | `interface` |
| `long` | `native` | `new` | `package` |
| `private` | `protected` | `public` | `return` |
| `short` | `static` | `strictfp` | `super` |
| `switch` | `synchronized` | `this` | `throw` |
| `throws` | `transient` | `try` | `void` |
| `volatile` | `while` | | |

But we will focus on 4 main keywords:

| Keyword | Primary Purpose |
|---|---|
| `this` | Refers to the current object |
| `super` | Refers to the immediate parent class |
| `static` | Makes a member belong to the class rather than individual instances |
| `final` | Restricts reassignment, overriding, or inheritance depending on usage |

### `this` Keyword in Java
What is **this**?

In simple words, whenever an instance method or constructor executes, this refers to the object on which that method or constructor is operating.

Remember our previous Student example:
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
Here:
- this.name refers to the instance field of the current object.
- name refers to the constructor parameter.
- this.age refers to the instance field.
- age refers to the constructor parameter.

Without **this**, Java would interpret both names as the parameters because they shadow the instance fields.

Following are the usage of this keyword:
- this can be used to get the current object.
- this can be used to invoke current object's method.
- this() can be used to invoke current class constructor.
- this can be passed as a parameter to a method call.
- this can be passed as a parameter to a constructor.
- this can be used to return the current object from the method.

#### Restrictions of `this`

| Rule | Explanation |
|---|---|
| Instance context | `this` is available in instance methods and constructors |
| Static methods | Cannot use `this` directly |
| Constructor chaining | `this()` must be the first statement in a constructor |
| Current object | Refers to the object whose instance method or constructor is executing |
| Static members | Cannot use `this` to access static members because static context has no current object |

Example:
```java
class Student {

    String name;

    static void display() {

        // System.out.println(this.name); // Compilation error

    }

}
```
Why?

A static method belongs to the class, not a particular object. Therefore, there is no current object associated with the static method invocation.

### `super` Keyword in Java
What is super?

super is a reference used to access members of the immediate parent class.

It is mainly used when inheritance is involved.

Let's first understand the relationship.

Suppose:
- Person is a parent class.
- Student is a child class.

A Student is a Person, so Student can inherit accessible fields and methods from Person.
```java
class Person {

    String name = "Parent Name";

}

class Student extends Person {

    String name = "Student Name";

}
```
Here, both classes have a field named name.

What happens if we access name from the Student class?
```java
class Student extends Person {

    String name = "Student Name";

    void display() {

        System.out.println(name);

        System.out.println(this.name);

        System.out.println(super.name);

    }

}
```
O/p:
```text
Student Name
Student Name
Parent Name
```

Following are the usage of this keyword:
- Access parent class variables //super.name
- Call parent class methods //super.display();
- Call parent class constructor // super(name);

#### Restrictions of `super`

| Rule | Explanation |
|---|---|
| Inheritance | Used in a child class |
| Static methods | Cannot use `super` directly in a static context |
| Constructor | `super()` must be the first statement when explicitly used in a constructor |
| Parent reference | Refers to the immediate parent class |
| Interfaces | Can be used with interface default methods through `InterfaceName.super.method()` in permitted contexts |
| Private members | Cannot directly access private parent members using `super` |


### `static` Keyword in Java
The static keyword is used to declare members that belong to the class rather than individual objects

Normally, when we create objects, each object has its own instance fields.

But sometimes we need information or behavior that should be shared across all objects.

This is where static becomes useful.

Let's understand with a real-world example.

Example: Students and college name

Imagine that a college has 500 students.

Each student has:
- A different name.
- A different roll number.
- The same college name.

Should we store the college name separately in every Student object?

We could, but that would be unnecessary duplication.

Instead, we can declare the college name as a static variable.

```java
class Student {

    String name;

    int rollNumber;

    static String collegeName = "College of HandSchool ";

}
```
Here:
- name is an instance variable.
- rollNumber is an instance variable.
- collegeName is a static variable.

### Memory allocation of static and instance variables
Conceptually:
- Instance variables are part of objects allocated in heap memory.
- Static variables belong to the class and are managed as part of the class's runtime data.

In modern JVM implementations, class metadata is stored in Metaspace, while static field storage is not simply located inside Metaspace. Avoid assuming that all static variables physically live in the Metaspace.
![img.png](JVM_MemoryStructure.png)

### Static methods
A static method is a method declared using the static keyword.

It belongs to the class rather than a particular object.

Syntax:
```java
static returnType methodName() {

    // Method body

}
```
Example:
```java
class DiscountService {

    static double calculateDiscount(double price) {

        if (price >= 10000) {
            return price * 0.20;
        } else if (price >= 5000) {
            return price * 0.10;
        } else {
            return price * 0.05;
        }
    }
}

public class Main {

    public static void main(String[] args) {

        double productPrice = 12000;

        double discount = DiscountService.calculateDiscount(productPrice);

        double finalPrice = productPrice - discount;

        System.out.println("Original Price: " + productPrice);
        System.out.println("Discount: " + discount);
        System.out.println("Final Price: " + finalPrice);
    }
}
```
Notice that we did not create a DiscountService object.

We called the method directly using the class name.

Why do we need static methods?

Suppose we need a utility method that performs a calculation and does not depend on an object's instance state.

A static method is suitable.

Examples:
- Math.max()
- Math.sqrt()
- Integer.parseInt()
  These are commonly used Java APIs.

### `final` Keyword in Java
What is final?

The final keyword is used to restrict changes.

Depending on where it is used, it can prevent:
1. Reassignment of variables.
2. Overriding of methods.
3. Inheritance of classes.

#### Final variables
A final variable is a variable that can be assigned only once.

After initialization, you cannot assign another value to it.
```java
class Student {
    final int MAX_MARKS = 100;
}
```
if we try to reassign the value
```java
Student student = new Student();
student.MAX_MARKS = 200;
```
we will get Compilation error

Why do we need final variables?

Sometimes certain values should not change during program execution.

Examples:
- Maximum marks.
- Number of days in a week.
- Mathematical constants.
- Application configuration values.

#### Static final variables
A variable declared using both static and final is commonly used to represent a class-level constant.

Example:
```java
class Bank {
    static final double INTEREST_RATE = 7.5;
}
```
Why use both?
- static: One shared class-level variable.
- final: Cannot be reassigned after initialization.

#### Final methods
A method declared using final cannot be overridden by a subclass

Example:
```java
class Parent {

    final void display() {

        System.out.println("Parent display");

    }

}

class Child extends Parent {

    // Cannot override display()

}
```
Why use final methods?

Suppose a class contains a method whose implementation must remain unchanged in child classes.

Declaring it final prevents subclasses from overriding that method.


Can we overload a final method?

Yes! This is an important distinction.

Example:
```java
class Calculator {

    final int add(int a, int b) {

        return a + b;

    }

    int add(int a, int b, int c) {

        return a + b + c;

    }

}
```
This is valid.

Why?
- Overriding is not allowed.
- Overloading is allowed.

#### Final classes
A class declared using final cannot be extended by another class.

Example:
```java
final class BankAccount {

    void display() {

        System.out.println("Bank Account");

    }

}
```
Now:
```java
class SavingsAccount extends BankAccount { //Compilation error

}
```
Why use final classes?

A final class prevents other classes from extending it and changing its inherited behavior.

A familiar Java example is:String

The Java String class is final.

Therefore, we cannot extend String:
```java
class MyString extends String {

}
```
Can we create objects of final classes?

Yes!final does not prevent object creation.
```java
final class Student {

}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

    }

}
```
#### Final Variable vs Final Method vs Final Class

| Where `final` Is Used | What It Prevents |
|---|---|
| Variable | Reassignment after initialization |
| Method | Overriding |
| Class | Inheritance / extension |

##### Remember This Interview Shortcut

| final Usage | Meaning |
|---|---|
| `final` variable | Cannot reassign |
| `final` method | Cannot override |
| `final` class | Cannot extend |


