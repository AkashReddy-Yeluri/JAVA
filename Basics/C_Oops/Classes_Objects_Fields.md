# Object-Oriented Programming in JAVA
Object-Oriented Programming (OOP) is a programming approach in which software is designed and developed using objects and classes.

An object represents something that has:
- State: What an object knows (data or properties).
- Behavior: What an object does (actions or methods).
- Identity: What makes one object distinguishable from another.

### Features of Object-Oriented Programming
OOP provides several important features:
1. Classes and Objects
2. Encapsulation
3. Inheritance
4. Polymorphism
5. Abstraction

The last four are commonly known as the four pillars of OOP.
![img.png](PrinciplesOfOOP.png)

#### Advantages of OOP
* Modularity -> Organizes code into classes
* Reusability -> Reuses existing code through inheritance and composition
* Maintainability -> Makes code easier to modify
* Security -> Supports controlled access through encapsulation
* Flexibility -> Supports polymorphism
* Scalability -> Helps organize growing applications
* Extensibility -> Allows new functionality to be added

## Classes and Objects
Definition and example of class and Object:
[Classes in Java](../B_IntroToJava/DataTypes.md#3-classes)

### Object References in Java
Before understanding references, remember:

An object and a reference variable are two different things.

Consider:`Student student1 = new Student();`

Here:
- new Student() creates an object.
- student1 is a reference variable.
- The reference variable refers to the created object.

A reference variable does not contain the entire object. It holds a reference through which the object can be accessed.

Example:
![img.png](ReferenceVariable.png)

### Reference assignment
Consider the following code:
```java
Student student1 = new Student();
student1.name = "Nani";
Student student2 = student1;
```
What happens here?

Does that student2 = student1 creates another Student object.

That is incorrect.

It copies the reference, not the object.

Both variables now refer to the same object.

Let's verify this through code:
```java
class Student {

    String name;

}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        student1.name = "Nani";

        Student student2 = student1;

        student2.name = "Arjun";

        System.out.println(student1.name);
        System.out.println(student2.name);
    }
}
```
O/p:
```text
Arjun
Arjun
```
Why?

Because both references point to the same object. Changing the object's name through one reference is visible through the other reference.

This situation is called aliasing.

What is aliasing?

Aliasing occurs when multiple reference variables refer to the same object.

Example:
```java
Student student1 = new Student();

Student student2 = student1;
Student student3 = student1;
```

All three reference variables refer to one Student object.

Can an object exist without a reference variable?

Yes. For example:
`new Student();`


This creates an object without storing its reference in a named variable. Such an object is generally inaccessible afterward unless its reference is passed or stored somewhere.

