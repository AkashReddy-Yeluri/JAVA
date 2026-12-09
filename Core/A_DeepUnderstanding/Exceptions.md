
## Exception
An exception (or exceptional event) is a problem that arises during the execution of a program. When an Exception occurs the normal flow 
of the program is disrupted and the program/Application terminates abnormally

Example:
```java
public class Main {

    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        int result = a / b;

        System.out.println(result);
        System.out.println("Program completed");
    }
}
```
Output:
```text
Exception in thread "main"
java.lang.ArithmeticException: / by zero
```
What happened?
1. Java executes a / b.
2. Division by zero is not valid for integer arithmetic.
3. Java creates an ArithmeticException.
4. Normal execution of the current flow is interrupted.
5. The remaining statements in that flow are skipped unless the exception is handled.

**Note**: An exception is not necessarily a programming mistake. 
It can also represent an expected problem, such as a missing file, invalid user input, or a database connection failure.


### Hierarchy of Exceptions in Java
The root class of the Java exception is Throwable, which is a subclass of the Object class. Exception and Error both the classes are derived from the Throwable class
![img.png](ExceptionHierarchy.png)

### Throwable
Throwable is the superclass of all errors and exceptions in Java that can be thrown using Java's exception mechanism.

In simple terms:

Anything that we throw using throw must be an instance of Throwable or one of its subclasses.

Its declaration is conceptually:
```java
public class Throwable
        implements Serializable {
}
```
Located in the java.lang package.

The actual inheritance relationship is:
```text
java.lang.Object
       |
       v
java.lang.Throwable
       |
       +----------------------+
       |                      |
       v                      v
   Error                  Exception
                              |
                              v
                      RuntimeException
```

Both Error and Exception extend Throwable.

```java
public class Main {

    public static void main(String[] args) {

        try {
            throw new Exception("Something went wrong");
        }
        catch (Throwable t) {
            System.out.println(t.getMessage()); //Something went wrong
        }
    }
}
```
Why can we catch an Exception using Throwable?

Because Exception inherits from Throwable.

#### **Important Methods of `Throwable`**

| Method | Purpose |
|---|---|
| `getMessage()` | Returns the exception message. |
| `toString()` | Returns the exception class name and message. |
| `printStackTrace()` | Prints exception details and stack trace. |
| `getCause()` | Returns the underlying cause, if present. |
| `initCause()` | Sets the cause when permitted. |
| `getStackTrace()` | Returns an array of stack trace elements. |

Example:
```java
public class Main {

    public static void main(String[] args) {

        try {
            int result = 10 / 0;
        }
        catch (Throwable t) {

            System.out.println(t.getMessage());

            System.out.println(t.toString());

            t.printStackTrace();
        }
    }
}
```
O/p:
```text
/ by zero
java.lang.ArithmeticException: / by zero
```
The stack trace also shows where the exception occurred.

**Note**: Throwable is the root class of Java's error and exception hierarchy. We generally catch its more specific subclasses instead of catching Throwable directly.

### Error

Error represents serious problems that generally occur outside the normal application-level exceptional conditions.

These problems are commonly related to the JVM, runtime environment, or resource limitations.

Examples:
- JVM running out of memory.
- Stack overflow.
- Failure during class initialization.
- Internal JVM problems.

```java
public class Error extends Throwable {
}
```
#### Should we catch Error?
Generally, no.

Errors usually indicate serious conditions that normal application code is not expected to recover from reliably.

Catching an OutOfMemoryError does not mean the application has enough memory to continue operating safely.

There can be specialized infrastructure or diagnostic scenarios where catching certain errors is justified, but ordinary application code should not use Error as a routine exception-handling mechanism.


### Types of exception
The Exception branch contains two important categories:
1. Checked exceptions.
2. Unchecked exceptions (RuntimeException and its subclasses).

#### Checked exceptions
A checked exception is an exception that the Java compiler checks at compile time.

If a method may throw a checked exception, the caller must either:
- Handle it using try-catch, or
- Declare it using throws, allowing the exception to propagate.

Example:
```java
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try {
            FileReader reader = new FileReader("report.txt");
        }
        catch (IOException e) {
            System.out.println("Unable to read file");
        }
    }
}
```
FileReader may throw FileNotFoundException, which is a checked exception.

The compiler requires us to handle it or declare it.

