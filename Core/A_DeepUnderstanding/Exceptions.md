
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

we cannot use exception types that are related by inheritance in the same multi-catch declaration.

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
Exception propagation is the process through which an exception moves from the method where it occurs to its calling methods until a suitable catch block handles it.

In Java, if a method encounters an exception and does not handle it, the exception is passed to its caller.

If that caller also does not handle it, the exception moves further up the call stack.

This continues until:
- A matching catch block handles the exception, or
- The exception reaches the top of the thread's call stack without being handled.

In the second case, the thread terminates because of the uncaught exception.

Understanding method calls and the call stack:

Before understanding exception propagation, we need to understand the call stack.

The call stack is a memory structure used by a thread to keep track of method calls.

Whenever a method is called, Java creates a stack frame for that method.

A stack frame generally contains information such as:
- Method parameters.
- Local variables.
- Intermediate computation information.
- Return information.

When a method finishes executing, its stack frame is removed.

Java follows the LIFO principle:

**Last In, First Out.**

Example: Normal method execution
```java
public class Application {

    public static void main(String[] args) {

        methodA();
    }

    public static void methodA() {

        methodB();
    }

    public static void methodB() {

        methodC();
    }

    public static void methodC() {

        System.out.println("Inside method C");
    }
}
```
Execution sequence:
1. JVM starts main().
2. main() calls methodA().
3. methodA() calls methodB().
4. methodB() calls methodC().
5. methodC() executes and finishes.
6. Control returns to methodB().
7. Control returns to methodA().
8. Control returns to main().

#### How exception propagation works
```java
public class Application {

    public static void main(String[] args) {

        methodA();
    }

    public static void methodA() {

        methodB();
    }

    public static void methodB() {

        methodC();
    }

    public static void methodC() {

        int result = 10 / 0;
    }
}
```
Here, methodC() throws ArithmeticException.

But none of the methods handle it.

What happens?
1. The exception occurs inside methodC().
2. Java checks whether methodC() has a matching catch block.
3. There is no matching catch block.
4. The exception propagates to methodB().
5. Java checks methodB() for a matching catch block.
6. There is no matching catch block.
7. It propagates to methodA().
8. It then propagates to main().
9. If no handler is found, the exception reaches the thread's uncaught exception handler.


The thread terminates.
![img.png](ExceptionPropogation.png)

**Note**: Exception propagation does not mean Java executes the remaining statements in each method. Once an exception leaves a method, its remaining normal statements are skipped.

#### Handling an exception in an intermediate method
An exception does not necessarily need to reach the top-level method.

Any method in the call chain can handle it.

Let's modify the previous example.
```java
public class Application {

    public static void main(String[] args) {

        methodA();

        System.out.println("Application continues");
    }

    public static void methodA() {

        methodB();
    }

    public static void methodB() {

        try {

            methodC();

        } catch (ArithmeticException e) {

            System.out.println("Exception handled in methodB");
        }

        System.out.println("MethodB completed");
    }

    public static void methodC() {

        int result = 10 / 0;
    }
}
```
O/p:
```text
Exception handled in methodB
MethodB completed
Application continues
```
Why?
- methodC() throws the exception.
- methodB() catches it.
- Once handled, normal execution resumes after the try-catch construct in methodB().
- methodA() and main() continue normally.

This is the fundamental idea behind exception propagation.

#### Exception propagation with checked exceptions
An important distinction:

Checked exceptions cannot be propagated without satisfying Java's compile-time exception rules.

Consider:
```java
import java.io.IOException;

public class DocumentService {

    public void readDocument() {

        throw new IOException("Unable to read document");
    }
}
```
This does not compile.

Why?

IOException is a checked exception. The method must catch it or declare it.

Correct version:
```java
import java.io.IOException;

public class DocumentService {

    public void readDocument() throws IOException {

        throw new IOException("Unable to read document");
    }
}
```
Now the exception can propagate to the calling method, provided that caller also handles or declares it.

