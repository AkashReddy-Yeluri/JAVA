## Wildcards

We learned how to restrict a type parameter using bounds, such as `<T extends Employee>`. Now we'll learn how to accept different parameterized types without needing to know their exact type.

### Why do we need wildcards?
Consider an application that processes employee salaries.
```java
class Employee {
    private final String name;

    Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Developer extends Employee {
    Developer(String name) {
        super(name);
    }
}

class Tester extends Employee {
    Tester(String name) {
        super(name);
    }
}
```

Suppose we write a method to print employee names:
```java
public static void printEmployees(List<Employee> employees) {
    for (Employee employee : employees) {
        System.out.println(employee.getName());
    }
}
```

Now try calling it with a list of developers:
```java
List<Developer> developers = new ArrayList<>();
developers.add(new Developer("Himawari"));

printEmployees(developers); // Compilation error
```

Why does this fail when Developer extends Employee?

Java generics are invariant. Even though Developer is a subtype of Employee, `List<Developer>` is not a subtype of `List<Employee>`.

If this were allowed, the method could do this:
```java
public static void addTester(List<Employee> employees) {
    employees.add(new Tester("Shiro"));
}
```
If we passed a `List<Developer>`, it could end up containing a Tester. Java prevents that type-safety violation at compile time.

Solution: wildcard

```java
public static void printEmployees(
        List<? extends Employee> employees) {

    for (Employee employee : employees) {
        System.out.println(employee.getName());
    }
}
```
Now all of these calls are valid:
```java
List<Employee> employees = new ArrayList<>();
List<Developer> developers = new ArrayList<>();
List<Tester> testers = new ArrayList<>();

printEmployees(employees);
printEmployees(developers);
printEmployees(testers);
```
The method can read each element as an Employee, regardless of which compatible list was passed

### Types of wildcards

| Wildcard               | Meaning                                          | Main purpose                          |
|------------------------|--------------------------------------------------|---------------------------------------|
| `<?>`                  | Unknown type                                     | Work without knowing the element type |
| `<? extends Employee>` | Unknown type that is `Employee` or a subtype     | Read values as `Employee`            |
| `<? super Developer>`  | Unknown type that is `Developer` or a supertype | Add `Developer` values safely         |

The question mark represents an unknown type, not Object. The compiler knows only what the bounds tell it about that unknown type.

### Unbounded wildcard — `<?>`
An unbounded wildcard accepts a parameterized type with any type argument.

example: batch processing

Suppose a reporting application needs to display the number of records in any batch, whether it contains invoices, employees, or payments.
```java
public static void printBatchSize(List<?> records) {
    System.out.println("Batch size: " + records.size());
}
```

Usage:
```java
List<String> invoices = List.of("INV101", "INV102");
List<Integer> paymentIds = List.of(101, 102, 103);

printBatchSize(invoices);   // Batch size: 2
printBatchSize(paymentIds); // Batch size: 3
```

What can we do with `List<?>`
```java
public static void inspect(List<?> records) {
    int size = records.size();
    boolean empty = records.isEmpty();

    Object first = records.get(0); // If list is non-empty

    records.remove(0); // Compiles; requires a mutable list
    records.clear();   // Compiles; requires a mutable list
}
```
We can read elements as Object because every possible reference type is an Object subtype

What can't we do?
```java
public static void addRecord(List<?> records) {
    records.add("INV101");          // Compilation error
    records.add(100);               // Compilation error
    records.add(new Employee("A")); // Compilation error

    records.add(null); // Compiles
}
```
The compiler doesn't know whether the actual list contains strings, integers, employees, or something else. It cannot safely accept any particular non-null value.

null is allowed by the type system, although the actual list implementation may reject it.

#### `List<?>` vs `List<Object>`
```java
List<String> names = new ArrayList<>();

List<?> unknown = names;       // Valid
List<Object> objects = names;  // Compilation error
```
`List<Object>` is a list whose element type is specifically Object. We can add a string, integer, or employee to it. `List<?>` refers to a list whose element type is unknown.


