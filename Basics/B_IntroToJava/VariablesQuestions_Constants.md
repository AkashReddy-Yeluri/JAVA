Q1. What will be the o/p
```java
public class Main {
    public static void main(String[] args) {
        int streetNo = 10;
    }

    void display() {
        System.out.println(streetNo);
    }
}
```
Answer:Compilation error

Explanation:
Because streetNo is declared inside main(). It cannot be accessed directly from the display() method.
Each method has its own local scope


Q2: What happens if a local variable is declared and try to use it without initializing it ?
```java
public class Main {

    public static void main(String[] args) {

        int age;

        System.out.println(age);
    }
}
```

Answer:
Compilation Error

Explanation:

Java does not automatically assign default values to local variables. It must assign a value before reading them.
However, instance and static variables receive default values

Q.3: Difference Between Local, Instance and Static Variables

Answer:

| Feature | Local Variable | Instance Variable | Static Variable |
|---|---|---|---|
| **Declaration** | Inside method, block or constructor | Inside class, outside methods | Inside class with `static` keyword |
| **Belongs to** | Execution context | Object | Class |
| **Requires object?** | No | Yes, for instance access | No |
| **Default value** | No | Yes | Yes |
| **Shared among objects?** | No | No | Yes |
| **Lifetime** | During execution of its declaring context | Associated with the object's lifetime | While the class remains loaded |
| **Memory association** | Local execution frame or JVM-managed storage | Part of object state | Class-level runtime storage |
| **Access** | Within its scope | Through object or instance context | Through class name |


Q.4: Can a local variable and instance variable have the same name?

Answer: Yes, this is called variable shadowing 

Example:
```java
class Employee {

    int rollNo = 30;
    void display() {
        int rollNo = 25;
        System.out.println(rollNo); //25
        System.out.println(this.rollNo); //30
    }
}
```
Explanation:
- age refers to the local variable.
- this.age refers to the instance variable of the current object.

The local variable shadows the instance variable within its scope.


Q.5: Can a static method directly access an instance variable?

Answer: No, A static method has no implicit current object (this). It needs an object reference.

Q.6: Can a final ArrayList be modified?

Answer: Yes

```java
final ArrayList<String> names = new ArrayList<>();
names.add("Yaashi");
names.add("Karthik"); // Allowed

// names = new ArrayList<>(); // Error
```

Q; Does final make an object immutable?

Answer: No. final prevents reassignment of the reference. If the object is mutable, its internal state can still change.
```java
public class Main {

    public static void main(String[] args) {

        final StringBuilder salary = new StringBuilder("30000");
        // Modifying the existing object
        salary.replace(0, salary.length(), "40000");
    }
}
```
Explanation:
- salary is declared as final, so it cannot refer to another object.
- StringBuilder is mutable, so its contents can be modified.
- replace() changes the content of the existing object.
- We modified the object, not the reference.
- What is not allowed? `salary = new StringBuilder("50000");` //Trying to assign a new object