Example:
```java
import java.io.IOException;

public class Application {

    public static void main(String[] args) {

        try {

            DocumentService service = new DocumentService();

            service.readDocument();

        } catch (IOException e) {

            System.out.println("Document reading failed");
        }
    }
}
```

#### What about unchecked exceptions?
Unchecked exceptions do not require throws declarations.
```java
public class Calculator {

    public void calculate() {

        int result = 10 / 0;
    }
}
```
This compiles even though it can throw ArithmeticException.

If nobody catches it, it propagates automatically.

| Feature | Checked Exception | Unchecked Exception |
|---|---|---|
| Can propagate? | Yes | Yes |
| Must declare or catch in each applicable method? | Yes | No |
| Must caller catch it? | No, caller may declare it using `throws` instead | No |
| Propagation at runtime | Yes | Yes |


### Exception handling boundaries
An exception handling boundary is a point in an application where an exception is deliberately caught, processed, translated, or converted into an appropriate response.

Different application layers have different responsibilities.

Consider a typical Java application:
```text
Client / Browser
       |
       v
Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
Database
```

Let's understand where exceptions should normally be handled.

**_Repository layer_**

The repository communicates with the database.

Its responsibility is to execute database operations.

For example:
```java
public class DocumentRepository {

    public void saveDocument() throws SQLException {

        // Database insert operation
    }
}
```
The repository may allow an exception to propagate to the service layer.

It should not catch an exception merely to print a message and continue as if the operation succeeded.

**_Service layer_**
The service layer contains business logic.

It may:
- Handle failures when it can meaningfully recover.
- Translate technical exceptions into meaningful application exceptions.
- Roll back or coordinate transactions through the application's transaction-management mechanism.
- Allow exceptions to propagate when another layer is responsible for handling them.
  
 
Example:
```java
public class DocumentService {

    private DocumentRepository repository;

    public void saveDocument() {

        try {

            repository.saveDocument();

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Unable to save document",
                    e
            );
        }
    }
}
```
Here, the service translates a low-level database exception into a higher-level unchecked exception.

Notice the second constructor argument, e. This preserves the original exception as the cause.

We will study this in more detail when we cover custom exceptions and exception best practices.

**_Controller layer_**

The controller is close to the external client.

Its responsibility may include converting an application failure into an appropriate HTTP response.

Exception boundaries in a layered application

| Layer | Typical Responsibility |
|---|---|
| Repository | Performs data access and exposes meaningful data-access failures. |
| Service | Applies business rules, recovers where possible, and translates exceptions when appropriate. |
| Controller | Converts application failures into suitable client responses. |
| Global Exception Handler | Centralizes API error responses and logging. |

**Note**: There is no universal rule that every exception must be caught in the controller. Handle exceptions where you have enough context to make a meaningful decision.

#### Exception chaining
Exception chaining means wrapping one exception inside another while preserving the original exception as its cause.

Why is this useful?

Suppose the repository throws SQLException.

The service layer may not want to expose database-specific implementation details to its callers.

Instead, it can throw a meaningful application-level exception while retaining the original cause.
```java
public class DocumentService {

    public void saveDocument() {

        try {
            // Database operation
        } catch (SQLException e) {

            throw new IllegalStateException("Document could not be saved", e);
        }
    }
}
```
Here:
- IllegalStateException is the new exception.
- SQLException is the original cause.
- The original exception is preserved for debugging.

We can retrieve the original exception using:
```java
catch (IllegalStateException e) {

    Throwable originalCause = e.getCause();

    System.out.println(originalCause);
}
```
This is different from throwing a new exception without preserving the original cause.

Bad example:
```java
catch (SQLException e) {

    throw new RuntimeException("Save failed");
}
```
The original cause is lost.

Better:
```java
catch (SQLException e) {

    throw new RuntimeException("Save failed", e);
}
```

### Custom Exceptions in Java
The real-world applications often have business-specific failure conditions that cannot be clearly represented by generic Java exceptions.

For example, consider a document management application.

