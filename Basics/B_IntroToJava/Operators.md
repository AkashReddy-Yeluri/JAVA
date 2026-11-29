# Operators:
Operators are special symbols that perform operations on variables and values.

Java provides several categories of operators. Let's understand each one with examples.
1. Arithmetic Operators
2. Assignment Operators
3. Relational Operators
4. Logical Operators
5. Unary Operators
6. Bitwise Operators
7. Shift Operators
8. Ternary Operators


### 1. Arithmetic Operators
Arithmetic operators perform mathematical calculations.

| Operator | Name | Description | Example | Result |
|---|---|---|---|---|
| `+` | Addition | Adds values | `20 + 10` | `30` |
| `-` | Subtraction | Subtracts values | `20 - 10` | `10` |
| `*` | Multiplication | Multiplies values | `20 * 10` | `200` |
| `/` | Division | Divides values | `20 / 10` | `2` |
| `%` | Modulus | Returns the remainder after division | `20 % 6` | `2` |

Example:
```java
public class ArithmeticExample {
    public static void main(String[] args) {

        int productPrice = 500;
        int quantity = 3;

        System.out.println(productPrice + quantity); // 503
        System.out.println(productPrice - quantity); // 497
        System.out.println(productPrice * quantity); // 1500
        System.out.println(productPrice / quantity); // 166
        System.out.println(productPrice % quantity); // 2
    }
}
```

Important concepts
1. Integer division

When both operands are integers, Java performs integer division. The decimal portion is discarded.
```java
int result = 10 / 3;
System.out.println(result); // 3
```

But:
```java
double result = 10.0 / 3;
System.out.println(result); // 3.3333333333333335
```

2. Modulus operator (%)

The modulus operator returns the remainder after division.
```java
System.out.println(10 % 3); // 1
System.out.println(15 % 4); // 3
System.out.println(20 % 5); // 0
```

Common use cases:
- Checking whether a number is even or odd.
- Checking divisibility.
- Extracting the last digit of a number.

3. String concatenation using +

The + operator also joins strings.

we need to be careful about evaluation order:
```java
System.out.println(10 + 20 + "Java"); // 30Java
System.out.println("Java" + 10 + 20); // Java1020
```
Once Java encounters a String during left-to-right evaluation, subsequent + operations perform string concatenation.

### 2. Assignment Operators

Assignment operators assign values to variables.

The basic assignment operator is =.
`int cost = 50000;`

Types of assignment operators

| Operator | Example | Equivalent expression |
|---|---|---|
| = | a = 10 | a = 10 |
| += | a += 5 | a = a + 5 |
| -= | a -= 5 | a = a - 5 |
| *= | a *= 5 | a = a * 5 |
| /= | a /= 5 | a = a / 5 |
| %= | a %= 5 | a = a % 5 |
| &= | a &= 5 | a = a & 5 |
| |= | a |= 5 | a = a | 5 |
| ^= | a ^= 5 | a = a ^ 5 |
| <<= | a <<= 2 | a = a << 2 |
| >>= | a >>= 2 | a = a >> 2 |
| >>>= | a >>>= 2 | a = a >>> 2 |

Example:
```java
int cost = 50000;

salary += 5000;
System.out.println(cost); // 55000

salary -= 2000;
System.out.println(cost); // 53000

salary *= 2;
System.out.println(cost); // 106000

salary /= 2;
System.out.println(cost); // 53000
```

### 3. Relational Operators
Relational operators compare two values.

They always return a boolean result: true or false.

| Operator | Meaning | Example | Result |
|---|---|---|---|
| `==` | Equal to | `10 == 10` | `true` |
| `!=` | Not equal to | `10 != 20` | `true` |
| `>` | Greater than | `20 > 10` | `true` |
| `<` | Less than | `10 < 20` | `true` |
| `>=` | Greater than or equal to | `10 >= 10` | `true` |
| `<=` | Less than or equal to | `10 <= 5` | `false` |
Example:
```java
public class RelationalExample {
    public static void main(String[] args) {

        int productPrice = 1500;
        int availableBalance = 2000;

        System.out.println(productPrice == availableBalance); // false
        System.out.println(productPrice != availableBalance); // true
        System.out.println(productPrice > availableBalance);  // false
        System.out.println(productPrice < availableBalance);  // true
        System.out.println(productPrice >= 1500);             // true
        System.out.println(productPrice <= 1000);             // false
    }
}
```

