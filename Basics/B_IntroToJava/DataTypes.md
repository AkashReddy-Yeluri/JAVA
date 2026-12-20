# Data Types:

* A data type specifies the type of value a variable can store and the operations that can be performed on that value.
* To be more accurate it's not only for variable its for constants, method parameters, return types also
* The data type tells the compiler about the type of data to be stored and the required memory.
* This makes Java a statically typed language. This means variable types are checked at compile time.

### Types of Data Types

Java data types are broadly classified into two categories.

| Category           | Types                                                |
|--------------------|------------------------------------------------------|
| **Primitive**      | byte, short, int, long, float, double, char, boolean |
| **Non-Primitive**  | Strings, Arrays, Classes, Interfaces, Enums, Records |

### Primitive data types

Primitive data types are the eight built-in types provided by Java.These data types store simple values directly in memory, each of them has a fixed size and range.

1. Integer data types

    Integer types are used to store whole numbers without decimal portions.

   | Data Type | Size | Range |
   |---|---|---|
   | `byte` | 8 bits | -128 to 127 |
   | `short` | 16 bits | -32,768 to 32,767 |
   | `int` | 32 bits | -2³¹ to 2³¹ - 1 |
   | `long` | 64 bits | -2⁶³ to 2⁶³ - 1 |

    Example:
```java
   byte age = 25;
   short year = 2026;
   int salary = 50000;
   long population = 8000000000L;
```

Important points:
- int is the default choice for most whole-number calculations.
- long is used when the value exceeds the int range.
- L or l indicates a long literal. Prefer uppercase L.
- Integer overflow does not automatically throw an exception.

2. Floating-point data types

   Used to store decimal numbers

   | Data Type | Size | Approximate Precision |
   |---|---|---|
   | `float` | 32 bits | 6–7 decimal digits |
   | `double` | 64 bits | 15–16 decimal digits |
    
    Example:
```java
float percentage = 85.5f;
double salary = 100000.75;
```
Important points:
- double is the default type for decimal literals.
- Use f or F for float literals.
- double is generally preferred for ordinary decimal calculations.
- Floating-point calculations can have precision errors.
- For financial calculations requiring decimal accuracy, use BigDecimal.

3. Character data type

   The char data type stores a single UTF-16 code unit(16-bit size).
    
Example:
```java
char grade = 'A';
char symbol = '$';
char digit = '5';
```

4. Boolean data type

    The boolean data type stores only two possible values (true/false)

Example:
```java
boolean isLoggedIn = true;
boolean isEligibleToPrint = false;
```
Note: java does not allow 0 and 1 as boolean values;


### Non-primitive data types

These are also known as reference data types because these data types store objects or references(memory addresses) to objects rather than actual values,

Note: Non-primitive data types start with Upper-case whereas primitive data types start with lower-case

Note: Primitive types always hold a value, whereas non-primitive types can be null

1. String

    String represents a sequence of characters(text) enclosed in double quotes.

    Why do we need String?

    Imagine we are developing an employee management application

    we need to store details like name, email, department address and these values contain text so we use String 

Example:

```java
public class Employee {
    public static void main(String[] args) {

        String employeeName = "Test";
        String email = "Test@gmail.com";
        String department = "Development";
        String address = "Chennai";

        System.out.println(employeeName);
        System.out.println(email);
        System.out.println(department);
        System.out.println(address);
    }
}
```
o/p
```text
Test
Test@gmail.com
Development
Chennai
```
#### Important characteristics of String
1. String is immutable

Immutable means once a String object is created in memory its value cannot be changed.

Example:
```java
String name = "FirstName";

name.concat(" LastName"); // Creates "FirstName LastName" in memory, but nothing points to it

System.out.println(name);
```

O/p:
```text
FirstName // variable name is still point to original object as new memory is not been pointed
```

Why didn't it print FirstName LastName?

because concat() crates a new String rather than modifying the original String.

To retain new value:
```java
name = name.concat(" LastName"); // Now it reassigns the variable name to point to the new object
```
2. String provides built-in methods