Example:
```java
import java.io.FileReader;
import java.io.IOException;

public class ReportReader {

    public void readReport() throws IOException {

        FileReader reader = new FileReader("report.txt");
    }
}
```
Here, we declare throws IOException.

We are telling the caller that this method may produce an IOException.

We are not handling the exception inside the method.

#### Common Checked Exceptions

| Exception | Typical Situation |
|---|---|
| `IOException` | An input/output operation fails. |
| `FileNotFoundException` | The requested file cannot be found or opened. |
| `SQLException` | A database operation fails. |
| `ClassNotFoundException` | The requested class cannot be located. |
| `InterruptedException` | A thread is interrupted while waiting or sleeping. |
| `ParseException` | A parsing operation fails in APIs that declare it. |

**Note**: FileNotFoundException is a subclass of IOException. SQLException is a direct subclass of Exception

#### When should you use checked exceptions?
Use a checked exception when the caller can reasonably be expected to take a meaningful action after the failure.

For example, consider a document import feature.

A file might not exist or might be inaccessible.

The calling code could:
- Ask the user to select another file.
- Display a meaningful error.
- Retry the operation.
- Choose an alternative file.

#### Unchecked Exceptions
An unchecked exception is an exception that occurs at the time of execution. These are also called as Runtime Exceptions. These include programming bugs, such as logic errors 
or improper use of an API. Runtime exceptions are ignored at the time of compilation.

Its hierarchy:
```java
public class RuntimeException extends Exception {
}
```
![img.png](RuntimeException.png)
Unlike checked exceptions, the compiler does not force us to catch or declare a RuntimeException.

#### ArithmeticException
This exception occurs when a program encounters an error in arithmetic operations
```java
public class Main {

    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        int result = a / b;
    }
}
```
O/p : java.lang.ArithmeticException: / by zero

#### NullPointerException
This exception is raised when a null object is referred to in a program. 
NullPointerException is the most important and common exception in Java.
```java
public class Main {

    public static void main(String[] args) {

        String username = null;

        System.out.println(username.length());
    }
}
```
O/p: java.lang.NullPointerException

Why?

The reference username does not point to a String object. 
Calling an instance method through that null reference causes a NullPointerException.

In general terms you are trying to get the raitha from fridge and there is no fridge, it will lead to raithaPointerException/NullPointerException because here fridge is null

#### ArrayIndexOutOfBoundsException
This exception is thrown when an array is accessed using an illegal index. The index used is more than the size of the array
```java
public class Main {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};

        System.out.println(numbers[5]);
    }
}
```
O/p: java.lang.ArrayIndexOutOfBoundsException

The valid indexes are 0, 1, and 2. Index 5 does not exist.

#### IllegalArgumentException
This exception is thrown when invalid arguments are passed to any method in the program.
```java
public class UserService {

    public void updateAge(int age) {

        if (age <= 0) {
            throw new IllegalArgumentException(
                    "Age must be positive"
            );
        }
    }
}
```
#### **Common `RuntimeException` Subclasses**

| Exception | Typical Situation |
|---|---|
| `NullPointerException` | Calling a method or accessing a field through a `null` reference. |
| `ArithmeticException` | Invalid arithmetic operation, such as integer division by zero. |
| `ArrayIndexOutOfBoundsException` | Accessing an invalid array index. |
| `StringIndexOutOfBoundsException` | Accessing an invalid string index. |
| `NumberFormatException` | Invalid string-to-number conversion. |
| `IllegalArgumentException` | A method receives an invalid argument. |
| `IllegalStateException` | An object is not in a suitable state for an operation. |
| `ClassCastException` | Invalid runtime type conversion. |
| `UnsupportedOperationException` | The requested operation is not supported. |


#### Why not make every exception checked?
This is an important design trade-off.

Imagine an application with several layers:
```text
Controller
    |
    v
Service
    |
    v
Repository
    |
    v
Database
```
Suppose a repository operation throws a checked exception.

The exception may need to pass through the service and controller layers.

If every method declares it, the code can become filled with throws declarations:
```java
public void controllerMethod() throws IOException {
    serviceMethod();
}

public void serviceMethod() throws IOException {
    repositoryMethod();
}

public void repositoryMethod() throws IOException {
    // Database or file operation
}
```
This can become difficult to handle, particularly when intermediate layers cannot meaningfully recover from the failure.

It can also create tight coupling between layers because upper layers must know about lower-level exception types.

This does not mean checked exceptions are bad. It means we should choose them based on the responsibilities of the caller.

