## Wrapper classes 

[Remember this](../../Basics/B_IntroToJava/DataTypes.md#wrapper-classes) lets focus on that statement

Java has eight primitive data types.

These are the basic data types used to store values.

| Primitive | Example | Default Field Value |
|---|---|---|
| `byte` | `byte a = 10;` | `0` |
| `short` | `short a = 100;` | `0` |
| `int` | `int a = 1000;` | `0` |
| `long` | `long a = 10000L;` | `0L` |
| `float` | `float a = 10.5f;` | `0.0f` |
| `double` | `double a = 20.5;` | `0.0` |
| `char` | `char a = 'A';` | `'\u0000'` |
| `boolean` | `boolean a = true;` | `false` |

Remember:
- Primitive variables store primitive values directly.
- Primitive types are not objects.
- Primitive types cannot directly be used as generic type arguments.

For example:
```java
int age = 25;
double salary = 150000.50;
boolean isActive = true;
```
These are primitive variables.

But Java also provides corresponding classes for these primitive types.

These are called Wrapper Classes.

### What are Wrapper Classes
A wrapper class is a class that represents a primitive data type as an object.

In simple terms:

Wrapper classes allow us to work with primitive values as objects.

For example:
```java
int number = 100;
Integer numberObject = 100;
```
Here:
- int is a primitive data type.
- Integer is its corresponding wrapper class.
  
Similarly, Java provides wrapper classes for all eight primitive types.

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

Notice that most wrapper class names start with a capital letter and are similar to their primitive names.

One exception worth remembering is:

int → Integer
```java
int age = 25;
Integer employeeAge = 25;

char grade = 'A';
Character employeeGrade = 'A';

boolean active = true;
Boolean employeeActive = true;
```
#### Important characteristics
Wrapper classes:
- Are classes available in the java.lang package.
- Are objects.
- Are immutable.
- Can contain null references.
- Provide useful methods for conversion and comparison.

#### but why do we need Wrapper Classes?
If Java already has primitive types, why do we need wrapper classes?

Let's understand with a practical example.

Example: Using primitives with Collections
Suppose you want to store employee IDs in an ArrayList.

We may try:
```java
ArrayList<int> employeeIds = new ArrayList<>();
```
Compilation error

Why?

Because Java Collections work with objects, not primitive types.

So we need:
```java
ArrayList<Integer> employeeIds = new ArrayList<>();

employeeIds.add(101);
employeeIds.add(102);
employeeIds.add(103);
```
Now it works.

Here, Integer acts as the object representation of int.

Other reasons we use wrapper classes:
1. Collections and Generics require reference types.
2. Wrapper classes provide utility methods.
3. They allow null to represent the absence of a value.
4. They can be used wherever an object is required.

**_Practical application: Database operations_**

Consider an employee table:

| employee_id | manager_id |
|---|---|
| 101 | 10 |
| 102 | NULL |
| 103 | 12 |
Suppose manager_id can be NULL.

Using primitive int, we cannot represent NULL directly.

But using Integer, we can:
```java
Integer managerId = null;
```
This is particularly useful when working with Hibernate and database columns that allow NULL value

### What is Boxing?
(Nuvu nanu kottedhi kadhu)

Boxing means converting a primitive value into its corresponding wrapper object.

Example:
```java
int number = 100;

Integer numberObject = Integer.valueOf(number);
```
Here:
- number is an int.
- numberObject is an Integer.
- Integer.valueOf() converts the primitive value into a wrapper object.

This conversion is called Boxing.

### What is Unboxing?
Unboxing is the reverse of boxing.

It means converting a wrapper object into its corresponding primitive value.
```java
Integer numberObject = Integer.valueOf(100);

int number = numberObject.intValue();
```
Here:
- numberObject is an Integer object.
- number is an int primitive.
- intValue() extracts the primitive value.
  
This conversion is called Unboxing.

### What is Autoboxing?
In the previous examples, we explicitly used:
```java
Integer.valueOf(number);
```
But Java can perform this conversion automatically.

This automatic conversion is called Autoboxing.

Example:
```java
int number = 100;

Integer numberObject = number;
```
We didn't explicitly call Integer.valueOf().

Java automatically converts the primitive int into an Integer object.

Conceptually, the compiler handles it like:
```java
Integer numberObject = Integer.valueOf(number);
```
Another example
```java
public class Main {

    public static void main(String[] args) {

        int employeeId = 101;

        Integer employeeIdObject = employeeId;

        System.out.println(employeeIdObject); //101

    }
}
```
Remember: Autoboxing is automatic primitive-to-wrapper conversion.

### What is Auto-unboxing?
Similarly, Java automatically converts wrapper objects into primitive values.

This is called Auto-unboxing.

Example:
```java
Integer numberObject = 100;

int number = numberObject;
```
Java automatically performs the equivalent of:
```java
int number = numberObject.intValue();
```
Combined example
```java
public class Main {

    public static void main(String[] args) {

        // Autoboxing
        int number = 100;
        Integer numberObject = number;

        // Auto-unboxing
        int anotherNumber = numberObject;

        System.out.println(numberObject);
        System.out.println(anotherNumber);

    }
}
```
Output:
```text
100
100
```

#### Quick comparison
| Conversion | Meaning | Example |
|---|---|---|
| Boxing | Primitive → Wrapper | `Integer.valueOf(10)` |
| Unboxing | Wrapper → Primitive | `number.intValue()` |
| Autoboxing | Automatic primitive → Wrapper | `Integer a = 10;` |
| Auto-unboxing | Automatic Wrapper → Primitive | `int a = integerObject;` |


### Wrapper class conversion methods
Wrapper classes provide useful methods for converting values.

**_valueOf()_**

It converts a value into a wrapper object.
```java
Integer number = Integer.valueOf("100");
Double price = Double.valueOf("250.50");
Boolean active = Boolean.valueOf("true");
```
Notice that we can also pass strings.

**_Parsing methods_**

Parsing methods convert a String into a primitive value.
```java
int number = Integer.parseInt("100");

double price = Double.parseDouble("250.50");

long employeeId = Long.parseLong("10001");
```

Difference between valueOf() and parseInt()
```java
Integer number1 = Integer.valueOf("100");

int number2 = Integer.parseInt("100");
```
| Method | Return Type | Result |
|---|---|---|
| `Integer.valueOf()` | `Integer` | Wrapper object |
| `Integer.parseInt()` | `int` | Primitive value |

I**nterview tip**: valueOf() returns a wrapper object, whereas parseInt() returns a primitive integer.

**Note**: wrapper caching can mean valueOf() returns a previously cached object rather than creating a new object every time.

### Wrapper Class Caching
Let's understand with an example.
```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b);
System.out.println(a.equals(b));
```
Output:
```text
true
true
```
Why?

Because Java caches certain Integer objects.

For Integer, the guaranteed cache range is: `-128 to 127`

When we use autoboxing or Integer.valueOf() for values in this range, Java reuses cached instances.

Therefore:
```java
Integer a = 100;
Integer b = 100;
```
Both references can point to the same cached object.

What happens outside the cache range?
```java
Integer a = 200;
Integer b = 200;

System.out.println(a == b);
System.out.println(a.equals(b));
```
Output:
```text
false
true
```

Why?
- == compares object references.
- equals() compares the integer values.
- 200 is outside the guaranteed Integer cache range of `-128 to 127`, so these conversions typically produce distinct objects.

**Important**: Always use equals() when comparing wrapper object values.

The Integer cache range can be extended by certain JVM configurations, so we should not build application logic around assumptions outside the guaranteed range.

#### Does every wrapper class have caching?
Not all wrapper classes have the same caching behaviour.
- Byte: All possible byte values are cached.
- Short: At least -128 to 127.
- Integer: At least -128 to 127.
- Long: At least -128 to 127.
- Character: Characters from '\u0000' to '\u007f'.
- Boolean: TRUE and FALSE instances are reused.
- Float and Double: No equivalent mandatory value cache. 

### Wrapper classes are immutable
What does immutable mean?

An immutable object is an object whose internal state cannot be changed after it has been created.

Consider:
```java
Integer number = 100;

number = 200;
```
we might think the existing Integer object's value changed from 100 to 200.

But that's not what happens.

A new Integer value is obtained, and the reference variable is reassigned.

Conceptually:
```text
Initially
number → Integer object (100)

After number = 200
number → Integer object (200)

The original Integer object remains unchanged. It may become eligible for garbage collection if no other references point to it.
```

but but but....
```java
Integer number = 100;

number++;

System.out.println(number); //101
```

Why?

The increment operation involves unboxing, arithmetic, and boxing of the new result.

### NullPointerException during Auto-unboxing
Consider:
```java
Integer number = null;

int value = number;
```
What happens?`NullPointerException`

Why?

Because Java attempts to unbox the Integer reference.

Conceptually:
```java
int value = number.intValue();
```
But number is null.

we cannot call intValue() on a null reference.

Real-world example:

Suppose you're retrieving an employee's age from a database.
```java
Integer age = null;

if (age > 18) {
    System.out.println("Eligible");
}
```
This can throw a NullPointerException because age is automatically unboxed for the compariso

Correct approach
```java
Integer age = null;

if (age != null && age > 18) {
    System.out.println("Eligible");
}
```
Always check for null before performing operations that require unboxing.

#### Wrapper classes with Collections
Let's connect this topic with our previously studied Java Collections module.

Remember:

Collections cannot directly store primitives.

Example:
```java
ArrayList<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);
```
What happens when we write:
```java
numbers.add(10);
```
Java automatically performs autoboxing.
```java
numbers.add(Integer.valueOf(10));
```

Similarly:
```java
int number = numbers.get(0);
```
Java automatically unboxes the returned Integer.
```java
int number = numbers.get(0).intValue();
```
