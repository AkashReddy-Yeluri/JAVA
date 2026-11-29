## Methods

A method is a block of code that performs a specific task and can be executed whenever it is called.

Consider an application that calculates the total price of a product.

Without methods, we might repeat the same calculation in different places:
```java
public class ShoppingApplication {
    public static void main(String[] args) {

        int price1 = 500;
        int quantity1 = 2;
        int total1 = price1 * quantity1;

        System.out.println(total1);

        int price2 = 1000;
        int quantity2 = 3;
        int total2 = price2 * quantity2;

        System.out.println(total2);
    }
}
```
There is repeated logic.

Instead, we can create a method that calculates the total price.
```java
public class ShoppingApplication {

    static void calculateTotal(int price, int quantity) {
        int total = price * quantity;
        System.out.println("Total: " + total);
    }
}
```
and when we can call this method where ever is needed and can be called n number of times
```java

    public static void main(String[] args) {

        calculateTotal(500, 2);
        calculateTotal(1000, 3);
    }
```
O/p:
```text
Total: 1000
Total: 3000
```
Now the calculation is written only once and reused whenever needed.
#### Why Do We Need Methods?

| Benefit | Explanation |
|---|---|
| **Code Reusability** | Write logic once and use it multiple times |
| **Modularity** | Divide a large program into smaller, manageable tasks |
| **Readability** | Make code easier to understand and follow |
| **Maintainability** | Update logic in one place instead of modifying it everywhere |
| **Testing** | Test individual methods independently |
| **Abstraction** | Hide implementation details behind a meaningful method name |

Real-world example:

In an e-commerce application, we might have methods such as:
```text
loginUser();
calculateProductPrice();
applyDiscount();
validatePayment();
placeOrder();
sendOrderConfirmation();
```
Each method handles a specific responsibility.

### Method Syntax and Structure
```text
accessModifier static returnType methodName(parameters) {

    // Method body

    return value;
}
```
Not every method has all these elements. For example, static is optional, parameters are optional, and return depends on the return type.

### Components of a method

Consider:
```text
public static int calculateTotal(int price, int quantity) {

    int total = price * quantity;

    return total;
}
```
| Component | Meaning | Example |
|---|---|---|
| **Access Modifier** | Controls the visibility and accessibility of a method | `public`, `private`, `protected` |
| **static** | Makes it a class-level method that can be called without creating an object | `static` |
| **Return Type** | Specifies the type of value the method returns | `int`, `String`, `void` |
| **Method Name** | Identifies the method | `calculateTotal` |
| **Parameters** | Inputs accepted by the method | `int price, int quantity` |
| **Method Body** | Contains the implementation or logic of the method | `{ ... }` |
| **Return Statement** | Sends a result back to the caller | `return total;` |

Here:
- public – method can be accessed from other classes, subject to class accessibility.
- static – method belongs to the class rather than an instance.
- int – method returns an integer.
- calculateTotal – method name.
- int price, int quantity – parameters.
- int total = price * quantity – method logic.
- return total – sends the calculated value back.
![img.png](MethodCalling.png)

### Parameters and Arguments
Parameters and arguments are often confused, but they are not the same.

#### What are parameters?
Parameters are variables declared in a method definition that receive input values when the method is called.

Example:
```text
public static void greet(String name) {
    System.out.println("Hello " + name);
}
```
Here, String name is a parameter.

#### What are arguments?
Arguments are the actual values supplied when calling a method.

Example:
```text
greet("Chelli");
```
Here, "Chelli" is the argument.

### Types of Methods Based on Parameters and Return Values
Methods can be classified into four common categories based on whether they accept parameters and return values.
![img.png](TypesOfMethods.png)

#### Type 1: No parameters and no return value
The method does not accept any input and does not return a result.
```text
public static void displayMessage() {
    System.out.println("Welcome to Java!");
}
```
Calling:`displayMessage();` will give o/p `Welcome to Java!`

#### Type 2: Parameters but no return value
The method accepts input but does not return a result.
```text
public static void addName(String name) {
    System.out.println("Added " + name);
}
```
Calling `addName("Test")` will give o/p `Added Test`

#### Type 3: No parameters but returns a value
The method does not accept input but returns a result.
```text
public static double getTaxRate() {
    return 0.18;
}
```
Calling `System.out.println(getTaxRate());` will give o/p `0.18`

#### Type 4: Parameters and returns a value
The method accepts input, processes it, and returns the result.
```text
public static double calculateFinalPrice(
        double productPrice,
        double taxRate) {

    double taxAmount = productPrice * taxRate;

    return productPrice + taxAmount;
}
```
Calling `System.out.println(calculateFinalPrice(1000, 0.18));` will give o/p `1180.0`

### Return Types in Java
A return type specifies the type of value a method sends back to the caller.

Java methods can return:
- Primitive values
- Reference values (objects, arrays, Strings, etc.)
- No value (void)

#### A. Primitive return types
A method can return any primitive type.

Example: int
```text
public static int getEmployeeCount() {

    return 25;
}
```

Example: double
```text
public static double calculateDiscount(double price) {

    return price * 0.10;
}
```

#### B. Object return type
A method can also return an object.

Example:
```java
class Employee {

    String name;
    double salary;
}

public class EmployeeService {

    public static Employee getEmployee() {

        Employee employee = new Employee();

        employee.name = "Sample";
        employee.salary = 60000;

        return employee;
    }

    public static void main(String[] args) {

        Employee employee = getEmployee();

        System.out.println(employee.name); //Sample
        System.out.println(employee.salary); //60000
    }
}
```
The method returns an Employee object reference.

#### C. Void return type
void means the method does not return a value.
```java
public static void displaySalary(double salary) {

    System.out.println("Salary: " + salary);
}
```
This method performs an action but does not send a result back to the caller.

### Varargs: Variable Number of Arguments
Java allows a method to accept a variable number of arguments using varargs (...).

This is useful when we do not know how many values the caller will provide.

Syntax: 
```text
returnType methodName(dataType... variableName) {
    // Method body
}
```
Example:

Suppose the user want to calculate the total price of multiple products.
```java
public class ShoppingCart {

    public static int calculateTotal(int... prices) {

        int total = 0;

        for (int price : prices) {
            total += price;
        }

        return total;
    }

    public static void main(String[] args) {

        System.out.println(calculateTotal(100, 200)); //300
        System.out.println(calculateTotal(100, 200, 300)); //600
        System.out.println(calculateTotal(100, 200, 300, 400)); //1000
    }
}
```
Here, prices behaves like an array inside the method.

Important varargs rules
1. A method can have only one varargs parameter.
2. The varargs parameter must be the last parameter. // `display(int... numbers, String name)` is invalid
3. You can pass zero or more arguments to it.
4. A varargs method can be overloaded, but some overload combinations can become ambiguous.