#### Why not make every exception unchecked?
If every exception is unchecked, the compiler does not force callers to consider failures.

Example:
```java
public void importDocument(String filePath) {

    // May fail while reading the file
}
```
A caller might not realize that this operation can fail because the method signature does not communicate the failure.

This can make it easier to overlook important failure scenarios.

However, method documentation and application-level error handling can still communicate unchecked failure conditions.

The goal is not to use one category everywhere. The goal is to choose the appropriate category for the application's design.

### The five important exception keywords are:

| Keyword | Purpose |
|---|---|
| `try` | Contains code that may produce an exception. |
| `catch` | Handles an exception thrown from the associated `try` block. |
| `finally` | Executes cleanup code after `try`/`catch` processing, whether an exception occurs or not (with certain exceptions, such as JVM termination). |
| `throw` | Explicitly throws an exception. |
| `throws` | Declares exceptions that a method may pass to its caller. |

#### **_try_** block:
A try block contains code that may throw an exception.

Syntax:
```java
try {
    // Code that may throw an exception
}
```
A try block cannot exist independently. It must be followed by at least one catch block or a finally block.

Example:
```java
public class Calculator {

    public void divide(int a, int b) {

        try {
            int result = a / b;

            System.out.println("Result: " + result);
        }
    }
}
```
This code does not compile because the try block has neither catch nor finally.
```java
public class Calculator {

    public void divide(int a, int b) {

        try {
            int result = a / b;

            System.out.println("Result: " + result);

        } catch (ArithmeticException exception) {
            System.out.println("Cannot divide by zero"); // Cannot divide by zero
        }
    }
}
```
When b is zero:
1. Java enters the try block.
2. The division operation throws ArithmeticException.
3. Remaining statements inside the try block are skipped.
4. Java searches for a matching catch block.
5. The matching catch block executes.

The program can continue executing after the exception is handled.

#### The **_catch_** block
A catch block handles an exception thrown from its associated try block.

Syntax:
```java
try {
    // Risky code
} catch (ExceptionType e) {
    // Exception-handling logic
}
```
Here:
- ExceptionType specifies which exception should be caught.
- e is the reference variable holding the exception object.

**Multiple catch blocks**

A single try block can have multiple catch blocks.

For example:
```java
public class DataProcessor {

    public void process(String value, int index) {

        try {

            int number = Integer.parseInt(value);

            int[] data = {10, 20, 30};

            System.out.println(data[index] / number);

        } catch (NumberFormatException e) {

            System.out.println("Invalid numeric value");

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid array index");

        } catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero");
        }
    }
}
```
Each catch block handles a different exception type.

Important: Only the first matching catch block executes for a particular exception.

Why does catch-block order matter?

Consider:
```java
try {
    int result = 10 / 0;

} catch (Exception e) {

    System.out.println("General exception");

} catch (ArithmeticException e) {

    System.out.println("Arithmetic exception");
}
```
This produces a compilation error.

Why?

ArithmeticException is a subclass of Exception.

The first catch block already catches ArithmeticException. Therefore, the second catch block can never be reached.

**Rule**: Always place more specific exception types before their parent exception types.

**Multi-catch**

Java allows to handle multiple unrelated exception types in one catch block.
```java
try {

    int number = Integer.parseInt("KFC");

} catch (NumberFormatException | NullPointerException e) {

    System.out.println("Invalid input: " + e.getMessage());
}
```
This is called multi-catch and was introduced in Java 7.

Use it when different exceptions require the same handling logic.

You cannot use exception types that are related by inheritance in the same multi-catch declaration.

For example, this is invalid:
```java
catch (Exception | ArithmeticException e) {
}
```
Because ArithmeticException is already a subclass of Exception.

#### The **_finally_** block
A finally block contains code that normally executes after the associated try and catch processing.

It is commonly used for cleanup operations.

Syntax:
```java
try {
    // Risky code

} catch (Exception e) {
    // Handle exception

} finally {
    // Cleanup code
}
```
Example: Database connection cleanup

Imagine an application that connects to a database to retrieve report information.

