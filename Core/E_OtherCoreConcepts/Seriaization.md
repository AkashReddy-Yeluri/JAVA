## Serialization and Deserialization

### What is Serialization?
Serialization is the process of converting a Java object into a byte stream.

Why do we need this?

Imagine we have an Employee object:
```java
class Employee {
    int id = 101;
    String name = "Alice";
}
```

In memory, Java maintains this object as an object with fields and associated data.

But suppose we want to:
- Save the object into a file.
- Transfer the object over a network.
- Store the object in a byte-oriented storage system.
- Send the object to another Java application.

We need a way to represent the object's state as bytes.

That process is called Serialization.
![img.png](Serialization.png)

### What is Deserialization?
Deserialization is the reverse process: converting a byte stream back into a Java object.

For example:

We serialized an Employee object and saved it in a file.

Later, we want to retrieve that object.

Java reads the serialized byte stream and reconstructs the object.
![img.png](Deserialization.png)

#### Difference between Serialization and Deserialization

| Serialization                    | Deserialization                      |
|----------------------------------|--------------------------------------|
| Object to byte stream            | Byte stream to object                |
| Converts object state into bytes | Reconstructs object state from bytes |
| Used to save or transfer objects | Used to retrieve or reconstruct objects |
| `ObjectOutputStream`             | `ObjectInputStream`                  |

### How do we make a Java class Serializable?
Java provides a marker interface called:
```java
java.io.Serializable
```

A class must implement Serializable to participate in Java's standard object serialization mechanism.

Example:
```java
import java.io.Serializable;

class Employee implements Serializable {

    int id;
    String name;
}
```
What is a marker interface?

A marker interface is an interface that does not declare any methods or fields. It marks a class as having a particular capability or property that a framework or runtime mechanism recognizes.

Examples:
- Serializable
- Cloneable

Notice that Serializable does not require us to implement any methods.

**_Important_**: Implementing Serializable does not itself perform serialization. It marks the class as eligible for Java's serialization mechanism. We still need to use serialization APIs.

