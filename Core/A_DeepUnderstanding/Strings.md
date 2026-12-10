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





































