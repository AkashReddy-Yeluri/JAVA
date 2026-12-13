## String Immutability

Before understanding String immutability, let's understand the word immutable.
- Mutable means an object can be modified after it is created.
- Immutable means an object cannot be modified after it is created.

Think about a robot.

You tell the robot:
"Change your name from Robo to RoboCop."

The robot replies:
"I don't change myself. I'll create a new robot with that name!"

That's exactly how Java String behaves.

Once a String object is created, its contents cannot be changed.

In Java:
- String is immutable.
- StringBuilder is mutable.
- StringBuffer is mutable.

#### Why is String immutable?
Let's start with a simple example.
````java
public class StringExample {

    public static void main(String[] args) {

        String message = "Biryani is boring";

        message.concat(" without chicken");

        System.out.println(message);
    }
}
````
Output: Biryani is boring

Wait! We called concat() to add " without chicken". Why didn't the original String change?

Because concat() does not modify the existing String object. It creates and returns a new String object.

Let's correct the code:
```java
public class StringExample {

    public static void main(String[] args) {

        String message = "Biryani is boring";

        message = message.concat(" without chicken");

        System.out.println(message);
    }
}
```
O/p: Biryani is boring without chicken

Now it works.

But understand what actually happened.

#### What happened internally?
Initially:

String message = "Biryani is boring";

Now execute:

message.concat(" without chicken");

Java creates a new String containing the combined text, but the reference variable message is not updated.

Now execute:

message = message.concat(" without chicken");

The reference variable now points to the new String object.

**_Important_**: String immutability means the object cannot change. It does not mean a reference variable cannot point to another object.

#### How does Java make String immutable?

Java's String class is designed so that its internal character data cannot be modified through its public API.

Consider a simplified conceptual representation:
```java
public final class String {

    private final byte[] value;

    // String methods
}
```
This is illustrative, not the complete actual source code.

There are two important things here.

**_1. String class is declared final_**
```java
public final class String
```
A final class cannot be extended.

For example:
```java
class MyString extends String {
}
```
This is not allowed.

Why does this matter?

If String could be extended, someone could create a subclass that changes the expected behavior of String methods. Declaring it final prevents that.

**_2. Internal data is private and final_**
```java
private final byte[] value;
```
- private prevents direct access to the field from outside the class.
- final prevents reassignment of the field after initialization.
  There is an important technical detail:

final on an array reference does not make the array elements immutable. The array's contents could still be changed internally.

String immutability is guaranteed by the overall implementation: String does not expose its internal storage for modification and its methods do not mutate it.

#### Why did Java designers make String immutable?
There are several important reasons.

1. Security

Imagine a banking application.

A String contains a database connection URL:
```java
String databaseUrl = "jdbc:sqlserver://bank-db-server:1433";
```
Suppose different parts of the application share this String.

If Strings were mutable, one part of the application could potentially change the URL while another part was using it.

That could create serious security and reliability issues.

Because String is immutable, the shared String value cannot be modified unexpectedly.

Other security-sensitive uses include:
- File paths
- Class names
- Network addresses
- Database connection identifiers
- Configuration values

2. Thread safety

Imagine two threads accessing the same String.
```java
String status = "ACCOUNT ACTIVE";
```
Thread 1 reads the String.

Thread 2 also reads the same String.

Because the String cannot be modified, neither thread can accidentally change its contents while the other is reading it.

Therefore, immutable Strings are naturally safe to share between threads.

3. String pool optimization

Java maintains a special area called the String Constant Pool.

Consider:
```java
String a = "Java";
String b = "Java";
```
Both variables can refer to the same pooled String object.

If Strings were mutable, changing the contents through one reference would affect the other reference too.

That would be dangerous.

Immutability allows Java to safely share String objects.

4. HashCode caching

Strings are commonly used as keys in HashMap.
```java
Map<String, Integer> accountTypes = new HashMap<>();

accountTypes.put("SAVINGS", 1);
```
Hash-based collections use the key's hash code to locate entries.

Since a String never changes, its hash code remains consistent throughout its lifetime. Java can cache the calculated hash code.

If Strings were mutable, changing a key after insertion could make it difficult to find the entry in the correct hash bucket.

Example:
```java
Map<String, Integer> map = new HashMap<>();

String key = "SAVINGS";

map.put(key, 100);
```
The key's value cannot change after insertion, so the map's hash-based lookup remains reliable.