### Upper-bounded wildcard — `<? extends T>`
An upper bound restricts the unknown type to T or one of its subtypes.

```java
List<? extends Employee>
```

Possible arguments include:
```java
List<Employee>
List<Developer>
List<Tester>
```

Suppose every employee has a monthly salary. A payroll report should accept a list of any employee category.
```java
class Employee {
    private final String name;
    private final double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

class Developer extends Employee {
    Developer(String name, double salary) {
        super(name, salary);
    }
}

class Tester extends Employee {
    Tester(String name, double salary) {
        super(name, salary);
    }
}
```
For real financial calculations, prefer BigDecimal or integer minor units; here double keeps the example focused on generics.
```java
public static double calculateTotalSalary(
        List<? extends Employee> employees) {

    double total = 0;

    for (Employee employee : employees) {
        total += employee.getSalary();
    }

    return total;
}
```
Usage:
```java
List<Developer> developers = List.of(
        new Developer("Shin chan", 80000),
        new Developer("Himawari", 95000)
);

List<Tester> testers = List.of(
        new Tester("Shiro", 65000)
);

System.out.println(calculateTotalSalary(developers)); // 175000.0
System.out.println(calculateTotalSalary(testers));    // 65000.0
```
The method doesn't need to know the exact employee subtype because it only uses functionality defined by Employee.

Reading from an upper-bounded list
```java
public static void process(List<? extends Employee> employees) {
    Employee employee = employees.get(0); // Valid

    System.out.println(employee.getName());

    Developer developer = employees.get(0); // Compilation error
}
```
The list might contain testers rather than developers. Reading as Employee is safe; reading as Developer is not guaranteed to be safe.

Adding to an upper-bounded list

```java
public static void addEmployee(List<? extends Employee> employees) {
    employees.add(new Employee("A", 50000));  // Error
    employees.add(new Developer("B", 80000)); // Error
    employees.add(new Tester("C", 60000));    // Error

    employees.add(null); // Compiles
}
```

Why can't we add even an Employee?

The actual argument might be a `List<Developer>`. Adding a plain Employee or a Tester would violate its element type.

Even if we pass a `List<Developer>`, inside this method the compiler only knows the declared type `List<? extends Employee>`.

| Operation                      | Allowed?                      |
|--------------------------------|-------------------------------|
| Read as `Employee`             | Yes                           |
| Read as `Object`               | Yes                           |
| Read directly as `Developer`   | No                            |
| Add an `Employee`              | No                            |
| Add a `Developer`              | No                            |
| Add `null`                     | Yes, if implementation permits |
| Remove an element              | Yes, if mutable               |
| Clear the list                 | Yes, if mutable               |

### Lower-bounded wildcard — `<? super T>`
A lower bound restricts the unknown type to T or one of its supertypes.

```java
List<? super Developer>
```
Given Developer extends Employee, the following are valid:
```java
List<Developer> developers = new ArrayList<>();
List<Employee> employees = new ArrayList<>();
List<Object> objects = new ArrayList<>();

List<? super Developer> list1 = developers;
List<? super Developer> list2 = employees;
List<? super Developer> list3 = objects;
```
This is useful when a method needs to insert developers into a destination list that may hold developers or a broader category.

Application example: exporting newly hired developers

Suppose an onboarding service creates developer records. The caller might want to store them in a developer-specific list or a general employee list.
```java
public static void addNewDevelopers(
        List<? super Developer> destination) {

    destination.add(new Developer("Shin chan", 80000));
    destination.add(new Developer("Himawari", 90000));
}
```

Usage:
```java
List<Developer> developerList = new ArrayList<>();
List<Employee> employeeList = new ArrayList<>();
List<Object> objectList = new ArrayList<>();

addNewDevelopers(developerList);
addNewDevelopers(employeeList);
addNewDevelopers(objectList);
```
All three are valid because each list can safely accept a Developer.

