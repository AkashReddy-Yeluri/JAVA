Q.1: Can we overload methods by changing only the return type?

Answer: No.
```java
int calculate(int a) {
    return a;
}

double calculate(int a) {
    return a;
}
```
Both methods have the same name and parameter list. The return type alone is insufficient to distinguish overloaded methods.

Q.2: Can we overload static methods?

Answer: Yes
```java
class Calculator {

    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }
}
```

Q.3: Can we overload the main method?

Answer: Yes
```java
public class Main {

    public static void main(String[] args) {
        System.out.println("Original main method");
    }

    public static void main(int number) {
        System.out.println("Overloaded main method");
    }
}
```
The JVM's standard entry point remains main(String[] args); the overloaded method is not automatically invoked as an application entry point.

Q.4: Upcasting vs Downcasting

Answer:

| Upcasting | Downcasting |
|---|---|
| Child to parent | Parent to child |
| Usually automatic | Explicit cast required |
| Generally safe | Can fail at runtime |
| Restricts accessible members to the parent reference type | Allows access to child-specific members after a successful cast |
| Commonly used in polymorphism | Used when child-specific functionality is needed |

Q.5: What happens if the parent reference points to a child object, but the child overrides only one method?

Answer: 
The overridden method executes from the child class. Other accessible inherited methods execute according to their available implementations.

Q.6: Can we achieve runtime polymorphism without using the extends keyword?

Answer;
Yes. We can achieve it using interfaces.

```java
interface Payment {
void process();
}

class CardPayment implements Payment {

    public void process() {
        System.out.println("Card payment");
    }
}

class UPIPayment implements Payment {

    public void process() {
        System.out.println("UPI payment");
    }
}
```

```java
Payment payment = new UPIPayment();

payment.process();
```
Output:
```text
UPI payment
```

Q.7: What is the relationship between polymorphism and abstraction?

Answer:
Abstraction defines a common contract, while polymorphism allows different implementations of that contract to be used through a common reference.

Q.8: Can we override a method and change its parameters?

Answer:
No. Changing parameters creates an overloaded method, not an overridden method.

Q.9: Guess the O/p, (Parent reference and child object)?
```java
class Employee {

    void display() {
        System.out.println("Employee");
    }
}

class Developer extends Employee {

    @Override
    void display() {
        System.out.println("Developer");
    }
}

public class Main {

    public static void main(String[] args) {

        Employee emp = new Developer();

        emp.display();
    }
}
```
Answer: `Developer` 

Reason: Runtime object type determines the overridden method implementation.

Q.10: Guess the O/p, (Overloading with null)
```java
class Test {

    void display(Object obj) {
        System.out.println("Object");
    }

    void display(String str) {
        System.out.println("String");
    }
}

public class Main {

    public static void main(String[] args) {

        Test test = new Test();

        test.display(null);
    }
}
```
Answer: String

Reason: Both methods can accept null, but String is more specific than Object.