### 4. Logical Operators
Logical operators combine or reverse boolean conditions.

Java provides three main logical operators.
1. && -> Logical AND -> True when both conditions are true
2. || -> Logical OR -> True when at least one condition is true
3. ! -> Logical NOT -> Reverses the boolean result

Truth Tables:

AND (&&)

Both conditions must be `true` for the result to be `true`.

| A | B | A && B |
|---|---|---|
| `true` | `true` | `true` |
| `true` | `false` | `false` |
| `false` | `true` | `false` |
| `false` | `false` | `false` |

OR(||)

At least one condition must be `true` for the result to be `true`.

| A | B | A \|\| B |
|---|---|---|
| `true` | `true` | `true` |
| `true` | `false` | `true` |
| `false` | `true` | `true` |
| `false` | `false` | `false` |


NOT(!)

Reverses the condition.

| A | !A |
|---|---|
| `true` | `false` |
| `false` | `true` |

### 5. Unary Operators
Unary operators operate on a single operand.

#### Unary Operators in Java

| Operator | Name | Description |
|---|---|---|
| `+` | Unary Plus | Indicates a positive value |
| `-` | Unary Minus | Negates a value |
| `++` | Increment | Increases the value by 1 |
| `--` | Decrement | Decreases the value by 1 |
| `!` | Logical NOT | Reverses the boolean value |
| `~` | Bitwise Complement | Reverses all bits (0 becomes 1 and 1 becomes 0) |

Increment operator (++)

There are two types:
- Pre-increment: ++a --> First increments the value, then uses the updated value in the expression.
- Post-increment: a++ --> First uses the original value in the expression, then increments the variable.

Assume `int a = 10;`

| Expression | Value Used in Expression | Final Value of Variable |
|---|---|---|
| ++a (Pre-Increment) | `11` | `11` |
| a++ (Post-Increment) | `10` | `11` |

Decrement operator (--)

Works similarly, but decreases the value by 1.
```java
int a = 10;

System.out.println(--a); // 9
System.out.println(a--); // 9
System.out.println(a);   // 8
```

### 6. Bitwise Operators
Bitwise operators perform operations on individual bits of integer values

Types of bitwise operators:

| Operator | Name | Description |
|----------|---|---|
| `&`      | Bitwise AND | Returns `1` when both bits are `1` |
| `\\|`    | Bitwise OR | Returns `1` when at least one bit is `1` |
| `^`      | Bitwise XOR | Returns `1` when the bits are different |
| `~`      | Bitwise Complement | Reverses all bits (`0` becomes `1` and `1` becomes `0`) |

1. Bitwise AND (&)

````java
System.out.println(5 & 3); // 1
````
```text
  0101  (5)
& 0011  (3)
------
  0001  (1)
```

2. Bitwise OR (|)
```java
System.out.println(5 | 3); // 7
```
```text
  0101  (5)
| 0011  (3)
------
  0111  (7)
```

3. Bitwise XOR (^)
```java
System.out.println(5 ^ 3); // 6
```
```text
  0101  (5)
^ 0011  (3)
------
  0110  (6)
```

4. Bitwise complement
```java
System.out.println(~5); // -6
```

Where are bitwise operators used?
- Permission and access flags.
- Setting, clearing and checking individual bits.
- Low-level programming.
- Efficient bit manipulation.
- Working with binary protocols.


### 7. Shift Operators
Shift operators move the bits of a number to the left or right.

### Types of Shift Operators