#### complete serialization example
Let's create an Employee object and write it to a file.
```java
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {

    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class SerializationExample {

    public static void main(String[] args) {

        Employee employee = new Employee(101, "Alice");

        try (FileOutputStream fileOutputStream = new FileOutputStream("employee.ser");

             ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream)) {

            objectOutputStream.writeObject(employee);

            System.out.println("Serialization successful");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

Lets Understand the important classes
1. FileOutputStream
```java
FileOutputStream fileOutputStream = new FileOutputStream("employee.ser");
```
Creates a byte-oriented output stream connected to a file.

2. ObjectOutputStream
```java
ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
```
Writes Java objects into the underlying output stream using Java serialization.

3. writeObject()
```java
objectOutputStream.writeObject(employee);
```
Serializes the object and writes its serialized representation.

4. Try-with-resources

Automatically closes the streams when the block finishes, including when an exception occurs.

The .ser extension is just a naming convention. Java does not require this extension.


#### complete deserialization example
Now let's read the object back from the file.
```java
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializationExample {

    public static void main(String[] args) {

        try (FileInputStream fileInputStream = new FileInputStream("employee.ser");

             ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)) {

            Employee employee = (Employee) objectInputStream.readObject();

            System.out.println(employee.id);
            System.out.println(employee.name);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```
Output:
```text
101
Alice
```

Why do we need typecasting?
```java
Employee employee = (Employee) objectInputStream.readObject();
```
The readObject() method returns an Object.

Therefore, we cast it to Employee to access Employee-specific fields and methods.

Important: The class definition must be available and compatible when deserializing. Otherwise, deserialization may fail.

### What happens internally during serialization?
Consider an application-level example where an employee has an associated department.
```java
import java.io.Serializable;

class Department implements Serializable {
    String name;

    Department(String name) {
        this.name = name;
    }
}

class Employee implements Serializable {
    int id;
    String name;
    Department department;

    Employee(int id, String name, Department department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
}
```

Create the objects:
```java
Department department = new Department("Engineering");

Employee employee = new Employee(101, "Alice", department);
```

When we execute:
```java
objectOutputStream.writeObject(employee);
```
Java doesn't just serialize the Employee object's primitive fields. It also follows its serializable references.

The stream contains information needed to reconstruct the objects, including class descriptors and serialized field values.

It does not contain the original Java source code or the implementation of methods.

#### What if a referenced class is not serializable?
Suppose we remove implements Serializable from Department:
```java
class Department {
    String name;
}
```
But Employee still implements Serializable.

When we serialize the employee with a non-null department, Java throws:
```java
java.io.NotSerializableException: Department
```
This happens because Java encounters an object in the graph that cannot be serialized using the default mechanism.

| Object or field                                                | Serializable?                    |
|----------------------------------------------------------------|----------------------------------|
| `Employee` implementing `Serializable`                        | Yes                              |
| `String`                                                       | Yes                              |
| Primitive fields such as `int`                                 | Written directly                 |
| `Department` implementing `Serializable`                       | Yes                              |
| Non-serializable `Department` reference with a non-null value | No, by default                   |
| Non-serializable reference marked `transient`                  | Skipped by default               |

Interview point: Making the outer class serializable does not automatically make all referenced objects serializable.

#### What about circular references?
Consider:
```java
class Employee implements Serializable {
    Department department;
}

class Department implements Serializable {
    Employee manager;
}
```
![img.png](CircularReference.png)

Will serialization run forever?

No. ObjectOutputStream tracks objects it has already written. When it encounters the same object again, it can write a reference to the previously serialized object rather than serializing it repeatedly.

During deserialization, the corresponding shared references and cycles can be reconstructed.

This is also why two fields pointing to the same object can still point to the same reconstructed object after deserialization.

## serialVersionUID

Suppose we serialize this class today:
```java
class Employee implements Serializable {
    int id;
    String name;
}
```

We save the object in employee.ser.

After a week, we modify the class:
```java
class Employee implements Serializable {
    int id;
    String name;
    double salary;
}
```
Now we try to deserialize the old file using the updated class.

Java needs to determine whether the serialized class version is compatible with the class currently available.

If the automatically generated serial version identifiers differ, deserialization can fail with:
```java
java.io.InvalidClassException
```

#### What is serialVersionUID?
serialVersionUID is a version identifier associated with a serializable class. 
Java uses it as part of checking compatibility between the serialized class and the class used during deserialization.

Declare it explicitly:
```java
class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
}
```
| Part      | Meaning                                                   |
|-----------|-----------------------------------------------------------|
| `private` | Restricts direct access to the declaring class            |
| `static`  | Belongs to the class, not individual objects              |
| `final`   | Cannot be reassigned                                      |
| `long`    | Required type for `serialVersionUID`                      |
| `1L`      | Explicitly chosen version identifier; `L` denotes a long literal |


If we do not declare it, Java computes a default identifier based on class details. Even some changes that do not affect the serialized fields can change that identifier.

#### How does it work?
![img.png](serialVersionUID.png)

#### Does adding a new field always break deserialization?
No. With the same serialVersionUID and otherwise compatible class evolution, adding a field is generally compatible.

Old serialized data:
```java
class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String name;
}
```

New class:
```java
class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String name;
    double salary;
}
```
If the old stream has no salary field, the new field receives its default value during ordinary deserialization

| Field type                     | Default value |
|--------------------------------|---------------|
| `int`, `long`, `short`, `byte`  | `0`           |
| `double`, `float`              | `0.0`         |
| `boolean`                      | `false`       |
| `char`                         | `'\u0000'`    |
| Object reference               | `null`        |

For example:
```java
id = 101
name = Alice
salary = 0.0
```

#### Common class changes
| Change                              | Generally compatible with old data?                  |
|-------------------------------------|-----------------------------------------------------|
| Add a field                         | Yes, new field gets its type's default value         |
| Remove a field                      | Usually; old data for it is ignored                 |
| Change a method implementation      | Yes                                                 |
| Change a field from `int` to `long`  | No, for the same serialized field                   |
| Change `serialVersionUID`           | No                                                  |
| Rename a field                      | Treated as removal and addition by default          |

Compatibility does not guarantee that the reconstructed object satisfies our application's business rules.

Best practice: Declare an explicit serialVersionUID for classes intentionally using Java serialization. Keep it stable for compatible changes and change it when we intend to reject older versions.

### transient keyword
The transient keyword tells Java's default serialization mechanism to skip a particular instance field.

Imagine an employee object contains information that should be saved and a temporary value that should not.
```java
import java.io.Serializable;