#### What happens when we use String methods?
Most String methods that appear to modify the contents actually return a new String.

Let's look at some examples.

| Method | Example | Does It Modify the Original String? |
|---|---|---|
| `concat()` | `s.concat(" Java")` | No |
| `toUpperCase()` | `s.toUpperCase()` | No |
| `toLowerCase()` | `s.toLowerCase()` | No |
| `replace()` | `s.replace("a", "b")` | No |
| `trim()` | `s.trim()` | No |
| `substring()` | `s.substring(1)` | No |

Example: toUpperCase()
```java
public class StringMethods {

    public static void main(String[] args) {

        String status = "account active";

        status.toUpperCase();

        System.out.println(status);
    }
}
```
Output: account active

Correct implementation:
```java
public class StringMethods {

    public static void main(String[] args) {

        String status = "account active";

        status = status.toUpperCase();

        System.out.println(status);
    }
}
```
Output: ACCOUNT ACTIVE

#### Memory implications of String immutability
Let's understand what happens when multiple String operations are performed.
```java
String message = "Java";

message = message.concat(" is");
message = message.concat(" powerful");
message = message.concat(" but have too much content");

System.out.println(message);
```
Output:
Java is powerful but have too much content

This basically creates 4 internal objects and the final reference target is reference to the o/p we are getting 

i.e.
```text
String object creation
Object A

"Java"

Initial String

concat(" is")

Object B

"Java is"

concat(" powerful")

Object C

"Java is powerful"

concat(" but have too much content")

Object D

"Java is powerful but have too much content"
```
The old objects do not get modified. If they are no longer referenced, they become eligible for garbage collection.

Important: Garbage collection is not immediate or guaranteed to happen at a particular time.

Does this create a performance problem?

It can.

Consider repeatedly concatenating Strings inside a loop:
```java
String result = "";

for (int i = 1; i <= 1000; i++) {
    result = result + i;
}
```
This can create many intermediate String objects and perform unnecessary copying.

For repeated modifications, StringBuilder is generally more efficient:
```java
StringBuilder result = new StringBuilder();

for (int i = 1; i <= 1000; i++) {
    result.append(i);
}

System.out.println(result);
```
(String builder inka performance difference kindha untadhi 😅, edho thuthara agaka add chesa example lo)

## String Pool

Basically this concept come with a question

If Strings cannot be modified, why does Java create multiple String objects containing the same text? Can Java reuse an existing String object instead?

Yes! Java does this using something called the String Constant Pool.

**_Definition:_** The String Constant Pool is a special area of JVM-managed memory where Java maintains and reuses String objects representing pooled String values.

in simpulll terms: When two String variables have the same literal value, both variables point to the same String object in the String Constant Pool.

Example: 
```java
String s1 = "Hello";
String s2 = "Hello";
String s3 = "World";
```
![img.png](StringPoolMemoryRep.png)

And for above there will be 1 pooled string object for Hello where s1 and s2 variables can be referred to that object and one normal object will be created for world where s3 variable will be referred to that object

#### Why does Java maintain a String Pool?
Imagine a banking application.

A system repeatedly uses these values:
```java
String status1 = "ACTIVE";
String status2 = "ACTIVE";
String status3 = "ACTIVE";
String status4 = "ACTIVE";
```
Without pooling, the JVM might need separate objects for identical String values.

With pooling, Java can reuse an existing String object.

The main advantages are:
1. Memory optimization: Avoids unnecessary duplicate String objects.
2. Object reuse: Identical literals can share the same object.
3. Performance: Reduces repeated object creation in suitable cases.

### String literals vs new String()

Consider:
```java
String a = "Java";
String b = "Java";

String c = new String("Java");
String d = new String("Java");
```
Let's understand each statement.

String literals
```java
String a = "Java";
String b = "Java";
```
When Java encounters a String literal, it checks the String Pool.
- If the matching pooled String already exists, Java reuses it.
- Otherwise, Java creates the pooled String.

Therefore, a and b refer to the same object.

Using new String()
```java
String c = new String("Java");
String d = new String("Java");
```
The new keyword explicitly creates a new String object.

Therefore:
- c refers to one new String object.
- d refers to another new String object.
- The literal "Java" can still refer to the pooled String object.

![img.png](NewStringExample.png)