After using the connection, it should be released.
```java
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ReportRepository {

    public void generateReport() {

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(
                "jdbc:sqlserver://localhost:1433;databaseName=Reports;encrypt=true;trustServerCertificate=true",
                "username",
                "password"
            );

            System.out.println("Database connected");

        } catch (SQLException e) {

            System.out.println("Database operation failed");

        } finally {

            try {
                if (connection != null) {
                    connection.close();
                    System.out.println("Connection closed");
                }
            } catch (SQLException e) {
                System.out.println("Failed to close connection");
            }
        }
    }
}
```
This example demonstrates the purpose of finally.

Even if a database operation throws an exception, Java normally executes the finally block before leaving the method.

When does finally execute?

| Situation | Does `finally` Execute? |
|---|---|
| No exception occurs | Yes |
| Exception occurs and is caught | Yes |
| Exception occurs and is not caught | Yes, before exception propagation |
| `return` inside `try` | Normally yes, before the method returns |
| `return` inside `catch` | Normally yes, before the method returns |
| JVM terminates abruptly | Not guaranteed |
| `System.exit()` is called | Not guaranteed |

There are unusual situations, such as JVM termination or process failure, where finally may not execute.

#### The **_throw_** keyword
The throw keyword is used to explicitly throw an exception object.

In simple terms:
- throw creates an exception flow at a particular point in the program.
- It allows us to stop normal execution when a condition is invalid.

Syntax:
```java
throw new ExceptionType("Error message");
```
Example:
```java
public class BankAccount {

    private double balance = 5000;

    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be positive"
            );
        }

        if (amount > balance) {
            throw new IllegalArgumentException(
                "Insufficient balance"
            );
        }

        balance -= amount;

        System.out.println("Withdrawal successful");
    }
}
```
Usage:
```java
public class Application {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.withdraw(7000);

        System.out.println("Transaction completed");
    }
}
```
O/p:
```text
Exception in thread "main" java.lang.IllegalArgumentException:
Insufficient balance
```
The statement after withdraw() is not executed because the exception was not caught.

#### The **_throws_** keyword
The throws keyword declares the exceptions that a method may pass to its caller.

It is written in the method declaration.

Syntax:
```java
public void methodName() throws ExceptionType {
    // Method logic
}
```
Example:
Imagine an application that retrieves documents from a database.

The repository performs the database operation, while the service calls the repository.

Repository:
```java
import java.sql.SQLException;

public class DocumentRepository {

    public void fetchDocument() throws SQLException {

        // Database operation

        throw new SQLException("Database connection failed");
    }
}
```
Service:
```java
import java.sql.SQLException;

public class DocumentService {

    private DocumentRepository repository =
        new DocumentRepository();

    public void processDocument() throws SQLException {

        repository.fetchDocument();

        System.out.println("Document processed");
    }
}
```
Controller:
```java
import java.sql.SQLException;

public class DocumentController {

    private DocumentService service =
        new DocumentService();

    public void handleRequest() {

        try {

            service.processDocument();

        } catch (SQLException e) {

            System.out.println(
                "Unable to process document: " + e.getMessage()
            );
        }
    }
}
```
Here is what happens:
1. The controller calls the service.
2. The service calls the repository.
3. The repository throws SQLException.
4. The service does not handle it; it declares throws SQLException.
5. The exception propagates to the controller.
6. The controller catches and handles it.

This is a common pattern in layered Java applications.

#### Difference between **throw** and **throws**

| Feature | `throw` | `throws` |
|---|---|---|
| Purpose | Explicitly throws an exception | Declares possible exceptions that a method may pass to its caller |
| Location | Inside a method or block | Method declaration |
| Followed by | An exception object | Exception class names |
| Number | Throws one exception object at a time | Can declare multiple exception types |
| Actual exception thrown? | Yes, explicitly throws an exception | No, only declares possible exceptions |
| Checked exception | Must be caught or declared using `throws` | Used to declare checked exceptions |

#### Complete execution flow
Let's understand how all these blocks work together.
```java
public class ExceptionFlow {

    public static void main(String[] args) {

        System.out.println("Application started");

        try {

            System.out.println("Inside try");

            int result = 10 / 0;

            System.out.println("Calculation completed");

        } catch (ArithmeticException e) {

            System.out.println("Inside catch");

        } finally {

            System.out.println("Inside finally");
        }

        System.out.println("Application completed");
    }
}
```
Output:
```text
Application started
Inside try
Inside catch
Inside finally
Application completed
```
Why is Calculation completed missing?

Because the division throws an exception, so the remaining statements inside that try block are skipped.

Execution flow:
![img.png](ExceptionExecutionFlow.png)


### Exception propagation