class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
    transient String temporaryToken;

    Employee(int id, String name, String temporaryToken) {
        this.id = id;
        this.name = name;
        this.temporaryToken = temporaryToken;
    }
}
```
Before serialization:
```java
Employee employee = new Employee(101, "Alice", "temporary-value");
```
After deserialization:
```java
id = 101
name = Alice
temporaryToken = null
```
The original object still has its token. It's the reconstructed object whose skipped field gets the default value, unless custom deserialization sets it.

#### When should we use transient?
- Temporary session data that should not be persisted.
- Derived values that can be recalculated.
- Fields referring to non-serializable resources, such as a database connection.
- Sensitive fields that must be excluded from the default serialized form.

#### transient versus static
| Feature                     | `transient`                                           | `static`                         |
|-----------------------------|-------------------------------------------------------|----------------------------------|
| Purpose                     | Exclude an instance field from default serialization  | Make a field belong to the class |
| Serialized by default?      | No                                                    | No                               |
| Value after deserialization | Usually the type's default value                     | Current class-level value        |
| Can be combined?            | Yes, but usually redundant                           | Yes, but already excluded       |

Example:
```java
class Employee implements Serializable {

    static String company = "Company A";
    transient int temporaryScore = 50;
    String name = "Alice";
}
```
If we change company to "Company B" before reading the file, the deserialized object sees "Company B" 
because that field belongs to the class. The temporaryScore field becomes 0 under default deserialization.

The field initializer = 50 does not run for an ordinary serializable class during deserialization. That's why the skipped field is not 50.

### Serialization and inheritance

**_Case 1: Both parent and child are serializable_**
```java
class Person implements Serializable {
    String name;
}

class Employee extends Person {
    int employeeId;
}
```
Employee is automatically serializable because it inherits the interface from Person.

Both classes' eligible instance fields are serialized.

**_Case 2: Only the child is serializable_**
```java
class Person {
    String name;

    Person() {
        name = "Default";
    }
}

class Employee extends Person implements Serializable {
    int employeeId;
}
```
The parent does not implement Serializable.

When serializing an Employee, Java's default mechanism saves the serializable portion of the object, including employeeId, but not Person's name

During deserialization:
1. Java invokes the accessible no-argument constructor of the first non-serializable superclass.
2. It restores the serialized fields of the serializable classes.
3. Constructors and field initializers of those serializable classes are not normally executed.

If the original name was "Alice" and the parent constructor sets "Default", the reconstructed object's name will be "Default".

If the first non-serializable superclass lacks an accessible no-argument constructor, deserialization can fail with InvalidClassException.

**_Case 3: Parent is serializable, child does not explicitly implement it_**
```java
class Person implements Serializable {
    String name;
}

class Employee extends Person {
    int employeeId;
}
```
This works. The child inherits serializability, and both eligible fields are saved.

| Parent           | Child                      | Default serialized fields              |
|------------------|----------------------------|----------------------------------------|
| Serializable     | Serializable               | Parent and child fields                |
| Non-serializable | Serializable               | Child's serializable fields only       |
| Serializable     | No explicit `implements`   | Parent and child fields                |

## Custom serialization and deserialization 
Sometimes default serialization is not enough.

For example, we may have to:
- Save a derived value in a different representation.
- Recalculate a transient field when loading an object.
- Validate data before accepting it.
- Control which additional values are written to the stream.

Java provides special methods that the serialization mechanism recognizes:
```java
private void writeObject(ObjectOutputStream out) throws IOException
```

```java
private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException
```
These are special serialization hooks, not methods we need to call directly.

example: Recalculate a derived value

Suppose an invoice stores a quantity and unit price. Its total is derived from those values, so we don't need to persist it separately.
```java
import java.io.*;

class Invoice implements Serializable {

    private static final long serialVersionUID = 1L;

    private int quantity;
    private int unitPrice;
    private transient int total;