It may encounter situations such as:
- A document does not exist.
- A document is already archived.
- A user does not have permission to access a document.
- A document cannot be modified because it is locked.
- A document has an invalid approval status.

Java does not provide built-in exceptions specifically for these business conditions.

We can create our own exceptions to represent them.

These are called custom exceptions or user-defined exceptions.

**_Definition_**: A custom exception is an exception class created by a developer to represent a specific application or business-related failure.

#### How to create a custom exception
Creating a custom exception generally involves three steps.

Step 1: Create a class that extends an exception class.

Step 2: Define constructors to accept meaningful messages and, when appropriate, an underlying cause.

Step 3: Throw the custom exception when the relevant condition occurs.

General syntax:
```java
public class MyCustomException extends Exception {

    public MyCustomException(String message) {
        super(message);
    }
}
```
Here:
- MyCustomException is our custom exception.
- extends Exception makes it a checked exception.
- super(message) passes the message to the parent Exception class.

Let's understand the two types of custom exceptions.

**_Custom checked exceptions_**

A custom checked exception is created by extending Exception directly or another checked exception class.

Because it is checked, the compiler requires the method to handle it or declare it using throws.

**Example: Document approval failure**

Suppose a document cannot be approved because it has not completed the verification process.

This is a business-specific condition.

We can create a custom checked exception.

Step 1: Create the exception class
```java
public class DocumentApprovalException extends Exception {

    public DocumentApprovalException(String message) {
        super(message);
    }
}
```
Because it extends Exception rather than RuntimeException, it is checked.

Step 2: Throw the exception from the service
```java
public class DocumentService {

    public void approveDocument(boolean verified)
            throws DocumentApprovalException {

        if (!verified) {

            throw new DocumentApprovalException(
                "Document must be verified before approval"
            );
        }

        System.out.println("Document approved successfully");
    }
}
```
Notice:
```java
throws DocumentApprovalException
```
The method declares the checked exception.

Step 3: Handle the exception in the caller
```java
public class Application {

    public static void main(String[] args) {

        DocumentService service = new DocumentService();

        try {

            service.approveDocument(false);

        } catch (DocumentApprovalException e) {

            System.out.println(e.getMessage());
        }
    }
}
```
Output:
```text
Document must be verified before approval
```
Execution flow
1. main() calls approveDocument(false).
2. The service checks whether the document is verified.
3. Since it is not verified, it throws DocumentApprovalException.
4. The exception propagates to main().

**_Custom unchecked exceptions_**

A custom unchecked exception is created by extending RuntimeException.

The compiler does not require methods to catch or declare it.

Example: Document is already archived

Suppose an application does not allow users to modify archived documents.

Attempting to modify an archived document violates the application's object or business state.

We can create a custom unchecked exception.

Step 1: Create the exception class
```java
public class DocumentAlreadyArchivedException
        extends RuntimeException {

    public DocumentAlreadyArchivedException(String message) {
        super(message);
    }
}
```

Step 2: Throw it from the service
```java
public class DocumentService {

    public void modifyDocument(boolean archived) {

        if (archived) {

            throw new DocumentAlreadyArchivedException(
                "Archived documents cannot be modified"
            );
        }

        System.out.println("Document modified successfully");
    }
}
```

Step 3: Handle it if necessary
```java
public class Application {

    public static void main(String[] args) {

        DocumentService service = new DocumentService();

        try {

            service.modifyDocument(true);

        } catch (DocumentAlreadyArchivedException e) {

            System.out.println(e.getMessage());
        }
    }
}
```

Output:
```text
Archived documents cannot be modified
```
Notice that the service method does not need a throws declaration.

This is because DocumentAlreadyArchivedException extends RuntimeException.

### **Checked vs Unchecked Custom Exceptions**

| Feature | Custom Checked Exception | Custom Unchecked Exception |
|---|---|---|
| Parent class | `Exception` | `RuntimeException` |
| Compiler enforcement | Yes | No |
| Must handle or declare? | Yes | No |
| Typical purpose | Failure the caller should explicitly consider | Invalid state, argument, or business invariant |
| Example | `DocumentApprovalException` | `DocumentAlreadyArchivedException` |

