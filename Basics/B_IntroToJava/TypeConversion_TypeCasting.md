## Type conversion & Type Casting
Type conversion and type casting are fundamental Java concepts. They explain how we convert a value from one data type to another.
example:
```java 
int salary = 30000;
double revisedSalary = salary;
System.out.println(revisedSalary); //30000.0
```
Here:
- salary is an int.
- revisedSalary is a double.
- Java automatically converts the integer value 30000 into the double value 30000.0.
  

Why does Java allow this?

Because double can represent a much wider range of values and fractional values than int.

Let's understand the different types of conversions:
1. Widening Conversion:
2. Narrowing Conversion:


### 1. Widening Conversion (Implicit conversion):

Widening conversion means converting a smaller data type into a larger data type.

In this conversion, Java generally performs the conversion automatically because the destination type can accommodate the source type's range

Example:
```java
public class Main {

    public static void main(String[] args) {
        int monthlySalary = 30000;
        double annualSalary = monthlySalary * 12;
        System.out.println(annualSalary); //360000.0
        ///Here, Java converts the integer result into a double when assigning it to annualSalary.
    }
}
```

Widening conversion order:
![img.png](WideningConOrder.png)

Important points about widening
- It is generally automatic.
- No explicit cast is required.
- It does not lose integer magnitude within the destination type's range.
- However, widening to float or double can lose precision for some large integer values.

For example, int to float is widening by type range, but not every possible int value can be represented exactly by float.


### 2. Narrowing conversion (Explicit conversion):
Narrowing conversion means converting a larger data type into a smaller data type.

Unlike widening, Java generally does not perform narrowing automatically because the destination type may not be able to store the original value accurately.

We must explicitly tell Java to perform the conversion using a cast.

Example:
```java
public class Main {

    public static void main(String[] args) {
        double productPrice = 2499.75;
        int roundedPrice = (int) productPrice;
        System.out.println(roundedPrice); //2499, we lost .75
    }
}
```
Java does not round the value. It simply removes the fractional part when converting a floating-point value to an integer.

Another example: Data loss
```java
public class Main {

    public static void main(String[] args) {
        int totalSales = 150;
        byte smallValue = (byte) totalSales;
        System.out.println(smallValue); //-106
    }
}
```
Why did this happen?

A byte can store values only from -128 to 127.

Since 150 is outside this range, narrowing conversion causes overflow, and the result becomes -106.

Important points:
- Narrowing generally requires explicit casting.
- Fractional values may be lost.
- Values outside the destination type's range may overflow.
- The result may not be the same as the original value.

### Implicit vs Explicit Conversion

| Feature | Implicit Conversion | Explicit Conversion |
|---|---|---|
| **Meaning** | Automatic conversion performed by Java | Manual conversion performed by the programmer |
| **Cast operator** | Not required | Required for narrowing conversions |
| **Common use** | Widening conversion | Narrowing conversion |
| **Data loss** | Generally no data loss, but precision loss is possible in some conversions | Data loss is possible, especially when narrowing |
| **Example** | `double d = 100;` | `int n = (int) 100.75;` |


### String to Primitive Conversion

Sometimes, we receive values as Strings but need to perform mathematical operations on them.

* The input comes as:`String salaryInput = "35000";`
* But we want to calculate annual salary.
* We must first convert the String into a numeric data type.

#### String to int

Use Integer.parseInt().

Example:
```java
public class Main {

    public static void main(String[] args) {
        String salaryInput = "35000";
        int monthlySalary = Integer.parseInt(salaryInput);
        int annualSalary = monthlySalary * 12;
        System.out.println(annualSalary); //420000
    }
}
```
#### String to double
Use Double.parseDouble().

Example:
```java
String productPriceInput = "2499.75";
double productPrice = Double.parseDouble(productPriceInput);
System.out.println(productPrice); //2499.75
```

#### String to float
Use Float.parseFloat().

Example:
```java
String percentageInput = "85.5";
float percentage = Float.parseFloat(percentageInput);
System.out.println(percentage); //85.5
```

#### String to long
Use Float.toLong().

Example:
```java
String populationInput = "8000000000";
long population = Long.parseLong(populationInput);
System.out.println(population); //8000000000
```

### Complete String-to-Primitive Conversion Table

| Target Data Type | Conversion Method |
|---|---|
| `byte` | `Byte.parseByte()` |
| `short` | `Short.parseShort()` |
| `int` | `Integer.parseInt()` |
| `long` | `Long.parseLong()` |
| `float` | `Float.parseFloat()` |
| `double` | `Double.parseDouble()` |
| `boolean` | `Boolean.parseBoolean()` |


What about char?

There is no Character.parseChar() method in Java.

If you want the first character of a String:
```java
String gradeInput = "A";
char grade = gradeInput.charAt(0);
System.out.println(grade); //A
```

What happens if the String contains invalid data?
Consider:
```java
String salaryInput = "Thirty Thousand";
int salary = Integer.parseInt(salaryInput);
```
This throws a NumberFormatException because "Thirty Thousand" is not a valid integer representation

### Primitive to String Conversion

Sometimes, we have a primitive value and need to convert it into a String.

Java provides multiple ways to do this.
### Primitive-to-String Conversion Table

| Primitive Type | Conversion Method | Example |
|---|---|---|
| byte | `String.valueOf(value)` | `String.valueOf((byte) 25)` |
| short | `String.valueOf(value)` | `String.valueOf((short) 1000)` |
| int | `String.valueOf(value)` | `String.valueOf(25000)` |
| long | `String.valueOf(value)` | `String.valueOf(9876543210L)` |
| float | `String.valueOf(value)` | `String.valueOf(25.75f)` |
| double | `String.valueOf(value)` | `String.valueOf(1234.567)` |
| char | `String.valueOf(value)` | `String.valueOf('A')` |
| boolean | `String.valueOf(value)` | `String.valueOf(true)` |