What can we add?
```java
public static void addRecords(List<? super Developer> destination) {
    destination.add(new Developer("Shin chan", 80000)); // Valid
    destination.add(new SeniorDeveloper("Himawari", 95000)); // Valid

    destination.add(new Employee("Masao Sato", 60000)); // Error
    destination.add(new Tester("Shiro", 65000));   // Error
}
```
Here SeniorDeveloper would extend Developer. 
A list of developers can accept senior developers, but it cannot necessarily accept arbitrary employees or testers.

Reading from a lower-bounded list
```java
public static void inspect(List<? super Developer> employees) {
    Object value = employees.get(0); // Valid

    Developer developer = employees.get(0); // Error
    Employee employee = employees.get(0);   // Error
}
```

Why only Object?

The actual list might be a `List<Object>` containing a string, an integer, and a developer. 
The lower bound guarantees that the list can accept developers, not that every existing element is a developer or employee

| Operation                        | Allowed?          |
|----------------------------------|-------------------|
| Add `Developer`                  | Yes               |
| Add subtype of `Developer`       | Yes               |
| Add `Employee`                   | No                |
| Add `Tester`                     | No                |
| Read as `Object`                 | Yes               |
| Read as `Developer` without cast | No                |
| Remove or clear                  | Yes, if mutable   |


### Wildcard capture
Sometimes we want to perform an operation on an unknown type while preserving that same type.

Consider:
```java
public static void duplicateFirst(List<?> items) {
    items.set(0, items.get(0)); // Compilation error
}
```
Although it seems like we are putting the same element back, the compiler cannot use the unknown wildcard type in the required way here.

A generic helper can capture the unknown type:
```java
public static void keepFirst(List<?> items) {
    keepFirstHelper(items);
}

private static <T> void keepFirstHelper(List<T> items) {
    if (!items.isEmpty()) {
        T first = items.get(0);
        items.set(0, first);
    }
}
```
The helper gives the unknown element type a name, T, so the compiler can verify that the value read is compatible with the list.

A more useful example is swapping two elements:
```java
public static void swapFirstTwo(List<?> items) {
    swapHelper(items);
}

private static <T> void swapHelper(List<T> items) {
    if (items.size() < 2) {
        return;
    }

    T first = items.get(0);
    items.set(0, items.get(1));
    items.set(1, first);
}
```
This requires a list that supports set. Java already provides Collections.swap, but the example demonstrates how wildcard capture works.


### Common mistakes and interview traps

#### Mistake 1: Using extends with super in one wildcard
```java
List<? extends Employee super Developer> list; // Invalid
```
A wildcard can have an upper bound or a lower bound, not both.

#### Mistake 2: Using super for a named type parameter
```java
public static <T super Developer> void process(T item) {
    // Invalid
}
```
Named type parameters support upper bounds using extends, including interface bounds. Lower bounds are expressed through wildcards.

#### Mistake 3: Assuming extends means immutable
```java
public static void clear(List<? extends Employee> employees) {
    employees.clear(); // Compiles
}
```
The wildcard restricts which element values can be inserted; it does not make the list immutable. The operation can still fail at runtime if the list does not support removal.

#### Mistake 4: Confusing a wildcard with a generic type argument

```java
List<?> list = new ArrayList<String>(); // Valid

List<?> list = new ArrayList<?>(); // Invalid
```
A wildcard can be used in a reference type, but not as the type argument in an explicit constructor invocation. 
Use new ArrayList<>() when appropriate.

#### Mistake 5: Using a wildcard as a class or method type parameter declaration
```java
class Report<?> { } // Invalid

class Report<T> { } // Valid
```
Use T to declare a type parameter. Use ? as an unknown type argument in a parameterized type such as `List<?>`.

