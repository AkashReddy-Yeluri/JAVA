## Immutability

Immutability means that an object's state cannot be changed after the object has been created.

An object's state is the collection of values stored in its instance fields.

Consider a BankAccount class:
```java
public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
```
Usage:
```java
BankAccount account = new BankAccount(5000);

account.deposit(1000);

System.out.println(account.getBalance()); // 6000
```
Here, the object's state changes after creation.

Therefore, BankAccount is a mutable class.

Now consider a class representing a person's date of birth:
```java
public class DateOfBirth {

    private final int day;
    private final int month;
    private final int year;

    public DateOfBirth(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }
}
```
Usage:
```java
DateOfBirth dob = new DateOfBirth(15, 8, 1998);

System.out.println(dob.getYear()); // 1998
```
There are no methods to modify the object's state, and its fields are final.

Once created, the object's date cannot be changed.

This is an immutable class.

**Note**: Immutability does not mean that a variable cannot point to another object. It means that the state of the particular object cannot be changed.
```java
DateOfBirth dob = new DateOfBirth(15, 8, 1998);

dob = new DateOfBirth(20, 10, 2000);
```
This is valid. The reference variable dob now refers to a different object. The original object remains unchanged.

#### Mutable vs Immutable Objects

| Mutable Object | Immutable Object |
|---|---|
| State can change after creation | State cannot change after creation |
| Usually has setter or state-modifying methods | Does not expose methods that modify its state |
| Can be modified through references | Cannot be modified through references |
| Requires careful sharing between threads | Easier to share safely between threads |
| Example: `StringBuilder` | Example: `String` |

Example:
```java
// Mutable
StringBuilder builder = new StringBuilder("Java");
builder.append(" Developer");

System.out.println(builder); // Java Developer
```
```java
// Immutable
String language = "Java";

language.concat(" Developer");

System.out.println(language); // Java
```
Why does the second example print "Java"?

Because String is immutable. The concat() method creates and returns a new String; it does not modify the original one.

To retain the result:
```java
language = language.concat(" Developer");

System.out.println(language); // Java Developer
```
The reference now points to the newly created string.

Interview point: An immutable object can still have methods that appear to modify its value. Those methods must return a new object rather than modify the existing object.

### Why is immutability important?
Immutability is useful in application development for several reasons.

1. Prevents accidental modification

Imagine a hospital application storing a patient's registration date.

Once registered, that date should not accidentally change because another service received a reference to the same object.

An immutable object protects that information.

2. Makes code easier to understand

When we receive an immutable object, we know its state will remain unchanged.

we do not have to investigate which other methods might have modified it.

3. Thread safety

Suppose multiple threads access the same configuration object.

If the object is immutable, all threads can safely read its state without worrying that another thread will change it.

4. Safer data sharing

we can pass an immutable object to different classes without worrying that one class will modify the original object's state.

5. Reliable hash-based collections

Immutable objects are particularly useful as keys in HashMap and elements in HashSet.

If an object's fields used in equals() and hashCode() change after insertion, collection lookups can behave unexpectedly.

### How to create an immutable class in Java
Java does not have an immutable keyword.

We create immutable classes by following certain design rules.
Rules for creating an immutable class
1. Declare the class as final so it cannot be subclassed.
2. Declare all instance fields as private.
3. Declare all instance fields as final.
4. Initialize all fields through the constructor.
5. Do not provide setter methods.
6. Do not expose internal mutable objects directly.
7. Make defensive copies of mutable objects when accepting or returning them.
8. Ensure that methods do not modify the object's state.

Example: UserProfile

Imagine an application that stores a user's profile information.
```java
 public final class UserProfile {

    private final int userId;
    private final String username;
    private final String email;

    public UserProfile(int userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }
}
```
Usage:
```java
UserProfile profile =
        new UserProfile(101, "rahul", "rahul@example.com");

System.out.println(profile.getUsername());
System.out.println(profile.getEmail());
```
Why is this class immutable?
- final class: cannot be extended.
- private fields: cannot be accessed directly from outside.
- final fields: cannot be reassigned after initialization.
- No setters: no way to modify fields through the class API.
- String is immutable: returning it directly is safe.

#### Why declare the class as final?
Consider this situation:
```java
public class UserProfile {

    private final String username;

    public UserProfile(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
```
A developer can extend this class:
```java
public class ModifiedUserProfile extends UserProfile {

    private String alternateUsername;

    public ModifiedUserProfile(String username) {
        super(username);
        this.alternateUsername = username;
    }

    public void changeUsername(String newUsername) {
        alternateUsername = newUsername;
    }

    @Override
    public String getUsername() {
        return alternateUsername;
    }
}
```
Now a reference declared as UserProfile could refer to an object whose returned username changes.