Complete example
```java
public class StringPoolExample {

    public static void main(String[] args) {

        String a = "Java";
        String b = "Java";

        String c = new String("Java");
        String d = new String("Java");

        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(c == d);

        System.out.println(a.equals(c));
    }
}
```
O/p:
```java
true
false
false
true
```

### Difference between == and equals()
`== operator`

For reference variables, == compares whether both references point to the same object.

Example:
```java
String a = "BANK";
String b = "BANK";

System.out.println(a == b);
```
Output:
true

Both references point to the same pooled object.

`equals() method`

The equals() method of String compares the actual text content.
```java
String a = "BANK";
String b = new String("BANK");

System.out.println(a.equals(b));
```
Output:
true

Even though they are different objects, their contents are equal.

| Feature | `==` | `equals()` |
|---|---|---|
| Compares | Reference identity for objects | Logical content equality for `String` |
| Checks same object? | Yes | Not necessarily |
| Checks same text? | Not necessarily | Yes |
| String example | `a == b` | `a.equals(b)` |

**_Usage rule_**: When comparing String values, normally use equals(), not ==.

For null-safe comparison when one reference may be null:
```java
if ("ACTIVE".equals(status)) {
System.out.println("Account is active");
}
```
This avoids a NullPointerException if status is null.

### intern() in Java
The intern() method is used to obtain the canonical pooled representation of a String.

In simple words:

It checks the String Pool and returns the pooled String object corresponding to the same content.

If no matching pooled String exists, it adds a pooled representation and returns it.

#### Why do we use intern()?
Java maintains a special memory area called the String Constant Pool to reuse string objects and save memory.

```java
String s1 = "Biryani";
String s2 = new String("Biryani");

System.out.println(s1 == s2); //false
```

Why?

s1 refers to the string "Biryani" in the String Pool.

s2 refers to a new String object created in heap memory.

== compares object references, not content.

Using intern()
```java
public class Main {
    public static void main(String[] args) {

        String s1 = "Biryani";
        String s2 = new String("Biryani");

        String s3 = s2.intern();

        System.out.println(s1 == s2); //false
        System.out.println(s1 == s3); //true
    }
}
```
Explanation:

s1 points to "Biryani" in the String Pool.

s2 points to a newly created String object.

s2.intern() returns the reference to the pooled "Biryani" string.

Therefore, s1 == s3 returns true.

#### Where is String Pool stored: Heap or Method Area?
In modern Java, the String Pool is stored in the heap.

Historically:

| Java Version | String Pool Location |
|---|---|
| Java 6 and earlier | PermGen |
| Java 7 onward | Heap |
| Java 8 onward | Heap; PermGen was removed |

Why did Java move the String Pool to the heap?
- PermGen had a limited, separately configured memory area.
- Applications could run into OutOfMemoryError: PermGen space due to excessive String interning.
- Moving the pool to the heap allowed it to benefit from normal heap memory management.

### String Concatenation
String concatenation means combining two or more Strings into one String.

Java provides multiple ways to concatenate Strings.

**_Using the + operator_**

This is the simplest and most commonly used approach.
```java
public class StringConcatenation {

    public static void main(String[] args) {

        String firstName = "Tom";
        String secondName = "& Jerry";

        String fullName = firstName + " " + secondName;

        System.out.println(fullName); // Tom & Jerry
    }
}
```
We can concatenate:
- String + String
- String + Integer
- String + Double
- String + Character
- String + Boolean

Example:
```java
public class StringConcatenation {

    public static void main(String[] args) {

        String accountType = "Savings";
        int accountNumber = 12345;
        double balance = 25000.50;

        String details = "Account: " + accountType
                       + ", Number: " + accountNumber
                       + ", Balance: " + balance;

        System.out.println(details);
    }
}
```
O/p: 
```text
Account: Savings, Number: 12345, Balance: 25000.5
```

_String concatenation with numbers_

This is a common interview trap.

Example:
```java
System.out.println(10 + 20 + "Java"); // 30Java
```
Why?

Java evaluates from left to right:
1. 10 + 20 → 30
2. 30 + "Java" → "30Java"

Now:
```java
System.out.println("Java" + 10 + 20); //Java1020
```
Why?
1. "Java" + 10 → "Java10"
2. "Java10" + 20 → "Java1020"