Remember:
```java
public class MyCheckedException extends Exception {
}
```

```java
public class MyUncheckedException extends RuntimeException {
}
```
The parent class determines the exception category.

### Resource management in Java
A resource is something an application acquires and uses that must be released after use.

Unlike ordinary Java objects, some objects hold external resources such as database connections, file handles, and network connections that should not remain occupied unnecessarily.

#### **Common Examples of Resources**

| Resource | Purpose | What Happens If Not Closed? |
|---|---|---|
| `FileInputStream` | Reads file data. | File handle may remain occupied. |
| `BufferedReader` | Reads text efficiently. | Underlying stream may remain open. |
| `Connection` | Connects to a database. | Database connection remains occupied. |
| `Statement` | Executes SQL statements. | Database resources may remain occupied. |
| `ResultSet` | Holds query results. | Database cursor/resources may remain occupied. |
| `Socket` | Enables network communication. | Network connection may remain open. |

#### Why should we close resources?
Imagine a banking application that opens a database connection whenever a customer checks their account balance.

```java
Connection connection = DriverManager.getConnection(url, username, password);

// Retrieve account balance

connection.close();
```
The close() method releases the database connection.

But what happens if an exception occurs before connection.close()?
```java
Connection connection =
        DriverManager.getConnection(url, username, password);

int balance = 10000;

int result = balance / 0; // ArithmeticException

connection.close(); // Never executed
```
When the exception occurs, normal execution stops. Therefore, connection.close() is never reached.

This can cause a resource leak.

#### What is a resource leak?
A resource leak happens when an application acquires a resource but fails to release it properly.

For example, if database connections are repeatedly left open:
- Available database connections may become exhausted.
- New requests may fail to obtain connections.
- Application performance may degrade.
- The application may eventually fail to process database requests.

**_Note_**: Garbage collection does not guarantee that external resources are released immediately. We should explicitly manage resources.

#### Traditional resource cleanup using try-finally
Before Java 7, developers commonly used try-finally to ensure resources were closed.

_Example_: Banking database connection
```java
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BankingApplication {

    public static void main(String[] args) {

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(
                    "jdbc:sqlserver://localhost:1433;databaseName=BankDB;encrypt=true;trustServerCertificate=true",
                    "db_user",
                    "db_password"
            );

            System.out.println("Database connected successfully");

        } catch (SQLException e) {

            System.out.println("Database operation failed");

        } finally {

            if (connection != null) {

                try {
                    connection.close();
                    System.out.println("Connection closed");

                } catch (SQLException e) {
                    System.out.println("Unable to close connection");
                }
            }
        }
    }
}
```
How does this work?
1. Initially, connection is null.
2. The try block attempts to establish a database connection.
3. The application performs its database operation.
4. Whether the operation succeeds or an exception occurs, the finally block executes during ordinary Java control flow.
5. The connection is closed if it was successfully initialized.

#### Problems with traditional try-finally
**Problem 1: Too much code**

We must manually check whether the resource is null and close it.

**Problem 2: Multiple resources become complicated**

Consider a banking transaction query that uses:
- Connection
- PreparedStatement
- ResultSet

We need to close all three resources carefully, generally in reverse order.

**Problem 3: Closing exceptions can hide the original exception**

Suppose:
- The SQL query throws an exception.
- Closing the connection also throws an exception.

If the cleanup code is not written carefully, the closing exception may replace the original SQL exception.

Java introduced try-with-resources to make resource management easier and safer.

#### What is try-with-resources
Try-with-resources is a Java feature introduced in Java 7 that automatically closes resources after they have been used.

Instead of manually calling close(), we declare resources inside the parentheses of the try statement.

Syntax:
```java
try (ResourceType resource = new ResourceType()) {

    // Use the resource

} catch (Exception e) {

    // Handle exception
}
```
The resource is automatically closed when execution leaves the try block.

