## Enums and Annotations

Remember we covered Enums in [Enums](../../Basics/B_IntroToJava/DataTypes.md#5-enums-enumeration)

Let's check few more add on topics

### How do enums work internally?

Are enum constants just names, or are they actual objects?

Enum constants are objects (instances) of their enum class.

Consider:
```java
enum EmployeeStatus {
    ACTIVE,
    INACTIVE,
    TERMINATED
}
```
Conceptually, Java creates instances representing these constants.

You can think of it approximately like:
```java
// Conceptual explanation only, not actual Java source

final class EmployeeStatus extends Enum<EmployeeStatus> {

    public static final EmployeeStatus ACTIVE;
    public static final EmployeeStatus INACTIVE;
    public static final EmployeeStatus TERMINATED;

}
```
The actual compiler-generated implementation has additional details, but this illustrates the important idea.

### Important internal characteristics
1. An enum implicitly extends java.lang.Enum.
2. An enum cannot extend another class.
3. Enum constants are implicitly public, static and final.
4. Enum classes cannot be instantiated using new from application code.
5. Enum constructors cannot be public or protected.
6. Enum constants are initialized as part of enum class initialization.

Example
```java
EmployeeStatus status = EmployeeStatus.ACTIVE;
```
We are accessing an already-created enum constant, not creating a new instance

Interview question: Can an enum extend another class?

No. Java enums already extend java.lang.Enum, and Java doesn't support multiple class inheritance.

However, an enum can implement interfaces. We'll see that shortly.

### Enum constructors and fields
So far, our enum constants contain only names.

But what if each constant needs additional information?

Consider an application where different employee roles have different permission levels
```text
Role	    Permission level
ADMIN	        3
MANAGER	        2
EMPLOYEE	    1                                              
```
We can store this information inside an enum.
```java
enum EmployeeRole {

    ADMIN(3),
    MANAGER(2),
    EMPLOYEE(1);

    private final int permissionLevel;

    EmployeeRole(int permissionLevel) {
        this.permissionLevel = permissionLevel;
    }

    public int getPermissionLevel() {
        return permissionLevel;
    }
}
```
Usage:
```java
public class Main {

    public static void main(String[] args) {

        EmployeeRole role = EmployeeRole.MANAGER;

        System.out.println(role.getPermissionLevel()); //2

    }
}
```
Let's understand this step by step.

Step 1: Enum constants
```java
ADMIN(3),
MANAGER(2),
EMPLOYEE(1);
```
Each constant supplies an argument to the enum constructor.

Step 2: Constructor
```java
EmployeeRole(int permissionLevel) {
    this.permissionLevel = permissionLevel;
}
```
The constructor receives the value associated with the constant.

Step 3: Field
```java
private final int permissionLevel;
```
Each enum constant has its own permission level.

Step 4: Getter
```java
public int getPermissionLevel() {
    return permissionLevel;
}
```
We expose the stored information through a method.

Important: Enum constructors are executed when the enum constants are initialized. You cannot call an enum constructor directly.


### Important built-in enum methods
Let's understand the three most commonly asked methods

**_values()_**

Returns an array containing all enum constants in declaration order
```java
enum Priority {

    LOW,
    MEDIUM,
    HIGH

}
```
Usage:
```java
for (Priority priority : Priority.values()) {

    System.out.println(priority);

}
```
Output:
```java
LOW
MEDIUM
HIGH
```
values() is a compiler-generated static method for each enum type.

It is not a method inherited from `java.lang.Enum.`

**_valueOf()_**

Converts a String into its corresponding enum constant.

```java
Priority priority = Priority.valueOf("HIGH");

System.out.println(priority); //HIGH
```
Important:
```java
Priority.valueOf("high");
```
Throws IllegalArgumentException because enum constant names are case-sensitive.

If the supplied name is null, it throws NullPointerException


**_ordinal()_**

Returns the zero-based position of the enum constant in its declaration.

```java
enum Priority {

    LOW,
    MEDIUM,
    HIGH

}
```
```java
System.out.println(Priority.LOW.ordinal());
System.out.println(Priority.MEDIUM.ordinal());
System.out.println(Priority.HIGH.ordinal());
```
```text
0
1
2
```
Important warning: Avoid using ordinal() as a permanent business identifier or database value. 
Reordering enum constants changes their ordinal values.

### Comparison
| Method | Purpose | Return Type |
|---|---|---|
| `values()` | Returns all enum constants. | Array of enum type |
| `valueOf()` | Converts a constant name (String) into its corresponding enum constant. | Enum type |
| `ordinal()` | Returns the declaration position of an enum constant (zero-based). | `int` |


### EnumSet and EnumMap
These are specialized collection types designed for enums.

They belong to java.util.

**_EnumSet**_

EnumSet is a Set implementation specifically designed to store enum constants.

Example:
```java
import java.util.EnumSet;

enum Permission {

    READ,
    WRITE,
    DELETE,
    EXECUTE

}

public class Main {

    public static void main(String[] args) {

        EnumSet<Permission> permissions =
                EnumSet.of(
                        Permission.READ,
                        Permission.WRITE
                );

        System.out.println(permissions);

    }
}
```
O/p:
```text
[READ, WRITE]
```

Useful methods include:
- EnumSet.allOf()
- EnumSet.of()
- EnumSet.noneOf()
- EnumSet.complementOf()

**_EnumMap_**

EnumMap is a Map implementation where the keys must belong to a single enum type.

Example:
```java
import java.util.EnumMap;

enum EmployeeRole {
    ADMIN,
    MANAGER,
    EMPLOYEE
}

public class Main {

    public static void main(String[] args) {

        EnumMap<EmployeeRole, Integer> permissions =
                new EnumMap<>(EmployeeRole.class);

        permissions.put(EmployeeRole.ADMIN, 3);
        permissions.put(EmployeeRole.MANAGER, 2);
        permissions.put(EmployeeRole.EMPLOYEE, 1);

        System.out.println(permissions);

    }
}
```
The keys are restricted to EmployeeRole constants.

Why use these?

They provide efficient, specialized storage for enum values. Internally, EnumMap uses an array-based representation.


## Annotations

Annotations are a mechanism used in Java to attach additional information to program elements.

These program elements can include:
- Classes
- Methods
- Fields
- Constructors
- Parameters
- Local variables
- Packages
- Type uses
  
In simple terms:

Annotations provide metadata about our Java code.

Let's understand this with an example.
```java
@Override
public String toString() {

    return "Employee";

}
```
Here:

`@Override` is an annotation.

It tells the compiler that this method is intended to override a method declared in a superclass or implement an interface method.

The compiler can check whether that intention is valid.

Another example
```java
@Deprecated
public void oldMethod() {

    System.out.println("Old implementation");

}
```
Here,` @Deprecated `marks the method as deprecated.

Tools and compilers can use this information to warn developers against using it.

### What is Metadata?
Metadata means:

Data that describes other data.

Let's take an example.

Suppose you have this Java method:
```java
public void calculateSalary() {

    System.out.println("Calculating salary");

}
```
The method contains executable code.

Now imagine we add:
```java
@Deprecated
public void calculateSalary() {

    System.out.println("Calculating salary");

}
```
The annotation provides additional information about the method.

It tells the compiler, development tools and potentially runtime tools that the method is deprecated.

That additional information is metadata.

### what is the Relationship between annotations and metadata
Annotations are one mechanism for attaching metadata to Java code.

For example:
```java
@Entity
public class Employee {

    @Id
    private int employeeId;

}
```
Here:
- @Entity provides metadata identifying Employee as a persistent entity.
- @Id provides metadata identifying the primary key.

A framework such as Hibernate can inspect these annotations and use them to determine how the class should be mapped to a database.

### Why do we need Annotations?
Before annotations, developers often used XML configuration or external configuration files to provide additional information.

For example, a framework might need to know:
- Which class represents a database entity?
- Which field is the primary key?
- Which method should handle an HTTP request?
- Which method should execute before a test?
- Which class should be treated as a service?

Annotations allow this information to be declared directly in the Java source code.

### Built-in annotations
Java provides several built-in annotations.

**_@Override_**

Indicates that a method is intended to override a superclass method or implement an interface method.
```java
class Parent {

    public void display() {

        System.out.println("Parent");

    }
}

class Child extends Parent {

    @Override
    public void display() {

        System.out.println("Child");

    }
}
```
Why use it?

Suppose you accidentally write:
```java
public void disply() {
}
```
Without @Override, Java treats it as a separate method.

With @Override, the compiler reports an error because there is no matching method to override.

**_@Deprecated_**

Indicates that an API element should no longer be used.
```java
@Deprecated
public void oldCalculation() {

}
```
Developers using this method may receive compiler warnings.

We can also provide additional information:
```java
@Deprecated(since = "2.0", forRemoval = true)
public void oldCalculation() {

}
```

**_@SuppressWarnings_**

Instructs the compiler to suppress specified warning categories.

```java
@SuppressWarnings("unchecked")
public void process() {

    // Code that produces an unchecked warning

}
```
It should be used carefully. It suppresses warnings; it doesn't fix the underlying problem.

**_@FunctionalInterface_**

Indicates that an interface is intended to have exactly one abstract method.
```java
@FunctionalInterface
interface Calculator {

    int calculate(int a, int b);

}
```
If we add another abstract method, the compiler reports an error.

Default and static methods are allowed.

### Other useful annotations

| Annotation | Purpose |
|---|---|
| `@SafeVarargs` | Suppresses certain heap-pollution warnings for eligible varargs methods and constructors. |
| `@Repeatable` | Allows an annotation type to be used multiple times on the same declaration. |
| `@Documented` | Includes an annotation in generated Javadoc documentation. |
| `@Inherited` | Allows an annotation to be inherited from a superclass, under specific conditions. |
| `@Target` | Specifies where an annotation can be applied. |
| `@Retention` | Specifies how long annotation information is retained. |

### Custom Annotations 
Java allows us to create our own annotations.

These are called Custom Annotations.

Why do we need them?

Imagine you are building an employee management application.

You want to mark certain methods as requiring administrator access.

You could create a custom annotation called @AdminOnly.

**Step 1: Create a custom annotation**
```java
public @interface AdminOnly {

}
```
That's it!

The @interface keyword is used to declare an annotation type.

It looks similar to an interface declaration, but it defines an annotation.

**Step 2: Use the custom annotation**
```java
public class UserService {

    @AdminOnly
    public void deleteUser() {
        System.out.println("User deleted!");
    }

    public void viewUser() {
        System.out.println("Viewing user details!");
    }
}
```
Now the method carries additional metadata.

But there is an important question:

Does creating an annotation automatically enforce administrator access?

No.

An annotation by itself does not automatically execute security checks.

We need additional code, such as a framework interceptor, aspect or reflection-based processor, to read the annotation and implement the desired behaviour.

Tha Additional code – Create a security checker
```java
import java.lang.reflect.Method;

public class SecurityChecker {

    public static void checkAccess(
            Object object,
            String methodName,
            String userRole) throws Exception {

        Method method = object.getClass()
                              .getMethod(methodName);

        // Check whether method has @AdminOnly
        if (method.isAnnotationPresent(AdminOnly.class)) {

            // Check user role
            if (!"ADMIN".equals(userRole)) {
                throw new SecurityException(
                    "Access denied! Admin only."
                );
            }
        }

        // Execute the method if access is allowed
        method.invoke(object);
    }
}
```
Notice the additional code:
- isAnnotationPresent() checks whether the method has @AdminOnly.
- userRole checks the user's role.
- throw new SecurityException() blocks unauthorized access.
- method.invoke() executes the method if access is allowed.

Main class – Test it
```java
public class Main {

    public static void main(String[] args) throws Exception {

        UserService service = new UserService();

        // Admin user
        SecurityChecker.checkAccess(
            service,
            "deleteUser",
            "ADMIN"
        );

        // Normal user
        SecurityChecker.checkAccess(
            service,
            "deleteUser",
            "USER"
        );
    }
}
```
O/p:
```text
User deleted!

Exception in thread "main"
java.lang.SecurityException:
Access denied! Admin only.
```

### @Target
It defines Where can an annotation be applied?

Suppose we create an annotation intended only for methods.

We don't want developers applying it to classes or fields.

How can we enforce this?

We use @Target.

Example:
```java
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
public @interface AdminOnly {

}
```
Now:
```java
public class EmployeeService {

    @AdminOnly
    public void deleteEmployee() {

    }

}
```
Valid.

But:
```java
@AdminOnly
public class EmployeeService {

}
```
Compilation error because the annotation is restricted to methods.

Important ElementType values

| ElementType | Where It Can Be Applied |
|---|---|
| `TYPE` | Classes, interfaces, enums and annotation types. |
| `FIELD` | Fields. |
| `METHOD` | Methods. |
| `PARAMETER` | Method or constructor parameters. |
| `CONSTRUCTOR` | Constructors. |
| `LOCAL_VARIABLE` | Local variables. |
| `ANNOTATION_TYPE` | Annotation declarations. |
| `PACKAGE` | Packages. |
| `TYPE_PARAMETER` | Type parameters. |
| `TYPE_USE` | Uses of types. |
| `MODULE` | Modules. |
| `RECORD_COMPONENT` | Record components. |

We can specify multiple targets:
```java
@Target({
    ElementType.METHOD,
    ElementType.TYPE
})
public @interface AdminOnly {

}
```
Now it can be applied to both classes and methods.

