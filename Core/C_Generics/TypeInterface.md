## Type inference

Lets take an example:
```java
List<String> employeeNames = new ArrayList<>();
```
Ever wonder how does Java know that ArrayList should contain String values when we haven't explicitly written `ArrayList<String>`?

That's where type inference comes in.

### What is type inference?
Type inference is the process by which the Java compiler determines the appropriate types from the surrounding code, without requiring the programmer to explicitly specify every type.

It happens primarily at compile time, not at runtime.

Without type inference
```java
List<String> employeeNames = new ArrayList<String>();
```
With type inference
```java
List<String> employeeNames = new ArrayList<>();
```
Both declarations are valid and provide the same type safety.

The compiler uses the context of the expression to determine the appropriate type argument.

Why is it useful?
- Reduces repetitive code.
- Improves readability.
- Preserves compile-time type safety.
- Makes generic methods easier to use.
- Helps when working with complex generic types and lambda expressions.

### Diamond operator (<>)
The diamond operator was introduced in Java 7 to simplify generic object creation.

Traditional approach
```java
Map<String, List<Employee>> employeesByDepartment = new HashMap<String, List<Employee>>();
```

Using the diamond operator
```java
Map<String, List<Employee>> employeesByDepartment = new HashMap<>();
```
The compiler infers the type arguments for HashMap from the assignment context

More examples
```java
List<Integer> employeeIds = new ArrayList<>();

Set<String> departmentCodes = new HashSet<>();

Map<Long, Employee> employeeDirectory = new HashMap<>();

Queue<Employee> pendingApprovals = new LinkedList<>();
```

#### diamond operator vs raw type
```java
List<String> names = new ArrayList<>(); // Correct

List<String> names = new ArrayList();   // Unchecked warning
```
These are not equivalent.

| Declaration                | Meaning                                                 |
|----------------------------|---------------------------------------------------------|
| `new ArrayList<String>()`  | Explicit type argument                                  |
| `new ArrayList<>()`        | Compiler infers the type argument                      |
| `new ArrayList()`          | Raw type; loses generic type checking at that boundary  |

The diamond operator does not remove generics. It simply lets the compiler infer the type argument.

### Type inference in generic methods
Consider a generic method that returns the first element of a list.
```java
public static <T> T getFirst(List<T> items) {
    if (items.isEmpty()) {
        throw new IllegalArgumentException("List is empty");
    }

    return items.get(0);
}
```

Explicit type argument
```java
List<String> names = List.of("Alice", "Bob");

String firstName = EmployeeUtils.<String>getFirst(names);
```

Inferred type argument
```java
String firstName = EmployeeUtils.getFirst(names);
```
The compiler determines that T is String from the argument `List<String>` and the surrounding context.

We can reuse the same method for different types:
```java
List<Integer> ids = List.of(101, 102, 103);
Integer firstId = EmployeeUtils.getFirst(ids);

List<Employee> employees = List.of(
        new Employee("Alice"),
        new Employee("Bob")
);

Employee firstEmployee = EmployeeUtils.getFirst(employees);
```

| Method call                 | Inferred `T` |
|-----------------------------|--------------|
| `getFirst(List<String>)`   | `String`     |
| `getFirst(List<Integer>)`  | `Integer`    |
| `getFirst(List<Employee>)` | `Employee`   |

This is one of the main reasons generic methods are convenient to use.

### How the compiler infers types
The compiler considers constraints from the method arguments, declared bounds, and, where applicable, the expected return type.

For example:
```java
public static <T> T choose(T first, T second) {
    return first;
}
```
```java
String department = choose("Engineering", "Civil");
```
Both arguments are strings, and the result is assigned to a String, so the compiler can infer T as String.

Now consider:
```java
Number value = choose(10, 20.5);
```
The arguments are boxed to Integer and Double. The compiler finds a common type compatible with both arguments and the Number assignment. The inferred type can be more specific than Number, including an intersection type. You don't need to name it to use the result as a Number.

But this fails:
```java
String value = choose(10, 20.5); // Compilation error
```
No type satisfies both the argument requirements and the expected String result.

