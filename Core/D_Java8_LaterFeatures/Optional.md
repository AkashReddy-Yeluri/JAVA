## Optional Class

### Understanding Optional

`Optional` is a container object introduced in Java 8
(`java.util.Optional`) that may or may not contain a non-null value.

It is mainly used to represent a value that might be absent and to make
the absence explicit instead of returning null

It helps avoid NullPointerException and reduces explicit null checks.

It is commonly useful when:
- Searching for an employee by ID.
- Retrieving a value that may not exist.
- Handling missing configuration values.
- Chaining operations on potentially absent data.

### Why was Optional introduced?

Consider a method that searches for an employee:

``` java
public Employee findEmployeeById(int id) {
    // Returns null when no employee is found
    return null;
}
```

The caller must remember to check for null:
``` java
Employee employee = findEmployeeById(101);

if (employee != null) {
    System.out.println(employee.getName());
} else {
    System.out.println("Employee not found");
}
```

If the caller forgets the null check, accessing a method on the missing
employee can cause a `NullPointerException`.

Optional makes the possibility of absence explicit in the method's
return type:

``` java
public Optional<Employee> findEmployeeById(int id) {
    // Return Optional.of(employee) when found
    // Return Optional.empty() when not found
    return Optional.empty();
}
```

The caller can then use Optional's methods to handle both cases.

## Creating Optional Objects

There are three commonly used methods.

### 1. `Optional.of()`
Creates an Optional containing a non-null value.

``` java
Optional<String> name = Optional.of("Bob");

System.out.println(name);
```

Output:

``` text
Optional[Bob]
```

Important: Passing null to `Optional.of()` throws
NullPointerException

``` java
Optional<String> name = Optional.of(null); // NullPointerException
```

So, we need to use `Optional.of()` when we are certain the value is not null.

### 2. `Optional.ofNullable()`
Creates an Optional that may contain a value or may be empty.

``` java
String employeeName = null;

Optional<String> name = Optional.ofNullable(employeeName);

System.out.println(name);
```

Output:

``` text
Optional.empty
```

If the supplied value is non-null, it is wrapped inside Optional. If it
is null, an empty Optional is returned.

Use `ofNullable()` when the original value might be null.

### 3. `Optional.empty()`
Creates an empty Optional
``` java
Optional<String> name = Optional.empty();

System.out.println(name);
```

Output:
``` text
Optional.empty
```
Use it when there is no value to return.

### `of()` vs `ofNullable()` vs `empty()`

| Method              | Purpose                        | Behaviour with null           |
|---------------------|--------------------------------|-------------------------------|
| `of(value)`         | Wraps a known non-null value   | Throws `NullPointerException` |
| `ofNullable(value)` | Wraps a value that may be null | Returns empty Optional        |
| `empty()`           | Represents no value            | Creates empty Optional        |

## Checking and Retrieving Values

### 1. `isPresent()`
Checks whether a value is present.

``` java
Optional<String> name = Optional.of("Bob");

System.out.println(name.isPresent());
```

Output:
``` text
true
```
For an empty Optional, it returns false.

### 2. `isEmpty()` (Java 11)

Checks whether the Optional does not contain a value.

``` java
Optional<String> name = Optional.empty();

System.out.println(name.isEmpty());
```

Output:
``` text
true
```
isEmpty() was introduced in Java 11. In Java 8, we basically use `!isPresent()`

### 3. `get()`

Returns the contained value if present.

``` java
Optional<String> name = Optional.of("Bob");

String result = name.get();

System.out.println(result);
```

Output:
``` text
Bob
```

Calling `get()` on an empty Optional throws `NoSuchElementException`.

``` java
Optional<String> name = Optional.empty();

String result = name.get(); // NoSuchElementException
```
Important: Avoid calling `get()` without a safe way to handle the empty
case. Prefer methods such as `orElse()`, `orElseGet()` or
`orElseThrow()`.


## Providing Default Values

These methods return the contained value when present. Otherwise, they
provide an alternative.

### 1. `orElse()`
Returns the value if present; otherwise, returns the supplied default
value.

``` java
Optional<String> name = Optional.empty();

String result = name.orElse("Unknown");

System.out.println(result);
```

Output:
``` text
Unknown
```

The default expression is evaluated before the `orElse()` method is
called, even if the Optional already contains a value.

### 2. `orElseGet()`
Returns the value if present; otherwise, invokes a `Supplier` to
generate the default value.

``` java
Optional<String> name = Optional.empty();

String result = name.orElseGet(() -> "Unknown");

System.out.println(result);
```

Output:
``` text
Unknown
```
The Supplier is invoked only when the Optional is empty. This is lazy
evaluation.

### `orElse()` vs `orElseGet()`

Consider this method:

``` java
public static String generateDefaultName() {
    System.out.println("Generating default name");
    return "Unknown";
}
```

Using `orElse()`:

``` java
Optional<String> name = Optional.of("Bob");

String result = name.orElse(generateDefaultName());

System.out.println(result);
```

Output:
``` text
Generating default name
Bob
```