Now:
```java
System.out.println("Java" + (10 + 20)); //Java30
```
Parentheses change the evaluation order.

**_Using concat()_**

The concat() method combines two Strings.
```java
public class ConcatExample {

    public static void main(String[] args) {

        String message = "Chota";

        String result = message.concat(" Don");

        System.out.println(result); //Chota Don
    }
}
```
Important points:
- concat() accepts a String argument.
- It returns a String.
- It does not modify the original String.
- It creates a combined result when concatenation is required.

Example:
```java
String a = "Chota";

String b = a.concat(" Don");

System.out.println(a);
System.out.println(b);
```
O/p:
```text
Chota
Chota Don
```

#### **Difference Between `+` and `concat()`**

| Feature | `+` | `concat()` |
|---|---|---|
| Syntax | Operator | Method |
| Combines Strings | Yes | Yes |
| Combines String with numbers | Yes, automatically converts operands when string concatenation applies | No, requires conversion to `String` |
| Returns a String | Yes | Yes |
| Modifies original String | No | No |
| Null handling | Depends on operands; `null` is converted to `"null"` when concatenated as a String | Throws `NullPointerException` if the receiver is `null` |


### StringBuilder

StringBuilder is a mutable sequence of characters.

Unlike String, StringBuilder allows you to modify its contents without creating a new String object for every operation.

Think of it like a whiteboard.

You write:
`Java`

Then you add:
`Developer`

Then you erase or replace something whenever you want.

You don't need a new whiteboard for every change.

That's how StringBuilder works.
![img.png](StringBuilderExample.png)

#### Creating a StringBuilder
There are three commonly used constructors.

Constructor 1: **_Empty StringBuilder_**
```java
StringBuilder sb = new StringBuilder();
```
Creates an empty StringBuilder with an initial capacity of 16 characters.

Constructor 2: **_With initial text_**
```java
StringBuilder sb = new StringBuilder("Java");
```
Creates a StringBuilder containing "Java".

Constructor 3: **_With initial capacity_**
```java
StringBuilder sb = new StringBuilder(100);
```
Creates an empty StringBuilder with a capacity of 100 characters.

Capacity is the amount of character storage available before the internal buffer needs to grow.


#### Important StringBuilder methods

**_append()_**

Adds content to the end.

```java
StringBuilder sb = new StringBuilder("Java");

sb.append(" Developer");

System.out.println(sb); //Java Developer
```
Unlike String's concat(), append() modifies the existing StringBuilder.

It can append Strings, numbers, characters, booleans, and other values.
```java
StringBuilder sb = new StringBuilder();

sb.append("Account: ");
sb.append(12345);
sb.append(", Active: ");
sb.append(true);

System.out.println(sb); //Account: 12345, Active: true
```

**_insert()_**

Inserts content at a specified index.

```java
StringBuilder sb = new StringBuilder("Java is compiling");

sb.insert(4, " Code");

System.out.println(sb); //Java code is compiling
```
The new content is inserted before the character currently at that index.

**_replace()_**

Replaces characters between the specified start and end indexes.

```java
StringBuilder sb = new StringBuilder("Java is boring");

sb.replace(8, 14, "awesome");

System.out.println(sb); // Java is awesome
```
Remember:
- Start index is inclusive.
- End index is exclusive.


**_delete()_**

Deletes characters between two indexes.
```java
StringBuilder sb = new StringBuilder("Python is very boring");

sb.delete(8, 13);

System.out.println(sb); //Python is boring
```

**_deleteCharAt()_**

Deletes a character at a particular index.
```java
StringBuilder sb = new StringBuilder("Javva");

sb.deleteCharAt(3);

System.out.println(sb); //Java
```

**_reverse()_**
```java
StringBuilder sb = new StringBuilder("JAVA");

sb.reverse();

System.out.println(sb); //AVAJ
```

**_charAt()_**

Returns the character at the specified index.
```java
StringBuilder sb = new StringBuilder("JAVA");

System.out.println(sb.charAt(2)); //V
```

**_length()_**

Returns the number of characters.
```java
StringBuilder sb = new StringBuilder("Java Developer");

System.out.println(sb.length()); //14
```

**_capacity()_**

Returns the current buffer capacity.
```java
StringBuilder sb = new StringBuilder();

System.out.println(sb.capacity()); //16
```
Why 16?

Because an empty StringBuilder has a default initial capacity of 16.

