## Encapsulation

Encapsulation is the process of combining data (variables) and code acting on the data (methods) 
together as a single unit(class). In encapsulation, the variables of a class will be hidden from other 
classes, and can be accessed only through the methods of their current class. 

Therefore, it is also known as data hiding.

In simple terms:
- Keep the data protected inside a class.
- Do not allow other classes to modify it directly.
- Provide methods through which other classes can access or modify it.
- Control what changes are allowed.

To achieve encapsulation in Java −
- Declare the variables of a class as private.
- Provide public setter and getter methods to modify and view the variables values.

Example:
```java
public class Student {
    private String name;
    private int age;

    // Getter method for name
    public String getName() {
        return name;
    }

    // Setter method for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter method for age
    public int getAge() {
        return age;
    }

    // Setter method for age
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }
}

```

Purpose of Encapsulation
- **Data Hiding**: Encapsulation allows the internal representation of an object to be hidden from the outside. Only the necessary details are exposed through a public interface.
- **Increased Flexibility**: By controlling access to the fields of a class, you can change the internal implementation without affecting the external code using the class.
- **Improved Maintainability**: Encapsulation helps in maintaining the code by keeping the fields private and providing public getter and setter methods to modify and view the fields.

Example 2: Encapsulation with Validation

Validation means checking whether the incoming data satisfies certain conditions before accepting it.

The purpose is to protect an object's state from invalid values.
```java
public class BankAccount {
    private double balance;

    // Getter method for balance
    public double getBalance() {
        return balance;
    }

    // Setter method for balance with validation
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}
```
The BankAccount class encapsulates the balance field. 
It provides methods deposit and withdraw to modify the balance, ensuring that only valid operations are performed.

#### Types of Validation

| Validation Type | Example |
|---|---|
| Range validation | Age must be between 1 and 120 |
| Null validation | Name must not be `null` |
| Empty validation | Name must not be empty |
| Format validation | Email must have a valid format |
| Business validation | Withdrawal must not exceed the account balance |
| Uniqueness validation | Employee ID must be unique |


#### Do all private fields need getters and setters?
No.

This is a very important design principle.

Some fields should be readable but not directly modifiable. 
Some should be modifiable only through specific operations. Others should not be exposed at all.

Example:
```java
class BankAccount {

    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
}
```
Here:
- Account number can be read.
- Account number cannot be changed after construction.
- Balance can be read.
- Balance cannot be directly assigned by external classes.
- Balance can change through the deposit() operation.

We deliberately do not provide setBalance().

#### Controlled state changes
Before understanding it, let's understand what state means.

State means the current values of an object's fields at a particular point in time

Example:
```java
class BankAccount {

    private String accountHolder = "Alice";
    private double balance = 50000;
}
```
The current state is:

accountHolder -> Alice
balance ->	50000

If the account holder deposits ₹10,000, the state changes.

The balance becomes ₹60,000.

Encapsulation ensures that this change happens through permitted operations.

Uncontrolled state change
```java
class BankAccount {

    public double balance = 50000;
}
```

Anyone can directly change the balance:
```text
account.balance = -10000;
account.balance = 10000000;
```
There is no control over the object's state.

Controlled state change:
```java
class BankAccount {

    private double balance = 50000;

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be positive"
            );
        }

        balance += amount;
    }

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
    }

    public double getBalance() {
        return balance;
    }
}
```
Usage:
```java
public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.deposit(10000);
        account.withdraw(5000);

        System.out.println(account.getBalance()); //55000.0
    }
}
```
The caller cannot directly assign a new balance. It must request a deposit or withdrawal.

What makes this controlled?
1. The balance is private.
2. The class defines permitted operations.
3. Each operation validates its input.
4. Invalid operations are rejected.
5. The class maintains its own business rules.

This is how we protect an object's state
![img.png](Encapsulation_Control.png)

#### Encapsulation vs data hiding
These terms are closely related, but they are not exactly the same

| Encapsulation | Data Hiding |
|---|---|
| Bundles data and methods into a class and controls access | Restricts direct access to internal data |
| Broader OOP principle | One aspect of encapsulation |
| Achieved through class design and access control | Commonly achieved using `private` |
| Focuses on controlled interaction with an object | Focuses on protecting internal data |

**Interview answer**: Data hiding is achieved by restricting direct access to class members, 
usually through private fields. Encapsulation is the broader mechanism of bundling data and related methods together and providing controlled access to the object's state.

#### Encapsulation vs abstraction
These concepts are often confused

| Encapsulation | Abstraction |
|---|---|
| Protects internal state and controls access | Hides implementation complexity and exposes essential behavior |
| Focuses on how data is accessed and modified | Focuses on what functionality is exposed |
| Commonly implemented using private fields and methods | Commonly implemented using abstract classes and interfaces |
| Example: Private bank balance with deposit/withdraw methods | Example: ATM exposes withdrawal functionality without showing internal banking operations |

Think of an ATM:
- Encapsulation: The account balance cannot be modified directly.
- Abstraction: You can withdraw money without knowing how the banking system processes the transaction internally.

#### Common mistakes in encapsulation

| Mistake | Correct Approach |
|---|---|
| Making every field public | Prefer private fields |
| Making fields private but providing unrestricted setters | Validate data before accepting changes |
| Creating getters and setters for every field automatically | Expose only necessary operations |
| Thinking private fields alone guarantee encapsulation | Also design proper methods and validation |
| Allowing invalid values through constructors | Validate during object creation too |
| Exposing mutable internal objects directly | Consider defensive copying or immutable objects |
| Confusing encapsulation with abstraction | Understand their different purposes |

Mutable objects?

Consider:
```java
import java.util.ArrayList;
import java.util.List;

class Student {

    private List<String> subjects = new ArrayList<>();

    public List<String> getSubjects() {
        return subjects;
    }
}
```
Although subjects is private, this code allows external modification:
```java
Student student = new Student();

student.getSubjects().add("Java");
```
Why?

Because the getter returns the actual internal list reference.

The field is private, but the mutable object is still exposed.

A safer approach for read-only access is:
```java
public List<String> getSubjects() {
    return List.copyOf(subjects);
}
```
Now the caller receives an unmodifiable snapshot of the list rather than the internal list itself.