**Example: Reading a bank statement**

Suppose a banking application receives a text file containing transaction details and needs to read it.
```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BankStatementReader {

    public static void main(String[] args) {

        try (BufferedReader reader = new BufferedReader(new FileReader("bank-statement.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {

            System.out.println(
                    "Unable to read bank statement: " + e.getMessage()
            );
        }
    }
}
```
What happens internally?
1. Java creates the BufferedReader.
2. Execution enters the try block.
3. The application reads the bank statement.
4. The try block finishes.
5. Java automatically calls reader.close().
6. If closing fails, Java handles the exception according to try-with-resources rules.

We don't need to write: `reader.close();`

Java takes care of it.

**_Note_**: The resource is automatically closed when the try block exits normally or because of an `exception`, `return`, or `break`.


### AutoCloseable interface

(Just think in the all the logics that are being executed in try How does Java know which resources should be automatically closed?)

The Answer is AutoCloseable interface

It was introduced in Java7

```java
public interface AutoCloseable {

    void close() throws Exception;
}
```
Any class that implements AutoCloseable can be used as a resource in try-with-resources.

The close() method contains the cleanup logic.

_Example_: Custom banking resource

Imagine a banking application has a custom transaction processor that temporarily holds resources while processing a transaction.

We can make that class implement AutoCloseable.
```java
class TransactionProcessor implements AutoCloseable {

    public void processTransaction() {

        System.out.println("Processing bank transaction...");
    }

    @Override
    public void close() {

        System.out.println("Releasing transaction processor...");
    }
}
```
Using try-with-resources:
```java
public class BankingApplication {

    public static void main(String[] args) {

        try (TransactionProcessor processor = new TransactionProcessor()) {
            processor.processTransaction();
        }

        System.out.println("Application continues...");
    }
}
```
Output:
```text
Processing bank transaction...
Releasing transaction processor...
Application continues...
```
Notice that we never explicitly called close().

Java automatically invoked it.

Execution flow:
![img.png](AutoCloseableExecutionFlow.png)

Important point
A resource must implement either:
- AutoCloseable
- Closeable (which extends AutoCloseable)

Otherwise, it cannot be directly declared as a try-with-resources resource.

#### Difference between AutoCloseable and Closeable
Both interfaces are used for resource cleanup.

However, they are not identical.

**_AutoCloseable_**
```java
public interface AutoCloseable {
    void close() throws Exception;
}
```
- Introduced in Java 7.
- General-purpose resource cleanup interface.
- close() can declare Exception.

**_Closeable_**
```java
public interface Closeable extends AutoCloseable {
    void close() throws IOException;
}
```
- Part of Java I/O.
- Specifically designed for I/O resources.
- close() declares IOException, which is narrower than Exception.

#### Comparison: AutoCloseable vs Closeable

| Feature | AutoCloseable | Closeable |
|---|---|---|
| Introduced | Java 7 | Java 5 |
| Package | `java.lang` | `java.io` |
| Parent interface | None | `AutoCloseable` |
| `close()` exception | `Exception` | `IOException` |
| Purpose | General resource cleanup | I/O resource cleanup |

**Note:** Every `Closeable` is an `AutoCloseable`, but not every `AutoCloseable` is a `Closeable`.

#### Managing multiple resources
In real applications, we often use multiple resources together.

Consider a banking application retrieving a customer's transaction history.

It needs:
1. A database connection.
2. A prepared statement.
3. A result set.

Try-with-resources allows us to declare all three in a single try statement.

Syntax
```java
try (
    ResourceType resource1 = new ResourceType();
    ResourceType resource2 = new ResourceType()
) {

    // Use resources

}
```
Resources are separated using semicolons.

