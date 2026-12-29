## Stream Results

#### Understanding stream results
A Stream pipeline generally consists of three stages:
1. Source: Where the data comes from.
2. Intermediate operations: Transform or filter the data.
3. Terminal operation: Produces a result or performs an action.

For example:
```java
List<Integer> numbers = Arrays.asList(10, 20, 30, 40);

List<Integer> result = numbers.stream()
        .filter(number -> number >= 20)
        .map(number -> number * 2)
        .collect(Collectors.toList());

System.out.println(result);
```

Output:
```text
[40, 60, 80]
```
Here:
- stream() creates the stream.
- filter() selects elements.
- map() transforms elements.
- collect() produces the final list.

Note: Terminal operations consume the stream. Once a terminal operation has been executed, that stream cannot be reused.

We already read about reduce(), collect() and foreach() in [Stream API](StreamAPI.md#some-of-the-common-terminal-operations) lets revise/ revisit them again

### reduce() – Combine elements into a single result
#### What is reduce()?
reduce() combines stream elements into a single result by repeatedly applying an operation.

It is useful when you need to calculate:
- Sum of numbers.
- Product of numbers.
- Maximum or minimum value.
- Combined strings.
- A custom aggregate result.

Unlike collect(), which is commonly used to accumulate elements into mutable containers, reduce() is designed for combining values into a single result.

### collect() – Collect elements into a result container
#### What is collect()?
collect() is a terminal operation used to accumulate stream elements into a result container.

Common examples:
- Collect elements into a List.
- Collect unique elements into a Set.
- Create a Map.
- Join strings.
- Build custom result objects.

Example: Employee salary processing

Imagine a company has 4 employees(china company)
```java
import java.util.*;
import java.util.stream.*;

class Employee {
    private String name;
    private int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + salary;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("John", 30000),
            new Employee("David", 40000),
            new Employee("Smith", 50000),
            new Employee("Alex", 60000)
        );
    }
}
```
Now the company wants to perform two operations:

Get a list of employees whose salary is greater than 35,000.

Calculate the total salary of all employees.

Let's solve both using the Stream API.

1. Using collect() – Get a list of employees
```java
List<Employee> result = employees.stream()
        .filter(e -> e.getSalary() > 35000)
        .collect(Collectors.toList());

result.forEach(System.out::println);
```
O/p:
```text
David - 40000
Smith - 50000
Alex - 60000
```
What happens internally?
![img.png](CollectExample.png)
Here, collect() accumulates the filtered employees into a new List.

2. Using reduce() – Calculate total salary

Now the company wants to calculate the total salary paid to all employees.
```java
int totalSalary = employees.stream()
        .map(Employee::getSalary)
        .reduce(0, (a, b) -> a + b);

System.out.println(totalSalary);
```
O/p:
```text
180000
```
What happens internally?

First, map() converts Employee objects into salary values.
![img.png](ReduceExample.png)
Here:
- 0 is the initial value.
- a represents the accumulated sum.
- b represents the current salary.
- a + b combines the values.

#### Can we calculate total salary using collect() too?
Yes!
```java
int totalSalary = employees.stream()
        .collect(Collectors.summingInt(Employee::getSalary));

System.out.println(totalSalary); // 180000
```

### reduce() vs collect()

| `reduce()`                             | `collect()`                                  |
|----------------------------------------|----------------------------------------------|
| Combines elements into a single result | Accumulates elements into a result container |
| Designed for reduction                 | Designed for mutable accumulation            |
| Commonly uses immutable values         | Commonly uses mutable containers             |
| Returns a value or Optional            | Returns the collected result                 |
| Example: Sum of prices                 | Example: List of products                    |

### forEach() – Perform an action on each element
#### What is forEach()?
forEach() is a terminal operation that performs an action for every element in a stream.

Method signature:
```java
void forEach(Consumer<? super T> action);
```

Example: Print product names
```java
products.stream()
.forEach(System.out::println);
```
O/p:
```text
Laptop
Mouse
Keyboard
Monitor
```

Example: Update an external system or log information
```java
orders.stream()
        .filter(Order::isPaid)
        .forEach(order ->System.out.println("Processing order: " + order.getId()));
```
Here, the stream filters paid orders and performs printing action on each one

Important: forEach() is not meant to produce a collection or calculated value. If we need a result, consider collect(), reduce() or another terminal operation.

### What is a Collector?
A Collector is an object used by the Stream API to accumulate stream elements into a final result.

It is commonly used with the collect() terminal operation.

For example, suppose an application stores employee records and we need to:
- Convert employee names into a list.
- Store unique department names in a set.
- Group employees by department.
- Count employees in each department.
- Calculate the average salary.
- Create a map of employee IDs and names.
  
Collectors provide ready-made ways to perform these operations.

Reference Syntax:
```java
List<String> names = employees.stream()
        .map(Employee::getName)
        .collect(Collectors.toList());
```
Here:

| Part                  | Purpose                           |
|-----------------------|-----------------------------------|
| `employees.stream()`  | Creates a stream                  |
| `map()`               | Extracts employee names           |
| `collect()`           | Performs the collection operation |
| `Collectors.toList()` | Collects names into a List        |

Important: collect() is a terminal operation, while Collectors is a utility class containing predefined collector implementations.

### Basic Collectors
1. toList()

Collects stream elements into a List.
```java
List<String> names = employees.stream()
        .map(Employee::getName)
        .collect(Collectors.toList());
```
Use case: Creating a list of employee names from employee records.

Important: Collectors.toList() does not guarantee a particular List implementation or mutability contract.

2. toSet()

Collects elements into a Set, removing duplicates.
```java
Set<String> departments = employees.stream()
        .map(Employee::getDepartment)
        .collect(Collectors.toSet());
```
Use case: Getting unique department names.

3. toCollection()

Collects elements into a specific collection implementation.
```java
LinkedList<String> names = employees.stream()
        .map(Employee::getName)
        .collect(Collectors.toCollection(LinkedList::new));
```
Unlike toList() and toSet(), this allows us to specify the collection type

4. joining()

Combines String elements into a single String.
```java
String names = employees.stream()
        .map(Employee::getName)
        .collect(Collectors.joining(", "));
```
Example output:
```text
Bob, Alice, Charlie
```

5. toMap()

Converts stream elements into a Map.
```java
Map<Integer, String> employeeMap = employees.stream()
        .collect(Collectors.toMap(
                Employee::getId,
                Employee::getName
        ));
```
o/p
```text
{
    101=Bob,
    102=Alice,
    103=Charlie
}
```
The first function provides the Map key, and the second provides the Map value.

6. counting()
   
Counts the number of elements
```java
long count = employees.stream()
        .collect(Collectors.counting());
```
Equivalent to:
```java
long count = employees.stream().count();
```
counting() becomes particularly useful as a downstream collector when grouping elements

### Advance Collectors

we covered it in [Advance Collectors](AdvanceCollectors.md#advance-collectors-in-java)

