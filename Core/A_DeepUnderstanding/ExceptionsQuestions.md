Q: What is the O/p?
```java
public class Example {

    public static int calculate() {

        try {
            return 10;

        } finally {
            return 20;
        }
    }

    public static void main(String[] args) {
        System.out.println(calculate());
    }
}
```

Answer: 20

Why?

The finally block executes before the method actually returns. Its return overrides the pending return from the try block.

======================================================

Q: Can we throw checked exceptions manually?

Answer: Yes
```java
import java.io.IOException;

public class DocumentService {

    public void validateDocument() throws IOException {

        throw new IOException("Unable to read document");
    }
}
```
No throws declaration is required.

======================================================

Q: Can we use try without catch?

Answer: Yes, with the help of finally
```java
try {

    System.out.println("Processing document");

} finally {

    System.out.println("Cleanup completed");
}
```

======================================================

Q: Can we write try-catch inside try-catch?

Answer: Yes. This is called nested try-catch.

```java
try {

    System.out.println("Outer try");

    try {

        int result = 10 / 0;

    } catch (ArithmeticException e) {

        System.out.println("Inner catch");
    }

} catch (Exception e) {

    System.out.println("Outer catch");
}
```
The inner catch handles the exception, so it does not reach the outer catch

======================================================

Q: Can we rethrow an exception?

Answer: Yes

Rethrowing means catching an exception and throwing it again.
```java
try {

    int result = 10 / 0;

} catch (ArithmeticException e) {

    System.out.println("Logging the exception");

    throw e;
}
```
The original exception continues propagating after the logging statement.

======================================================

Q: Does finally always execute?

Answer:

It normally executes when control leaves the try/catch construct, including during exception propagation and return. 
However, abrupt JVM termination or process failure can prevent it.

======================================================

Q: What is stack trace?

Answer:

A stack trace shows the sequence of method calls that led to an exception.

It helps developers identify:
- Which exception occurred.
- Where it originated.
- Which methods called the method where it occurred.
- The path through the application.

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
A simplified stack trace might look like:
```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
    at Application.methodC(Application.java:18)
    at Application.methodB(Application.java:14)
    at Application.methodA(Application.java:10)
    at Application.main(Application.java:6)
```
Read it from top to bottom:
1. Exception occurred in methodC().
2. methodC() was called by methodB().
3. methodB() was called by methodA().
4. methodA() was called by main().

The first application frame is generally the location where the exception was thrown.

#### **Important Stack Trace Methods**

| Method | Purpose |
|---|---|
| `printStackTrace()` | Prints the stack trace. |
| `getStackTrace()` | Returns stack frames as an array of `StackTraceElement` objects. |
| `getCause()` | Returns the underlying cause, if available. |
| `getMessage()` | Returns the exception message. |

======================================================

Q: When should you create a custom checked exception?

Answer:

Use a checked custom exception when the caller should be explicitly required to consider the failure and has a reasonable way to respond.

For example:
- A document import operation fails because the selected file is unavailable.
- A report cannot be generated because a required external data source is unavailable.
- A user-selected document format cannot be processed, and the caller can request another format.

The key consideration is whether the caller has a meaningful recovery or alternative action.

======================================================

Q: When should you create a custom unchecked exception?

Answer:

Use it when the failure represents:
- Invalid method arguments.
- An operation that is not valid in the current application state.
- A violated business invariant.
- A programming or usage error that the caller is not necessarily expected to handle at every call site.

For example:
- A document is already archived.
- An account is not active.
- An approval operation is attempted in an invalid state.
- A required application configuration is missing.

The exact choice depends on the application's error-handling design. A business-related failure is not automatically checked or unchecked.

======================================================

Q: Should we create a separate exception class for every failure?

Answer: No


Creating too many exception classes can make an application unnecessarily complicated.

For example, creating separate classes for:
- DocumentNameMissingException
- DocumentTitleMissingException
- DocumentDescriptionMissingException
- DocumentCategoryMissingException
  
may not be useful if all these conditions represent the same broader validation failure and require identical handling.

Instead, we can create a common exception:
```java
public class DocumentValidationException
        extends RuntimeException {

    public DocumentValidationException(String message) {
        super(message);
    }
}
```
Then we can use meaningful messages:
```java
throw new DocumentValidationException(
    "Document title is required"
);
```
```java
throw new DocumentValidationException(
    "Document category is required"
);
```
**Note** : Create separate exception classes when the distinction is useful for handling, recovery, logging, API responses, or application design.

======================================================

Q: Can we create a custom exception without constructors?

Answer:

Yes. Java provides inherited constructors only through explicit constructor calls, not automatic constructor inheritance. If no constructor is declared, Java generates a default no-argument constructor that invokes the parent's no-argument constructor, if accessible.

========================================================

Q: Can a try block exist without catch in Java when resources are used?

Yes! In Java, a try block can exist without a catch block when using Try-with-resources.

Example:
```java
try (FileReader fr = new FileReader("test.txt")) {
    System.out.println("Reading file...");
}
```
Why is it allowed?
- In normal Java try, a catch or finally block is mandatory.
- In try-with-resources, a catch or finally block is optional.
- Java automatically closes the declared resources after execution, even if an exception occurs.
- Any exception that is not handled inside the method is propagated to the caller.

So, A try block without catch or finally is allowed in Java if it declares at least one resource using try-with-resources syntax.

