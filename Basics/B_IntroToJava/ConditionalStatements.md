# Conditional Statements

Conditional statements allow a Java program to make decisions and execute different blocks of code depending on whether a condition is true or false.

In simple terms, conditional statements help a program decide what to do in different situations.

For example, consider an online shopping application:
- If the user is logged in, allow access to the account.
- If the available balance is sufficient, allow the purchase.
- Otherwise, display an appropriate message.

Without conditional statements, a program would simply execute instructions one after another without making decisions. 

Types of Conditional Statements in Java:
1. if statement
2. if-else statement
3. if-else-if ladder
4. Nested if statement
5. switch statement


#### 1. The if Statement

The if statement executes a block of code only when a specified condition evaluates to true.

Syntax:
```text 
if (condition) {
// Code executes when condition is true
}
```

Example:

Suppose an online shopping application provides free delivery when the order amount is greater than or equal to ₹1,000
```java
public class IfExample {
    public static void main(String[] args) {

        int orderAmount = 1500;

        if (orderAmount >= 1000) {
            System.out.println("You are eligible for free delivery.");
        }

        System.out.println("Thank you for shopping!");
    }
}
```
O/p:
```text
You are eligible for free delivery.
Thank you for shopping!
```
How does it work?
1. Java evaluates orderAmount >= 1000.
2. Since 1500 >= 1000 is true, the if block executes.
3. After executing the block, Java continues with the next statement.

Note:
- The condition must produce a boolean result (true or false).
- If the condition is true, the block executes.
- If the condition is false, the block is skipped.
- The if statement does not require an else block.

#### 2. The if-else Statement
The if-else statement allows a program to choose between two alternatives.
- If the condition is true, the if block executes.
- If the condition is false, the else block executes.

Syntax:
```java
if (condition) {
// Executes when condition is true
} else {
// Executes when condition is false
}
```

Example:

Check whether a customer has sufficient balance to purchase a product.
```java
public class IfElseExample {
public static void main(String[] args) {
        double availableBalance = 2500;
        double productPrice = 3000;

        if (availableBalance >= productPrice) {
            System.out.println("Purchase successful!");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}
```
Output:
Insufficient balance.

How does it work?
1. Java evaluates availableBalance >= productPrice.
2. 2500 >= 3000 is false.
3. Therefore, the else block executes.

Real-world example: Even or odd
```java
public class EvenOddExample {
public static void main(String[] args) {
        int number = 17;
        if (number % 2 == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
    }
}
```
Output:
Odd number

The modulus operator returns the remainder. If the remainder after dividing by 2 is zero, the number is even; otherwise, it is odd.

Note: An if-else statement always executes exactly one of its two branches.

#### 3. if-else-if Ladder
The if-else-if ladder is used when we need to check multiple conditions and execute the block corresponding to the first condition that evaluates to true

Syntax:
```java
if (condition1) {
    // Executes if condition1 is true
} else if (condition2) {
    // Executes if condition2 is true
} else if (condition3) {
    // Executes if condition3 is true
} else {
    // Executes if all conditions are false
}
```
Java checks conditions from top to bottom.

As soon as a condition evaluates to true, its corresponding block executes, and the remaining conditions are skipped.

Example: Grade calculation
```java
public class GradeExample {
public static void main(String[] args) {

        int marks = 85;

        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else if (marks >= 40) {
            System.out.println("Grade D");
        } else {
            System.out.println("Fail");
        }
    }
}
```
Output:
Grade B

How it works?

| Condition | Evaluation | Action |
|---|---|---|
| `marks >= 90` | `false` | Skip |
| `marks >= 75` | `true` | Execute Grade B |
| `marks >= 60` | Not checked | Skip |
| `marks >= 40` | Not checked | Skip |
| `else` | Not checked | Skip |

#### 4. Nested if statement 
A nested if statement means placing one if statement inside another if or else block 

It is useful when a decision depends on another decision

Syntax:
```java
if (condition1) {

    if (condition2) {
        // Executes when both conditions are true
    }

}
```

Example: Online shopping login and purchase validation

Suppose a customer can purchase a product only when:
1. The customer is logged in.
2. The customer has sufficient balance.
```java
public class NestedIfExample {
    public static void main(String[] args) {

        boolean isLoggedIn = true;
        double availableBalance = 5000;
        double productPrice = 3000;

        if (isLoggedIn) {

            System.out.println("User is logged in.");

            if (availableBalance >= productPrice) {
                System.out.println("Purchase successful!");
            } else {
                System.out.println("Insufficient balance.");
            }

        } else {
            System.out.println("Please log in first.");
        }
    }
}
```
O/p
```text
User is logged in.
Purchase successful!
```
How does it work?
1. Java checks isLoggedIn.
2. Since it is true, the outer if block executes.
3. Java then checks the inner condition, availableBalance >= productPrice.
4. Since it is also true, the inner if block executes.

#### 5. The switch statement
The switch statement is used when we want to execute different blocks if code based in the value of a single expression 

It is often used as an alternative to a long if-else-if ladder

Syntax:
```java
switch (expression) {

    case value1:
        // Code
        break;

    case value2:
        // Code
        break;

    case value3:
        // Code
        break;

    default:
        // Code when no case matches
}
```
Understanding its components:

- switch ->	Starts the selection statement
- case ->	Defines a possible matching value
- break ->	Exits the switch statement
- default ->	Executes when no case matches

Example: Selecting a day of the week
```java
public class SwitchExample {
    public static void main(String[] args) {

        int day = 3;

        switch (day) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            default:
                System.out.println("Invalid day");
        }
    }
}
```
O/p: Wednesday

Why is break important?

Consider the following example without break:
```java
int day = 2;

switch (day) {

    case 1:
        System.out.println("Monday");

    case 2:
        System.out.println("Tuesday");

    case 3:
        System.out.println("Wednesday");

    default:
        System.out.println("Invalid day");
}
```
Output:
```text
Tuesday
Wednesday
Invalid day
```
Why?

Because Java supports a behavior called fall-through.

When a case matches, Java continues executing subsequent case blocks until it encounters a break or reaches the end of the switch.

Multiple cases with the same action

We can group multiple case labels when they should execute the same code.
```java
int day = 6;

switch (day) {

    case 1:
    case 2:
    case 3:
    case 4:
    case 5:
        System.out.println("Weekday");
        break;

    case 6:
    case 7:
        System.out.println("Weekend");
        break;

    default:
        System.out.println("Invalid day");
}
```
O/p: Weekend

Modern switch expressions (Java 14 and later): with arrow(->) syntax
```java
int day = 3;

String dayName = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    case 3 -> "Wednesday";
    case 4 -> "Thursday";
    case 5 -> "Friday";
    case 6 -> "Saturday";
    case 7 -> "Sunday";
    default -> "Invalid day";
};

System.out.println(dayName); //Wednesday
```
Advantages:
- No need for break.
- No accidental fall-through between arrow-style cases.
- Can return a value directly.
- Often cleaner and easier to read.

We may also encounter yield when a switch expression needs a multi-statement block:

```java
int day = 3;

String dayName = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    case 3 -> {
        System.out.println("Processing day...");
        yield "Wednesday";
    }
    default -> "Other day";
};
System.out.println(dayName);
```
O/p:
```text
Processing day...
Wednesday
```
