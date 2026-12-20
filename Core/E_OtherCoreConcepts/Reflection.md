## Reflection
Reflection is a Java feature that allows a program to inspect and interact with classes, interfaces, fields, methods, and constructors at runtime.


Normally, when writing Java code, we know the class and method we want to use at compile time.

With Reflection, we can discover information about a class while the program is running—even when we don't know its details in advance.

Without Reflection
```java
class Employee {
    private String name = "Alice";

    public void work() {
        System.out.println("Employee is working");
    }
}

public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee();

        employee.work();
    }
}
```
Here:
- We know the Employee class at compile time.
- We create its object directly.
- We call work() directly.

With Reflection
```java
class Employee {
    private String name = "Alice";

    public void work() {
        System.out.println("Employee is working");
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        Class<?> employeeClass = Class.forName("Employee");

        Object employee = employeeClass.getDeclaredConstructor().newInstance();

        employeeClass.getMethod("work").invoke(employee);
    }
}
```
Here, we:
1. Load the class using its name.
2. Obtain information about the class.
3. Create an object using its constructor.
4. Find the work() method.
5. Invoke the method dynamically.


O/p:
```text
Employee is working
```
The important difference is that Reflection allows us to discover and use class members at runtime.

Note: This example assumes Employee is accessible in the same package and has an accessible no-argument constructor.

### What is the Class class?
Before learning Reflection APIs, we must understand the `Class` class

Java provides a class named `java.lang.Class`

Every class or interface loaded by the JVM has a corresponding `Class` object that represents its runtime type

For example:
```java
class Employee {
}
```
When the JVM loads Employee, it creates a corresponding `Class` object representing that class

We can obtain this object in three common ways

**_Method 1: Using `.class`_**
```java
Class<Employee> clazz = Employee.class;
```
Use this when we already know the class at compile time

**_Method 2: Using `getClass()`_**
```java
Employee employee = new Employee();

Class<?> clazz = employee.getClass();
```
Use this when we already have an object and want to discover its actual runtime class

**_Method 3: Using `Class.forName()`_**
```java
Class<?> clazz = Class.forName("com.example.Employee");
```
Use this when we have the fully qualified class name as a string.

`Class.forName()` loads the class and, by default, initializes it as well. This can trigger static initialization

### Comparison
| Approach | When to Use                                           |
|---|-------------------------------------------------------|
| `Employee.class` | Class is known at compile time.                       |
| `object.getClass()` | we already have an object and want its runtime class. |
| `Class.forName()` | Class name is available dynamically as a String.      |

Important: `Class` is not the same as an object of our business class.
- Employee is our class.
- employee is an instance of Employee.
- clazz in above example is an instance of java.lang.Class that represents Employee
    - using clazz, Java can tell us:
        -  The class name.
        - The fields inside the class.
        - The methods inside the class.
        - The constructors of the class.

### Inspecting class information
Once we have a Class object, we can inspect different details about the class.
```java
class Employee {
    private String name;
    public int age;

    public Employee() {
    }

    public void work() {
    }

    private void calculateSalary() {
    }
}
```
#### Get the class name
```java
Class<?> clazz = Employee.class;

System.out.println(clazz.getName());
System.out.println(clazz.getSimpleName());
```
- getName() returns the fully qualified class name.
- getSimpleName() returns only the class name without its package.

#### Check class properties
```java
System.out.println(clazz.isInterface());
System.out.println(clazz.isEnum());
System.out.println(clazz.isArray());
System.out.println(clazz.isPrimitive());
System.out.println(clazz.getSuperclass());
```
These methods help determine what kind of type you are inspecting.

Other useful methods include:
```java
clazz.getModifiers();
clazz.getPackageName();
clazz.getInterfaces();
clazz.isAnnotation();
clazz.isRecord();
```
getModifiers() returns modifier information as an integer. we need to use the Modifier utility class to interpret it:
```java
import java.lang.reflect.Modifier;

int modifiers = clazz.getModifiers();

System.out.println(Modifier.isPublic(modifiers));
System.out.println(Modifier.isFinal(modifiers));
```

### Inspecting constructors
Reflection allows you to inspect a class's constructors and create objects dynamically

Consider:
```java
class Employee {
    private String name;
    private int age;

    public Employee() {
    }

    public Employee(String name) {
        this.name = name;
    }

    private Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```