Declaring the original class final prevents this kind of subclass-based behavior.

Important point: A final class is a common way to protect an immutable class's design, but it is not the only possible approach. Carefully designed inheritance can also preserve immutability.

#### The problem with mutable objects inside immutable classes
So far, our UserProfile class contained only primitive fields and String fields.

But what happens when a class contains mutable objects?

Consider an application that stores a user's account information, including the date when the account was created.

For this example, we will use Java's mutable Date class.

Problematic implementation
```java
import java.util.Date;

public final class AccountDetails {

    private final int accountId;
    private final Date creationDate;

    public AccountDetails(int accountId, Date creationDate) {
        this.accountId = accountId;
        this.creationDate = creationDate;
    }

    public int getAccountId() {
        return accountId;
    }

    public Date getCreationDate() {
        return creationDate;
    }
}
```
At first glance, this class appears immutable:
- Class is final.
- Fields are private.
- Fields are final.
- No setter methods exist.
  But it is not truly immutable.

Why?

Because Date is mutable.

Let's understand the two problems.

**Problem 1: Modification through the constructor argument**
```java
Date date = new Date();

AccountDetails account =
        new AccountDetails(101, date);

// Modify the original Date object
date.setTime(0);

System.out.println(account.getCreationDate());
```
What happened?
![img.png](ImmutabilityConstructorArgument.png)
The constructor stores the reference passed by the caller.

It does not create a separate Date object.

Therefore, modifying the original date also modifies the date visible through account.

**Problem 2: Modification through the getter**
Even if we solve the constructor problem, another issue remains.
```java
Date date = new Date();

AccountDetails account =
        new AccountDetails(101, date);

// Get the internal Date object
Date returnedDate = account.getCreationDate();

// Modify it
returnedDate.setTime(0);
```
The getter returns the actual internal object reference.

The caller can directly modify the object's internal state.

This violates immutability.

### Defensive copying
Defensive copying means creating a separate copy of a mutable object so that external code cannot modify the internal object through a shared reference.

There are two important places where defensive copying is required.
1. When accepting mutable objects through a constructor.
2. When returning mutable objects through getters.

Let's fix our AccountDetails class.

Correct implementation:
```java
import java.util.Date;

public final class AccountDetails {

    private final int accountId;
    private final Date creationDate;

    public AccountDetails(int accountId, Date creationDate) {
        this.accountId = accountId;

        // Defensive copy
        this.creationDate = new Date(creationDate.getTime());
    }

    public int getAccountId() {
        return accountId;
    }

    public Date getCreationDate() {

        // Return a defensive copy
        return new Date(creationDate.getTime());
    }
}
```
Let's understand both copies.

**Copy 1: Constructor defensive copy**
```java
this.creationDate = new Date(creationDate.getTime());
```
A new Date object is created.

Now the caller's Date and the internal Date are different objects.

**Copy 2: Getter defensive copy**
```java
return new Date(creationDate.getTime());
```
Instead of exposing the internal object, we return a new Date object.

Now the caller can modify the returned date without affecting the internal date.

Visualize the difference
![img.png](DefenciveCopying.png)
Now, modifying the original object or the object returned by the getter cannot modify the internal state.

#### Shallow copy vs Deep copy
Defensive copying can involve either shallow copying or deep copying.

**Shallow copy**

A shallow copy creates a new outer object, but its nested mutable objects are still shared.

Consider:
```java
class Address {

    String city;

    Address(String city) {
        this.city = city;
    }
}
```
```java
class CustomerProfile {

    String name;
    Address address;

    CustomerProfile(String name, Address address) {
        this.name = name;
        this.address = address;
    }
}
```
Now:
```java
Address address = new Address("Hyderabad");

CustomerProfile original = new CustomerProfile("Yaashi", address);

CustomerProfile copy = new CustomerProfile(original.name, original.address);
```
We created a new CustomerProfile object, but both profiles refer to the same Address object.

If we modify: `copy.address.city = "Chennai";`

Then:`System.out.println(original.address.city);`

Output:`Chennai`

The original object is affected because both objects share the same nested reference.

**Deep copy**