| Operator | Name | Description |
|---|---|---|
| `<<` | Left Shift | Moves bits to the left, filling the empty rightmost positions with zeros |
| `>>` | Signed Right Shift | Moves bits to the right, preserving the sign by filling empty leftmost positions with the sign bit |
| `>>>` | Unsigned Right Shift | Moves bits to the right, filling empty leftmost positions with zeros |

1. Left shift (<<)

   Moves bits to the left. Empty positions on the right are filled with zeros.
   
```java
int number = 5;
System.out.println(number << 1); // 10
System.out.println(number << 2); // 20
```
Binary representation:
```text
5       = 00000101
5 << 1  = 00001010  = 10
5 << 2  = 00010100  = 20
```

For values where no overflow occurs, shifting left by one position is equivalent to multiplying by 2.

2. Signed right shift (>>)
   
    Moves bits to the right and preserves the sign bit.

```java
int number = 20;
System.out.println(number >> 1); // 10
System.out.println(number >> 2); // 5
```   

For positive numbers, it is similar to integer division by powers of 2.

For negative numbers, sign extension preserves the negative sign.

3. Unsigned right shift (>>>)
   
    Moves bits to the right and fills empty positions with zeros, regardless of the original sign.

```java
int number = -8;
System.out.println(number >> 1);  // -4
System.out.println(number >>> 1); // 2147483644
```   
Binarey representaion (32-bit)
```text
-8        = 11111111 11111111 11111111 11111000

-8 >> 1   = 11111111 11111111 11111111 11111100
          = -4

-8 >>> 1  = 01111111 11111111 11111111 11111100
          = 2147483644
```

### 8. Ternary Operators
The ternary operator is a shorthand for a simple if-else expression.

It is called ternary because it takes three operands

Syntax:
```text
condition ? expressionIfTrue : expressionIfFalse;
```

Example:
```java
int lookCount = 3;

String result = productPrice >= 3
        ? "Product check pass"
        : "Product check fail";

System.out.println(result); // Product check pass
```

Nested ternary operator

We can also use a ternary operator inside another ternary operator.

```java
int marks = 85;

String grade = marks >= 90
        ? "A"
        : marks >= 75
            ? "B"
            : marks >= 50
                ? "C"
                : "Fail";

System.out.println(grade); // B
```
Nested ternary expressions are valid, but too many nested conditions can make code difficult to read. Prefer if-else when the logic becomes complicated.

### Operator Precedence and Associativity

When an expression contains multiple operators, Java follows operator precedence to decide which operation should happen first.

Example:
```java
int result = 10 + 5 * 2;
System.out.println(result); // 20
```
Why not 30?

Multiplication has higher precedence than addition.
```text
Java evaluates:
10 + (5 * 2)
10 + 10
20
```

#### Common operator precedence order

The following table is arranged from higher to lower precedence

### Java Operator Precedence Table (Highest to Lowest)

| Priority | Operators | Category |
|---|---|---|
| 1 | `expr++`, `expr--` | Postfix |
| 2 | `++`, `--`, `+`, `-`, `!`, `~` | Unary |
| 3 | `*`, `/`, `%` | Multiplicative |
| 4 | `+`, `-` | Additive |
| 5 | `<<`, `>>`, `>>>` | Shift |
| 6 | `<`, `<=`, `>`, `>=`, `instanceof` | Relational |
| 7 | `==`, `!=` | Equality |
| 8 | `&` | Bitwise AND |
| 9 | `^` | Bitwise XOR |
| 10 | `\|` | Bitwise OR |
| 11 | `&&` | Logical AND |
| 12 | `\|\|` | Logical OR |
| 13 | `?:` | Ternary |
| 14 | `=`, `+=`, `-=`, etc. | Assignment |

### Associativity

Associativity determines the evaluation grouping when operators have the same precedence.

Example:
`int result = 10 - 5 - 2;`

Subtraction is left-associative.
```text
(10 - 5) - 2
= 5 - 2
= 3
```

Assignment is right-associative.
```text
int a, b, c;
a = b = c = 10;
```
All three variables receive 10.