### Commonly Used String Methods

| Method | Purpose | Example |
|---|---|---|
| `length()` | Returns the number of characters | `"Java".length()` → `4` |
| `toUpperCase()` | Converts to uppercase | `"java".toUpperCase()` → `"JAVA"` |
| `toLowerCase()` | Converts to lowercase | `"JAVA".toLowerCase()` → `"java"` |
| `charAt()` | Returns character at a specified index | `"Java".charAt(0)` → `'J'` |
| `substring()` | Extracts part of a String | `"Java".substring(1)` → `"ava"` |
| `equals()` | Compares String content | `"Java".equals("Java")` → `true` |
| `equalsIgnoreCase()` | Compares content ignoring case | `"Java".equalsIgnoreCase("JAVA")` → `true` |
| `contains()` | Checks whether text exists | `"Java".contains("av")` → `true` |
| `trim()` | Removes leading and trailing whitespace (characters <= U+0020) | `" Java ".trim()` → `"Java"` |
| `strip()` | Removes leading and trailing Unicode whitespace | `" Java ".strip()` → `"Java"` |
| `isEmpty()` | Checks whether String length is zero | `"".isEmpty()` → `true` |
| `isBlank()` | Checks whether String is empty or contains only whitespace | `"   ".isBlank()` → `true` |
| `startsWith()` | Checks whether String starts with given text | `"Java".startsWith("Ja")` → `true` |
| `endsWith()` | Checks whether String ends with given text | `"Java".endsWith("va")` → `true` |
| `indexOf()` | Returns the first occurrence index | `"Java".indexOf('a')` → `1` |
| `lastIndexOf()` | Returns the last occurrence index | `"Java".lastIndexOf('a')` → `3` |
| `replace()` | Replaces characters or text | `"Java".replace('a', 'o')` → `"Jovo"` |
| `replaceAll()` | Replaces text matching a regular expression | `"Java123".replaceAll("\\d", "")` → `"Java"` |
| `replaceFirst()` | Replaces the first regex match | `"Java123".replaceFirst("\\d", "")` → `"Java23"` |
| `concat()` | Joins two Strings | `"Java".concat(" Developer")` → `"Java Developer"` |
| `split()` | Splits String into an array | `"Java,Python".split(",")` → `["Java", "Python"]` |
| `compareTo()` | Compares Strings lexicographically | `"Apple".compareTo("Banana")` → `-1` |
| `compareToIgnoreCase()` | Compares Strings ignoring case | `"java".compareToIgnoreCase("JAVA")` → `0` |
| `matches()` | Checks whether entire String matches a regex | `"123".matches("\\d+")` → `true` |
| `repeat()` | Repeats String a specified number of times | `"Hi".repeat(3)` → `"HiHiHi"` |
| `join()` | Joins multiple Strings using a delimiter | `String.join("-", "Java", "SQL")` → `"Java-SQL"` |
| `valueOf()` | Converts different data types into String | `String.valueOf(100)` → `"100"` |
| `toCharArray()` | Converts String into a character array | `"Java".toCharArray()` → `['J', 'a', 'v', 'a']` |
| `getBytes()` | Converts String into a byte array | `"Java".getBytes()` → byte array |
| `intern()` | Returns the canonical String from the String pool | `"Java".intern()` |
| `format()` | Creates a formatted String | `String.format("Age: %d", 25)` → `"Age: 25"` |
| `formatted()` | Formats the current String | `"Age: %d".formatted(25)` → `"Age: 25"` |

Note: String is not a primitive data type. It is a class in Java, it is a non-primitive(reference) data type defined by the built in java.lang.String class

2. Arrays

   Array is a non-primitive data type used to store multiple values of the same data type in a single variable

Why do we need arrays?

we have 5 employees and need to store their ages

Without an array, we might write:
```text
int age1 = 25;
int age2 = 28;
int age3 = 30;
int age4 = 26;
int age5 = 32;
```

