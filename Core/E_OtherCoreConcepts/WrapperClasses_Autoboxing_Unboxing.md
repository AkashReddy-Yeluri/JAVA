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