A deep copy creates a new outer object and also creates independent copies of its nested mutable objects.
```java
class CustomerProfile {

    String name;
    Address address;

    CustomerProfile(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    CustomerProfile(CustomerProfile other) {
        this.name = other.name;
        this.address = new Address(other.address.city);
    }
}
```
Usage:
```java
Address address = new Address("Hyderabad");

CustomerProfile original = new CustomerProfile("Yaashi", address);

CustomerProfile copy = new CustomerProfile(original);

copy.address.city = "Chennai";

System.out.println(original.address.city); // Hyderabad
System.out.println(copy.address.city);     // Chennai
```
![img.png](DeepCopy.png)


#### Comparison

| Shallow Copy | Deep Copy |
|---|---|
| Creates a new outer object | Creates a new outer object |
| Nested object references are shared | Nested mutable objects are copied independently |
| Faster and simpler | Requires more work and potentially more memory |
| Changes to shared nested objects can affect both objects | Changes to nested objects remain independent |


#### Immutable classes with nested objects
\Suppose we want an immutable CustomerProfile containing an address.

First, make Address immutable:
```java
public final class Address {

    private final String city;
    private final String state;

    public Address(String city, String state) {
        this.city = city;
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }
}
```

Now create the profile:
```java
public final class CustomerProfile {

    private final String name;
    private final Address address;

    public CustomerProfile(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }
}
```

Is defensive copying required here?

No, because:
- String is immutable.
- Address is immutable.
- Neither object exposes a way to change its internal state.
  Sharing immutable objects is safe.

This is an important design principle:

We do not need to defensively copy every object. You need to protect against externally accessible mutable state.

If Address were mutable, we would need to consider defensive copying or redesign it as immutable.

#### Immutability and thread safety
Let's understand why immutable objects are valuable in multithreaded applications.

Suppose multiple threads access a shared configuration object.
```java
public class ApplicationConfig {

    private String environment;

    public ApplicationConfig(String environment) {
        this.environment = environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getEnvironment() {
        return environment;
    }
}
```
One thread may read the environment while another thread changes it.

This can lead to unpredictable behavior if access is not properly coordinated.

Now consider an immutable version:
```java
public final class ApplicationConfig {

    private final String environment;

    public ApplicationConfig(String environment) {
        this.environment = environment;
    }

    public String getEnvironment() {
        return environment;
    }
}
```
Multiple threads can safely read the same instance because its state cannot change.

Does immutability guarantee thread safety?

For a properly designed immutable object, its state is safe to share across threads after it has been safely published.

However, there are important conditions:
- All relevant state must be immutable or safely encapsulated.
- The constructor must not leak this before construction finishes.
- Mutable objects must not be exposed through getters.
- Safe publication still matters for general object-sharing patterns.

Interview distinction:
- Immutable objects are naturally thread-safe for concurrent reading.
- Mutable objects can also be thread-safe using synchronization, locks, atomic classes, or other concurrency mechanisms.

Immutability is one way to achieve thread safety, not the only way.

### Safe object design
Immutability is one part of safe object design.

Safe object design means creating classes that protect their internal state, validate input, control access, and maintain valid object conditions throughout their lifetime.

How?

#### Validate constructor arguments
An object should not be created in an invalid state.

Example:
```java
public final class EmployeeBadge {

    private final int badgeNumber;
    private final String holderName;

    public EmployeeBadge(int badgeNumber, String holderName) {

        if (badgeNumber <= 0) {
            throw new IllegalArgumentException(
                    "Badge number must be positive"
            );
        }

        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException(
                    "Holder name cannot be empty"
            );
        }

        this.badgeNumber = badgeNumber;
        this.holderName = holderName;
    }
}
```
Now invalid objects cannot be constructed through this constructor.

#### Keep fields private
`private final String email;`

Do not expose fields directly:
`public String email; // Avoid`

Private fields allow the class to control access to its state.

#### Avoid exposing mutable internal objects
Avoid:
```java
public List<String> getPermissions() {
    return permissions;
}
```
Prefer returning a defensive copy or an unmodifiable snapshot.

#### Prefer immutable value objects
Examples include:
- Date of birth.
- Money amount and currency.
- Geographic coordinates.
- Configuration values.
- Document metadata.
- User identification details.

Example:
```java
import java.math.BigDecimal;
import java.util.Currency;

public record Money(BigDecimal amount, Currency currency) {

    public Money {
        if (amount == null || currency == null) {
            throw new IllegalArgumentException(
                    "Amount and currency are required"
            );
        }
    }
}
```
BigDecimal and Currency are immutable types, so sharing them is safe.