#### getConstructors()
Returns only public constructors.

```java
Constructor<?>[] constructors = Employee.class.getConstructors();
```

#### getDeclaredConstructors()
Returns all constructors declared in the class, including private ones.

```java
Constructor<?>[] constructors = Employee.class.getDeclaredConstructors();
```

#### Get a specific constructor

```java
Constructor<?> constructor = Employee.class.getConstructor(String.class);
```
This finds the public constructor accepting a String.

For a private constructor, use:
```java
Constructor<?> constructor = Employee.class.getDeclaredConstructor(String.class, int.class);
```
Remember:
- getConstructor() searches for a public constructor.
- getDeclaredConstructor() can find a constructor with any access modifier declared in that class.
- Both methods accept parameter types, not parameter values.

#### Create an object using a constructor
```java
Constructor<?> constructor =
        Employee.class.getConstructor(String.class);

Object employee = constructor.newInstance("Alice");
```
This dynamically creates an Employee object.

#### What about private constructors?
We can discover a private constructor using getDeclaredConstructor().

We may attempt to make it accessible:
```java
Constructor<?> constructor = Employee.class.getDeclaredConstructor(String.class, int.class);

constructor.setAccessible(true);

Object employee = constructor.newInstance("Alice", 30);
```
However, setAccessible(true) is not guaranteed to work in every situation. J
ava module boundaries and access restrictions can prevent deep reflection.

### Inspecting fields
Reflection can inspect and access fields, including private fields.

Consider:
```java
class Employee {
    private String name = "Alice";
    public int age = 30;
}
```
#### getFields()
Returns public fields, including inherited public fields.
```java
Field[] fields = Employee.class.getFields();
```

#### getDeclaredFields()
Returns all fields declared directly in the class, regardless of access modifier.
```java
Field[] fields = Employee.class.getDeclaredFields();
```

#### Get a specific field
```java
Field field = Employee.class.getDeclaredField("name");
```

#### Read a private field
```java
Employee employee = new Employee();

Field field = Employee.class.getDeclaredField("name");

field.setAccessible(true);

Object value = field.get(employee);

System.out.println(value); //Alice
```

#### Modify a private field
```java
field.set(employee, "Bob");

System.out.println(field.get(employee)); //Bob
```
Here, Reflection accesses and modifies a private field.

Important: Private access through Reflection is subject to Java access checks and module restrictions. Also, final fields have additional restrictions; 
lets do not assume that every final field can safely be modified through Reflection.

### Advantages of Reflection
1. Dynamic class discovery: Classes can be loaded using their names at runtime.
2. Dynamic object creation: Objects can be instantiated using discovered constructors.
3. Dynamic method invocation: Methods can be invoked without directly calling them in source code.
4. Framework development: Useful for dependency injection, ORM frameworks, testing frameworks, and serializers.
5. Runtime inspection: Class metadata, annotations, fields, and methods can be inspected.


### Disadvantages and risks of Reflection
Reflection is powerful, but it should not be used everywhere.

- Performance overhead
   - Reflection can introduce additional overhead compared with ordinary direct method calls.
   - Modern JVMs can optimize some reflective operations, and performance varies by operation and JVM version. Still, avoid unnecessary reflective calls in performance-sensitive code.
- Breaks encapsulation
  - Normally, a private field is accessible only within its declaring class.
  - Reflection may allow access to private members when access checks can be suppressed.
  - This can weaken encapsulation and make code harder to maintain.
- Difficult debugging and maintenance
  - When methods and fields are accessed dynamically, it can be harder to trace where a method was called or where a field was modified.
- Security and module restrictions
  - Modern Java has stronger encapsulation through the module system.
  - Even when using setAccessible(true), access to certain members may be denied.
  - You should not treat Reflection as a universal mechanism for bypassing Java's access restrictions.

### Reflection versus normal Java access
| Feature | Normal Java Access | Reflection |
|---|---|---|
| When members are selected | Usually at compile time | Can be selected at runtime |
| Method invocation | Direct | Dynamic |
| Field access | Direct | Dynamic |
| Private members | Restricted by access rules | May be accessible with permitted deep reflection |
| Compile-time checking | Stronger | Weaker for string-based lookup |
| Performance | Usually faster | Can have additional overhead |
| Typical use | Application business logic | Frameworks and dynamic tools |