This works, but imagine storing the ages of 1,000 employees. Creating 1,000 separate variables would be difficult to manage.

Instead, we can use an array.
```text
int[] ages = {25, 28, 30, 26, 32};
```

Now all five ages are stored in a single array variable.

How does an array work?

Each value in an array has a position called an index which starts from 0.
![img.png](ArrayExample.png)

```java
public class Main {
    public static void main(String[] args) {

        int[] ages = {25, 28, 30, 26, 32};

        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);

        System.out.println("Array length: " + ages.length);
    }
}
```
O/p:
```text
25
28
30
Array length: 5
```
Types of arrays
1. One-dimensional array

Stores elements in a single sequence.

int[] numbers = {10, 20, 30, 40};


2. Two-dimensional array

Stores elements in rows and columns.

For example, student marks in different subjects:
```java
int[][] marks = {
{80, 85, 90},
{70, 75, 80},
{90, 95, 85}
};
```
**Two-dimensional array visualization**

| Student | Subject 1 | Subject 2 | Subject 3 |
|---|---:|---:|---:|
| Student 1 | 80 | 85 | 90 |
| Student 2 | 70 | 75 | 80 |
| Student 3 | 90 | 95 | 85 |

Accessing elements:
```java
System.out.println(marks[0][0]); // 80
System.out.println(marks[1][2]); // 80
```

#### 3. Classes

   A class defines the properties (data) and behaviours (methods) that its objects can have

   
Real-life example: Swiggy Delivery Boy

Imagine we are running a food delivery company and want to hire multiple delivery boys.

Before assigning deliveries, we prepare a common delivery boy template.

The template defines:

Properties (Data):
- Name.
- Age.
- Delivery Partner ID.
- Vehicle number.
- Number of orders delivered.
- Current location.

Behaviours (Methods):
- acceptOrder() – Accepts a food order and starts the delivery.
- pickUpFood() – Collects food from the restaurant.
- deliverFood() – Delivers food to the customer's location.
- checkLocation() – Checks GPS every 2 minutes because Google Maps sometimes sends him through someone's backyard.
- callCustomer() – Calls the customer and asks for exact location
- takeBreak() – Takes a break after completing multiple deliveries.

Using the same template, we can create multiple delivery boys, each with different names, vehicle numbers, locations and delivery counts.

Similarly, in Java:
- Class = Swiggy Delivery Boy blueprint.
- Object = Actual delivery boy.
- Properties = Delivery boy details (name, age, vehicle number, etc.).
- Methods = Delivery boy activities (accepting orders, picking up food, delivering food, etc.).

Java example:

```java
class DeliveryBoy {

    // Properties (Data)
    String name;
    int age;
    String vehicleNumber;
    int ordersDelivered;

    // Behaviours (Methods)
    void acceptOrder() {
        System.out.println(name + " accepted a new order!");
    }

    void pickUpFood() {
        System.out.println(name + " picked up the food!");
    }

    void deliverFood() {
        System.out.println(name + " delivered the food!");
        ordersDelivered++;
    }

    void callCustomer() {
        System.out.println(name + " is calling the customer for the location!");
    }
}
```
What is an object?

An object is an instance of a class.

Creating multiple objects:
```java
public class Main {

    public static void main(String[] args) {

        // First object
        DeliveryBoy boy1 = new DeliveryBoy();
        boy1.name = "Naresh";
        boy1.age = 40;
        boy1.vehicleNumber = "TS09AB1234";

        // Second object
        DeliveryBoy boy2 = new DeliveryBoy();
        boy2.name = "Suresh";
        boy2.age = 43;
        boy2.vehicleNumber = "TS10CD5678";

        // Calling methods
        boy1.acceptOrder();
        boy1.pickUpFood();
        boy1.deliverFood();

        boy2.acceptOrder();
        boy2.callCustomer();
    }
}
```
Both objects are created using the same class, but they hold different information.

O/p:
```text
Naresh accepted a new order!
Naresh picked up the food!
Naresh delivered the food!
Suresh accepted a new order!
Suresh is calling the customer for the location!
```