**_setLength()_**

Changes the logical length of the StringBuilder.
```java
StringBuilder sb = new StringBuilder("Java Developer");

sb.setLength(4);

System.out.println(sb); //Java
```
If the new length is greater than the current length, it pads the sequence with null characters ('\u0000').

#### How does StringBuilder work internally?
Conceptually, StringBuilder maintains a resizable internal character buffer.

For example:
```java
StringBuilder sb = new StringBuilder("Java");
```
Initially:
![img.png](StringBuilderMemory.png)

Why capacity 20?

For a StringBuilder initialized with "Java":
- Initial capacity = 16
- Length of initial text = 4
- Total capacity = 16 + 4 = 20

Now execute:`sb.append(" Developer");`

The existing buffer is modified to hold the additional characters, provided sufficient capacity exists.

Important internal detail:
- Java 8 StringBuilder internally used a char[].
- Modern Java uses byte[] with a coder representation, similar to modern String storage.
- When the buffer is insufficient, it grows to accommodate additional content.

  The growth formula commonly used is: New Capacity = 2 X Old Capacity + 2

If the required minimum capacity is larger, Java uses the required capacity instead.

### StringBuffer
StringBuffer is also a mutable sequence of characters.

It provides functionality similar to StringBuilder.

The important difference is:

StringBuffer is synchronized, whereas StringBuilder is not.

Example:
```java
public class StringBufferExample {

    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Developer");

        System.out.println(sb); //Java Developer
    }
}
```

Imagine two threads are trying to update the same StringBuffer.
- Thread 1 is adding transaction details.
- Thread 2 is adding account information.

StringBuffer synchronizes its methods, helping prevent concurrent method calls from interfering with one another.

Its common methods are similar to StringBuilder:
- append()
- insert()
- replace()
- delete()
- reverse()
- charAt()
- length()
- capacity()
- toString()

#### Why is StringBuffer synchronized?
Consider this:
```java
StringBuffer buffer = new StringBuffer();

buffer.append("Java");
buffer.append(" Developer");
```
The methods of StringBuffer are synchronized.

This means concurrent calls to synchronized methods on the same object are coordinated using its monitor lock.

However, remember:
- Synchronization can introduce performance overhead.
- StringBuffer does not automatically make an entire multi-step business operation atomic.
- Other unsynchronized access to shared state can still cause problems.

### String vs StringBuilder vs StringBuffer
This is one of the most important comparison questions in Java interviews.

| Feature | String | StringBuilder | StringBuffer |
|---|---|---|---|
| Mutable | No | Yes | Yes |
| Thread-safe for content modification | Yes, because immutable | No | Yes, through synchronized methods |
| Synchronization | Not needed for its value | No | Yes |
| Performance for repeated modifications | Generally less efficient | Generally fastest of these three in single-threaded use | Slower than `StringBuilder` due to synchronization overhead |
| Introduced | Java 1.0 | Java 5 | Java 1.0 |
| Common use | Fixed text | Dynamic text, single-threaded use | Shared mutable text with synchronized access |


#### Which one should we use?
Recommended default  `StringBuilder`

For repeated String construction in ordinary application code, StringBuilder is generally the preferred choice.

Use String when:
- Text is fixed or changes infrequently.
- we need immutable values.
- we need a String as a map key.

Use StringBuilder when:
- Building reports.
- Constructing dynamic messages.
- Combining many values in a loop.
- Processing text in a single-threaded context.

Use StringBuffer when:
- we specifically need a shared mutable character sequence with synchronized individual operations.
- we understand the synchronization requirements of the surrounding code.

### Performance comparison
Consider these three approaches:
```java
// String
String result = "";
for (int i = 0; i < 1000; i++) {
    result = result + i;
}
```
```java
// StringBuilder
StringBuilder result = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    result.append(i);
}
```
```java
// StringBuffer
StringBuffer result = new StringBuffer();
for (int i = 0; i < 1000; i++) {
    result.append(i);
}
```
In a typical single-threaded repeated-append workload:
- String concatenation may repeatedly copy the growing content.
- StringBuilder generally performs better.
- StringBuffer adds synchronization overhead.

Actual performance depends on JVM version, workload, buffer sizing, and optimizations. Use a proper benchmark such as JMH for reliable measurements rather than relying on one timing from System.currentTimeMillis().

