Q1. = vs ==

Answer: These two operators have completely different purposes.

=	Assignment	a = 10;

==	Equality comparison a == 10;

Q2. += vs +
```java
byte number = 10;

// number = number + 5; // Compilation error

number += 5; // Valid
System.out.println(number); // 15
```
Why?

Answer:
- number + 5 undergoes numeric promotion and produces an int.
- Assigning that int directly to a byte requires an explicit cast. 
- Compound assignment (+=) includes an implicit conversion back to the left-hand variable's type
- Conceptually `number += 5;` is similar to `number = (byte) (number + 5);`

Q3. Why?
```java
String first = new String("Yaashi");
String second = new String("Yaashi");

System.out.println(first == second);      // false
System.out.println(first.equals(second)); // true
```

Answer: For objects, == checks whether both references point to the same object, not whether their contents are equal.

Q.4. Why &&, || is a short-circuit operator

Answer: for && If the first condition is false, java does not evaluate the remaining condition's and for || if the first condition id true java does not evaluate the remaining condition's

Q.5 Why does ~10 produce -11?

Answer: The bitwise complement operator reverses every bit. Java uses two's complement representation for signed integers.

- For an int, the identity is: `~ n = -(n+1)`
- Therefore:` ~10 = -(10+1) = -11`

Q.6 Difference b/w >> and >>>

Answer:

| Feature | `>>` | `>>>` |
|---|---|---|
| **Name** | Signed Right Shift | Unsigned Right Shift |
| **Fills left positions with** | Sign bit | Zeros |
| **Preserves negative sign** | Yes | No |

Q.7 What is the output?
```java
int a = 10;
int b = a++;
System.out.println(a + " " + b);
```

Answer: 11 10 //Post-increment uses the old value first. b gets 10, then a becomes 11.

Q.8: What is the output?
```java
System.out.println(10 + 20 + "Java" + 10 + 20);
```

Answer: 30Java1020 //10 + 20 is evaluated numerically first. Once Java reaches the String, the remaining + operations concatenate.