`generateDefaultName()` is executed even though the Optional already
contains "Bob"

Using `orElseGet()`:

``` java
Optional<String> name = Optional.of("Bob");

String result = name.orElseGet(() -> generateDefaultName());

System.out.println(result);
```

Output:
``` text
Bob
```

The default-generation method is not executed because the value is
present.

| Feature                                        | `orElse()`                   | `orElseGet()`                     |
|------------------------------------------------|------------------------------|-----------------------------------|
| Argument                                       | Direct value                 | Supplier                          |
| Evaluation                                     | Eager                        | Lazy                              |
| Default expression runs when value is present? | Yes                          | No                                |
| Best suited for                                | Simple, inexpensive defaults | Expensive or conditional defaults |

### 3. `orElseThrow()`
Returns the value if present; otherwise, throws an exception.

``` java
Optional<String> name = Optional.empty();

String result = name.orElseThrow();
```

The no-argument version throws NoSuchElementException when empty.

We can also provide a Supplier that creates a custom exception:

``` java
Optional<String> name = Optional.empty();

String result = name.orElseThrow(
        () -> new IllegalArgumentException("Employee name is missing")
);
```
This is useful when a missing value should be treated as an error.

## Transforming Optional Values

### 1. `map()`

Transforms the value inside Optional when it is present.

Assume an employee record:
``` java
class Employee {
    private String name;

    Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
```
Example:
``` java
Optional<Employee> employee = Optional.of(new Employee("Bob"));

Optional<String> employeeName = employee.map(Employee::getName);

System.out.println(employeeName);
```

Output:
``` text
Optional[Bob]
```
If the original Optional is empty, map() does not execute the mapping
function and returns an empty Optional.

If the mapping function returns null, the result is also an empty
Optional.

### 2. `flatMap()`

Transforms the value using a function that already returns an Optional,
without creating a nested Optional.

Example:
``` java
class Employee {
    private String name;

    Employee(String name) {
        this.name = name;
    }

    public Optional<String> getName() {
        return Optional.ofNullable(name);
    }
}
```

Using map():
``` java
Optional<Employee> employee =
        Optional.of(new Employee("Bob"));

Optional<Optional<String>> result =
        employee.map(Employee::getName);
```

The result is nested:
``` text
Optional<Optional<String>>
```

Using flatMap():
``` java
Optional<String> result =
        employee.flatMap(Employee::getName);
```

The result is:
``` text
Optional<String>
```
flatMap() avoids nested Optional objects by flattening the returned
Optional.

### map() vs flatMap()

| map()                                                      | flatMap()                                      |
|------------------------------------------------------------|------------------------------------------------|
| Transforms a value                                         | Transforms a value and flattens the result     |
| Mapping function returns a normal value                    | Mapping function returns an `Optional`         |
| Can produce nested Optional if the mapper returns Optional | Avoids nested Optional                         |
| Example: Employee to employee name                         | Example: Employee to Optional of employee name |

### 3. `filter()`

Keeps the value only if it satisfies a condition.
``` java
Optional<Integer> salary = Optional.of(75000);

Optional<Integer> result = salary.filter(value -> value >= 60000);

System.out.println(result);
```

Output:
``` text
Optional[75000]
```

If the condition is false, the result is empty:
``` java
Optional<Integer> salary = Optional.of(45000);

Optional<Integer> result = salary.filter(value -> value >= 60000);

System.out.println(result);
```

Output:
``` text
Optional.empty
```

If the original Optional is empty, filter() returns an empty Optional
without executing the predicate.

## Chaining Optional Operations

Optional methods can be chained to process a value without repeatedly
writing explicit null checks.

Suppose an employee may or may not have a department, and the department
may or may not have a manager.

``` java
Optional<String> managerName = employeeOptional
        .map(Employee::getDepartment)
        .flatMap(Department::getManager)
        .map(Employee::getName);
```

The flow is:

1.  Start with an Optional Employee.
2.  Retrieve the department if the employee exists.
3.  Retrieve the manager if the department has one.
4.  Retrieve the manager's name if the manager exists.
5.  If any stage produces an empty Optional, the remaining mapping operations are skipped and the final result is empty.

For this pattern, methods returning potentially absent values should use
Optional consistently, for example getManager() returning
`Optional<Employee>`

## Application-Level Example: Finding an Employee

``` java
import java.util.*;

class Employee {
    private int id;
    private String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class EmployeeService {
    private List<Employee> employees = Arrays.asList(
            new Employee(101, "Bob"),
            new Employee(102, "Alice"),
            new Employee(103, "Charlie")
    );

    public Optional<Employee> findEmployeeById(int id) {
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst();
    }
}

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        String employeeName = service.findEmployeeById(102)
                .map(Employee::getName)
                .orElse("Employee not found");

        System.out.println(employeeName);
    }
}
```

Output:
``` text
Alice
```

If the ID does not exist, the output is:
``` text
Employee not found
```

Here: 
- `findEmployeeById()` returns an Optional instead of null. 
- `map()` extracts the employee name when an employee is found. 
- `orElse()` provides a fallback when no employee is found.