Important characteristics of classes
1. A class is a blueprint for creating objects.
2. A class can contain variables and methods.
3. Multiple objects can be created from one class.
4. Objects can have different values for their instance variables.
5. Classes are fundamental to Object-Oriented Programming (OOP).
   
Point to Remember: In real-world Java development, we frequently create classes to represent employees, customers, products, orders, payments, and other entities.

4. Interfaces

   An interface in java is a blueprint of a class. It has static constants and abstract methods

   An interface is also known as a reference type in java that defines a contract that implementing classes must fulfil so we have to override all of its methods

   The interface in java is used to achieve abstraction

   The interface methods do not have a body/implementation - the body/logic is provided by the "implement" class

   Interface methods are by default abstract and public

   Interface attributes are by default public, static and final

   Interface cannot contain a constructor

Real-life example:
* Imagine you have a mobile phone charger.
* The charger follows a standard USB charging interface.
* Different mobile manufacturers can create their own chargers, but they follow the same standard so compatible devices can use them.
* The interface defines what must be supported, while the actual implementation can differ(differs the charging speed, voltage, design etc...).

Java Example:
* Let's assume we are developing a payment application which support UPI, Credit card Debit card payments.
* All payment methods should provide a way to make payment 
* So now to make it standard instead of writing individual/unrelated classes you have came up with a solution of defining a common interface 

Step 1: Create an interface
```java
interface Payment { //Payment is an interface
    void makePayment(double amount); //makePayment() is an abstract method
}
```
Step 2: Create implementing classes

UPI payment:
```java
class UpiPayment implements Payment {

    public void makePayment(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}
```
Credit card payment:
```java
class CreditCardPayment implements Payment {

    public void makePayment(double amount) {
        System.out.println("Paid using Credit Card: " + amount);
    }
}
```
Debit card payment:
```java
class DebitCardPayment implements Payment {

    public void makePayment(double amount) {
        System.out.println("Paid using Debit Card: " + amount);
    }
}
```
Step 3: Use the interface
```java
public class Main {

    public static void main(String[] args) {

        Payment payment1 = new UpiPayment();

        Payment payment2 = new CreditCardPayment();

       Payment payment3 = new DebitCardPayment();

       payment1.makePayment(1000);

        payment2.makePayment(2000);
        
        payment3.makePayment(3000);
    }
}
```
O/p:
```text
Paid using UPI: 1000.0
Paid using Credit Card: 2000.0
Paid using Debit Card: 3000.0
```
![img.png](InterfacePaymentExample.png)

Important characteristics of interfaces
1. Interfaces define contracts.
2. Classes use the implements keyword to implement interfaces.
3. Interfaces cannot be instantiated directly.
4. A class can implement multiple interfaces.
5. Interfaces can contain abstract methods, default methods, static methods and constants.
6. Interfaces are widely used to achieve abstraction and loose coupling.
   
Point to Remember: An interface defines what a class should do, while the implementing class defines how it should do it.

#### 5. Enums (Enumeration)

   An Enum is a special type in Java used to define a fixed set of predefined constants.

Imagine there is a requirement for developing an order management application.

An order can have only a few predefined statuses instead of storing these values as ordinary string we can define an enum (OrderStatus):
- PENDING
- CONFIRMED
- SHIPPED
- DELIVERED
- CANCELLED

Java example:

Step 1: Create an enum
```java
enum OrderStatus {
PENDING,
CONFIRMED,
SHIPPED,
DELIVERED,
CANCELLED
}
```
Here, OrderStatus is an enum containing five predefined constants.

Step 2: Use the enum
```java
public class Main {

    public static void main(String[] args) {

        OrderStatus status = OrderStatus.CONFIRMED;

        System.out.println(status);
    }
}
```
```text
Output:CONFIRMED
```