    Invoice(int quantity, int unitPrice) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.total = quantity * unitPrice;
    }

    private void writeObject(ObjectOutputStream out)
            throws IOException {

        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {

        in.defaultReadObject();

        // Recalculate the transient field after reading.
        total = quantity * unitPrice;
    }

    public int getTotal() {
        return total;
    }
}
```
defaultWriteObject() writes the normal serializable fields. defaultReadObject() restores them. The readObject() hook then recalculates total.

For an invoice with quantity 3 and unit price 500, the reconstructed total is 1500.

The writeObject() hook isn't necessary in this particular example because we don't write anything extra. It's shown so we can see the matching hooks.

For real monetary calculations, prefer BigDecimal with an appropriate scale and rounding policy; integers here keep the serialization example simple.

| Method               | Purpose                                                                  |
|----------------------|--------------------------------------------------------------------------|
| `writeObject()`      | Customize how a class's state is written to the stream                     |
| `readObject()`       | Customize how a class's state is restored and validated                   |
| `readObjectNoData()` | Initialize a serializable class when its data is absent from the stream    |
| `writeReplace()`     | Supply a replacement object before writing it to the stream               |
| `readResolve()`      | Supply a replacement for the reconstructed object before it is returned   |

### What happens during deserialization?
Let's connect the concepts.
1. Read the stream

   ObjectInputStream reads the serialized representation.
2. Resolve the class

   Java locates the corresponding class definition.
3. Check compatibility

   Java checks class descriptors and version identifiers, among other requirements.
4. Reconstruct the object

   For ordinary Serializable classes, Java invokes the first non-serializable superclass's accessible no-argument constructor, not the serializable class's constructor.
5. Restore state

   Java restores eligible fields and referenced objects, using custom hooks where defined.
6. Return the result

   readObject() returns the reconstructed object, or a replacement if a relevant hook is used.

#### Does deserialization call the constructor?
For an ordinary class implementing Serializable, its constructor is not normally called when reconstructing it.
```java
class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    String name;

    Employee() {
        System.out.println("Constructor called");
        name = "Alice";
    }
}
```
Creating the original object prints the message. Deserializing it does not call Employee() again.

This is different from Externalizable, which uses a public no-argument constructor before calling readExternal().

#### Common exceptions
| Exception                  | Common reason                                                    |
|----------------------------|------------------------------------------------------------------|
| `NotSerializableException` | A non-serializable object is encountered                         |
| `InvalidClassException`    | Incompatible class version or invalid serialization requirements |
| `ClassNotFoundException`    | Required class cannot be resolved                                |
| `StreamCorruptedException`  | Invalid or unexpected stream format                              |
| `EOFException`              | The stream ends unexpectedly                                     |
| `IOException`               | General input/output failure                                     |
| `InvalidObjectException`    | Reconstructed object fails validation                            |

Example: If we try to read a plain text file using ObjectInputStream, we may get StreamCorruptedException because the file does not have a valid Java object stream header.

### Security considerations
Native Java deserialization can be dangerous when the input comes from an untrusted source.

Deserialization may execute code in serialization hooks and other class behavior before readObject() returns. A cast after reading the object does not prevent that behavior.

```java
// We should not use this pattern with untrusted input.
Employee employee = (Employee) inputStream.readObject();
```

For application development:
- Avoid native Java object deserialization for untrusted input.
- Prefer a data format such as JSON with explicit, validated schemas and controlled type mapping.
- Where native serialization is necessary, use appropriate ObjectInputFilter restrictions and resource limits, and validate reconstructed data.
- Do not assume serialVersionUID provides security. It is a compatibility mechanism.

#### Java serialization versus JSON
In real applications, serialization is a broader concept than Java's built-in object serialization.

| Feature                    | Java object serialization                                    | JSON                               |
|----------------------------|--------------------------------------------------------------|------------------------------------|
| Representation             | Binary Java object stream                                    | Text                               |
| Human-readable             | No                                                           | Yes                                |
| Cross-language use         | Poor fit                                                     | Common                             |
| Java object graph identity | Supported by default                                         | Usually requires explicit handling |
| Typical usage              | Legacy Java persistence or controlled Java-to-Java transfer | REST APIs and service integration  |
| Common APIs                | `ObjectOutputStream`, `ObjectInputStream`                    | Jackson, Gson                      |

For example, an employee API response might look like:
```java
{
  "id": 101,
  "name": "Alice",
  "department": "Engineering"
}
```
A Java class does not generally need to implement Serializable to be converted to JSON by Jackson or Gson