Example: Multiple custom banking resources
```java
class BankConnection implements AutoCloseable {

    public BankConnection() {
        System.out.println("Bank connection opened");
    }

    @Override
    public void close() {
        System.out.println("Bank connection closed");
    }
}

class TransactionQuery implements AutoCloseable {

    public TransactionQuery() {
        System.out.println("Transaction query initialized");
    }

    @Override
    public void close() {
        System.out.println("Transaction query closed");
    }
}

public class BankingApplication {

    public static void main(String[] args) {

        try (
            BankConnection connection = new BankConnection();
            TransactionQuery query = new TransactionQuery()
        ) {
            System.out.println("Fetching transaction history...");
        }
    }
}
```
O/p:
```text
Bank connection opened
Transaction query initialized
Fetching transaction history...
Transaction query closed
Bank connection closed
```
Why is the closing order reversed?

Resources are closed in the reverse order of their declaration.

This is called Last In, First Out (LIFO).

| Order | Operation |
|---:|---|
| 1 | Connection opened |
| 2 | Query initialized |
| 3 | Query closed |
| 4 | Connection closed |

The last resource opened is the first resource closed.

This is important because one resource may depend on another.

For example:
- A ResultSet depends on a PreparedStatement.
- A PreparedStatement depends on a Connection.

Therefore, it is good to close the result set first, then the statement, and finally the connection.

#### Existing resources in try-with-resources (Java 9)
Normally, we declare a resource inside the parentheses.
```java
try (BufferedReader reader = new BufferedReader(new FileReader("bank-statement.txt"))) {

    System.out.println(reader.readLine());

}
```
But Java 9 introduced the ability to use an existing resource variable in try-with-resources.

The variable must be final or effectively final.

Example:
```java
BufferedReader reader =
        new BufferedReader(
                new FileReader("bank-statement.txt"));

try (reader) {
    System.out.println(reader.readLine());
}
```
Here, we do not declare a new variable inside the parentheses.

We reuse the existing variable.

#### Suppressed exceptions
Let's understand the problem first.

Imagine a banking application processing a transaction.

Two things happen:
- The transaction processing operation throws an exception.
- The resource's close() method also throws an exception.

Which exception should Java report?

The exception from the transaction processing operation is generally more important because it represents the original failure.

The exception from close() should not hide it.

Java handles this using suppressed exceptions.

Example
```java
import java.io.IOException;

class BankTransactionResource implements AutoCloseable {

    public void processTransaction() throws IOException {

        throw new IOException(
                "Transaction processing failed"
        );
    }

    @Override
    public void close() throws IOException {

        throw new IOException(
                "Unable to release transaction resource"
        );
    }
}

public class BankingApplication {

    public static void main(String[] args) {

        try (
            BankTransactionResource resource =
                    new BankTransactionResource()
        ) {

            resource.processTransaction();

        } catch (Exception e) {

            System.out.println(
                    "Main exception: " + e.getMessage()
            );

            for (Throwable suppressed : e.getSuppressed()) {

                System.out.println(
                        "Suppressed exception: "
                                + suppressed.getMessage()
                );
            }
        }
    }
}
```
Output:
```text
Main exception: Transaction processing failed
Suppressed exception: Unable to release transaction resource
```
Let's Understand the execution step by step
1. BankTransactionResource is created.
2. The try block starts.
3. resource.processTransaction() throws an IOException.
4. Java starts closing the resource.
5. resource.close() also throws an IOException.
6. Java preserves the transaction-processing exception as the primary exception.
7. Java attaches the closing exception as a suppressed exception.
8. The catch block receives the primary exception.

![img.png](SuppressedException.png)

#### How do we retrieve suppressed exceptions?
Java provides: `getSuppressed()`

It returns an array of Throwable objects containing the suppressed exceptions.

`Throwable[] suppressedExceptions = e.getSuppressed();`

We can loop through them:
```java
for (Throwable suppressed : e.getSuppressed()) {

    System.out.println(suppressed.getMessage());
}
```
**_Note_**: If we only print e.getMessage(), we will see the primary exception's message, not the suppressed exception's message. Inspect getSuppressed() or print the full stack trace to examine them.


