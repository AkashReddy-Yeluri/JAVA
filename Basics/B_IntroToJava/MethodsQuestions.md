Q.1: Difference Between Parameters and Arguments

Answer:

| Feature | Parameters | Arguments |
|---|---|---|
| **Declaration** | Declared in the method definition | Supplied during the method call |
| **Purpose** | Act as input variables that receive values | Provide actual input values |
| **Terminology** | Also called formal parameters | Also called actual arguments |


Q.2: What will be the O/p
```java
public static int getSalary() {

    return "50000";
}
```
Answer:
This produces a compilation error because a String cannot be returned from a method declared to return int.

Java permits certain compatible conversions, but the returned expression must be compatible with the declared return type

Q.3: Can a method have multiple return statements?

Answer:Yes.
```java
public static String checkBalance(double balance) {

    if (balance >= 5000) {
        return "Sufficient balance";
    }

    return "Insufficient balance";
}
```
Only one of these return statements executes during a particular method invocation.

Q.4: Can we write code after a return statement?

Example:
```java
public static int calculate() {

    return 100;

    System.out.println("Hello");
}
```
Answer: No  it will lead to Compilation error: unreachable statement, Java does not allow unreachable statements after an unconditional return.


Q.5: Can a void method use return?

Answer: Yes, A void method can use return, without a value to exit early from method block 

Example: 
```java
public static void checkBalance(double balance) {

    if (balance <= 0) {
        System.out.println("Invalid balance");
        return;
    }

    System.out.println("Available balance: " + balance);
}
```
Here, return; stops the method when the balance is invalid.