Another example:
```java
enum Day {
MONDAY,
TUESDAY,
WEDNESDAY,
THURSDAY,
FRIDAY,
SATURDAY,
SUNDAY
}
```
Using it:
```java
Day today = Day.MONDAY;

if (today == Day.MONDAY) {
System.out.println("Start of the working week");
}
```
```text
Output:Start of the working week
```
Why use enums instead of Strings?

Consider this:String status = "DELIVERD";

There is a spelling mistake in DELIVERD, but Java accepts it as a valid String.

With an enum:
OrderStatus status = OrderStatus.DELIVERD;


Java gives a compilation error because DELIVERD is not a defined enum constant.

This makes enums useful for preventing invalid values.

Important characteristics of enums
1. Enums represent a fixed set of constants.
2. They improve code readability.
3. They provide type safety.
4. Enum constants are written conventionally in uppercase.
5. Enums can have constructors, fields and methods.
6. An enum cannot be instantiated using new.

Good to Remember: When we have a fixed set of possible values, consider using an enum

6. Records (Modern Java)

A Record is a special kind of class introduced in Java 14 as a preview feature and finalized in Java 16. It is designed to represent data with less boilerplate code.

Why do we need records?
Imagine we have to store employee information:
- Employee ID
- Employee name
- Salary

Using a traditional class, we might need to write:
- Fields.
- Constructor.
- Getters.
- equals().
- hashCode().
- toString().

For simple data-carrying classes, this creates a lot of repetitive code.

Traditional class:
```java
class Employee {

    private final int id;
    private final String name;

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
```
Using record:
```java
record Employee(int id, String name) {
}
```
That's it! Java automatically provides:
- A canonical constructor.
- Accessor methods.
- equals().
- hashCode().
- toString().

How to use a record:
```java
public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee(101, "Yaashi");

        System.out.println(emp.id());
        System.out.println(emp.name());

        System.out.println(emp);
    }
}
```
O/p:
```text
101
Yaashi
Employee[id=101, name=Yaashi]
```
Notice : record accessors are called id() and name(), not getId() and getName()

Important characteristics of records
1. Records are special classes.
2. They are useful for storing data.
3. Their component fields are implicitly private final.
4. They automatically provide common methods.
5. Records cannot extend another class, but they can implement interfaces.
6. Records are shallowly immutable, meaning their component references cannot be reassigned, but referenced mutable objects may still change.
   
Good to Remember: Use records when there is a need of concise data carrier and don't need the flexibility of a traditional mutable class.

## Complete Comparison of Non-Primitive Data Types

| Type | Meaning | Real-World Example |
|---|---|---|
| **String** | Stores text | Employee name, email |
| **Array** | Stores multiple values of the same type | Employee ages, marks |
| **Class** | Blueprint for creating objects | Employee, Customer |
| **Interface** | Defines a contract for classes | Payment, Vehicle |
| **Enum** | Defines a fixed set of constants | Order status, Days |
| **Record** | Concise data-carrying class | Employee details, API response |

### Special Literals
#### Scientific notation
Java also supports scientific notation for floating-point literals.
* double number1 = 1.5e3;
* double number2 = 2.5E2;

Values:
- 1.5e3 means \(1.5 \times 10^3 = 1500\).
- 2.5E2 means \(2.5 \times 10^2 = 250\).

Both lowercase e and uppercase E are allowed.

#### Escape character literals
Java supports special characters using escape sequences.

| Escape Sequence | Meaning |
|---|---|
| `'\n'` | New line |
| `'\t'` | Tab |
| `'\b'` | Backspace |
| `'\r'` | Carriage return |
| `'\''` | Single quote |
| `'\"'` | Double quote |
| `'\\'` | Backslash |


### Wrapper classes

Every primitive type has a corresponding wrapper class.

| Primitive Data Type | Wrapper Class |
|---|---|
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `float` | `Float` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

Example:
```java
int amount = 12;          // Primitive type
Integer amount = 12;   // Wrapper class (object)
```

Java automatically converts between primitives and their corresponding wrapper objects using:
- Autoboxing: Primitive → Wrapper object.
- Unboxing: Wrapper object → Primitive.