#### What if the try block succeeds but close() fails?
This is another tricky situation.

Suppose the transaction-processing operation completes successfully, but closing the resource throws an exception.

In this case, there is no primary exception from the try block.

Therefore, the exception from close() itself is thrown.

Example
```java
import java.io.IOException;

class BankTransactionResource implements AutoCloseable {

    public void processTransaction() {

        System.out.println("Transaction processed successfully");
    }

    @Override
    public void close() throws IOException {

        throw new IOException(
                "Unable to close transaction resource"
        );
    }
}

public class BankingApplication {

    public static void main(String[] args) {

        try (
            BankTransactionResource resource =
                    new BankTransactionResource()
        ) {

            resource.processTransaction();

        } catch (IOException e) {

            System.out.println(
                    "Exception: " + e.getMessage()
            );
        }
    }
}
```
O/P:
```text
Transaction processed successfully
Exception: Unable to close transaction resource
```
#### **Understand the Two Scenarios**

| Scenario | Result |
|---|---|
| Try block throws, close succeeds | Try-block exception is thrown. |
| Try block throws, close throws | Try-block exception is primary; close exception is suppressed. |
| Try block succeeds, close throws | Close exception is thrown. |
| Try block succeeds, close succeeds | No exception. |

#### Difference between getSuppressed() and getCause()
Both methods help us understand exceptions, but they serve different purposes.

**_getCause()_**

Returns the underlying exception that caused the current exception.

This is commonly used in exception chaining.
```java
try {

    throw new SQLException(
            "Bank database connection failed"
    );

} catch (SQLException e) {

    throw new RuntimeException(
            "Unable to retrieve account details",
            e
    );
}
```
Here:
- Outer exception: RuntimeException
- Cause: SQLException

We can retrieve it using: `e.getCause();`

**_getSuppressed()_**

Returns exceptions that occurred during resource cleanup while another exception was already being thrown.

| Feature | `getCause()` | `getSuppressed()` |
|---|---|---|
| Purpose | Identifies the underlying cause of an exception. | Identifies additional suppressed failures. |
| Common usage | Exception chaining | Try-with-resources |
| Return type | `Throwable` | `Throwable[]` |
| Number | At most one direct cause | Zero or more suppressed exceptions |

**Note**: Cause and suppressed exceptions represent different relationships. A suppressed exception is not necessarily the cause of the primary exception.


### Practical example: JDBC with try-with-resources
Imagine a banking application that retrieves a customer's transaction history.

A typical JDBC flow uses:
- Connection
- PreparedStatement
- ResultSet

Complete example
```java
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionRepository {

    public static void main(String[] args) {

        String url =
                "jdbc:sqlserver://localhost:1433;"
                + "databaseName=BankDB;"
                + "encrypt=true;"
                + "trustServerCertificate=true";

        String username = "db_user";
        String password = "db_password";

        String sql =
                "SELECT transaction_id, amount, transaction_type "
                + "FROM transactions "
                + "WHERE account_id = ?";

        try (
            Connection connection =
                    DriverManager.getConnection(
                            url, username, password
                    );

            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, 1001);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    int transactionId =
                            resultSet.getInt("transaction_id");

                    double amount =
                            resultSet.getDouble("amount");

                    String type =
                            resultSet.getString("transaction_type");

                    System.out.println(
                            transactionId + " - "
                            + amount + " - "
                            + type
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Unable to retrieve transaction history: "
                    + e.getMessage()
            );
        }
    }
}
```
What happens here?
1. A database connection is established.
2. A prepared statement is created.
3. The account ID is supplied as a parameter.
4. The SQL query executes.
5. A result set is returned.
6. Records are read using resultSet.next().
7. The result set is closed when its inner try block ends.
8. The prepared statement is closed when its outer try block ends.
9. Finally, the database connection is closed.

Closing order:
The effective resource closing order is:
1. ResultSet
2. PreparedStatement
3. Connection

This is important because dependent resources should be released before the resources they depend on.

