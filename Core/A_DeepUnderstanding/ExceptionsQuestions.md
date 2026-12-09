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

Q: Can we use try without catch?

Answer: Yes, with the help of finally
```java
try {

    System.out.println("Processing document");

} finally {

    System.out.println("Cleanup completed");
}
```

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

Q: Does finally always execute?

Answer:

It normally executes when control leaves the try/catch construct, including during exception propagation and return. 
However, abrupt JVM termination or process failure can prevent it.
















