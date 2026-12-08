Q: Does SRP mean one method per class?

Answer: No

Consider:
```java
public class PatientValidator {

    public boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }

    public boolean isValidAge(int age) {
        return age > 0 && age < 130;
    }

    public boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }
}
```
This class has three methods, but all three methods are related to patient validation.

It has one responsibility.

Q: Does OCP mean we should never modify existing code?

Answer:No

This is a common misunderstanding.

OCP does not prohibit all code modifications.

It encourages designing stable parts of the application so that common future extensions do not require changing existing logic.

For example, bug fixes, security changes, and changes in business requirements may still require modifying existing classes.

Q: What exactly does LSP protect?

Answer: LSP protects the behavioral contract between parent and child classes.

A subclass should not unexpectedly:
1. Throw exceptions for operations that the parent promises to support.
2. Require stronger input conditions than the parent.
3. Produce results that violate the parent's expected behavior.
4. Break important assumptions made by the parent class's clients.

Two useful theoretical terms are:

**Preconditions**: What must be true before a method is called.

A subclass should not strengthen the parent's preconditions.

**Postconditions**: What the method guarantees after execution.

A subclass should not weaken the parent's postconditions.




