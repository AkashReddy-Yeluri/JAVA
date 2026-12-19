### What is Pass-by-Value
A method receives a copy of the value supplied by the caller.

Let's understand this with a simple example.

Imagine you have ₹1,00,000 in your wallet.

You gave a photocopy of your bank balance statement to someone.

They can modify the photocopy, but modifying that photocopy doesn't change your actual bank balance.

Similarly, in pass-by-value, the method receives a copy of the supplied value.

Let's see how Java implements this.

#### How Java passes primitive values
Example:
```java
public class Main {

    public static void changeValue(int number) {

        number = 200;

        System.out.println("Inside method: " + number);
    }

    public static void main(String[] args) {

        int originalNumber = 100;

        changeValue(originalNumber);

        System.out.println("Inside main: " + originalNumber);
    }
}
```
Output:
```text
Inside method: 200
Inside main: 100
```

#### Why is originalNumber still 100 even though we changed number to 200?

Let's understand step by step.

Step 1: Main method execution
```java
int originalNumber = 100;
```
Java creates a local variable:
```text
main() method

VARIABLE:
originalNumber
100
```

Step 2: Method invocation
```java
changeValue(originalNumber);
```
Java passes a copy of the value stored in originalNumber.

The method receives its own parameter variable called number
```text
main() method
originalNumber = 100

changeValue() method
number = 100

Two independent variables containing the same value.
```

Step 3: Change the parameter

inside the methid
```java
number = 200;
```
Only the local parameter variable changes.
```text
main() method
originalNumber = 100

changeValue() method
number = 200
```

Step 4: Method execution finishes

The method returns, and its local variable number is no longer accessible.

The original variable remains unchanged.
```text
Inside method: 200
Inside main: 100
```
Conclusion: Java passes primitive values by value. Changing the copied value does not change the original variable.

#### How Java passes object references

many times we have heard others saying that:

"Java passes objects by reference."

That statement is incorrect. Java always uses pass-by-value.

However, when we pass an object to a method, Java copies the reference value, not the actual object.

Let's understand this carefully.

Consider:
```java
Employee employee = new Employee();
```
Here:
- new Employee() creates an object.
- employee is a reference variable.
- The reference identifies the object.

Think of it like this:
![img.png](objRef.png)
The variable employee holds a reference to the Employee object.

It does not contain the entire Employee object.

Passing an object to a method
```java
class Employee {

    String name;

}

public class Main {

    public static void changeName(Employee employee) {
        employee.name = "Bob";
    }

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.name = "Alice";
        changeName(employee);
        System.out.println(employee.name); //Bob
    }
}
```

**_If Java passes by value, why did the original object's name change?_**

Let's understand.

Step 1: Object creation
```java
Employee employee = new Employee();

employee.name = "Alice";
```
An Employee object is created.

The employee variable holds its reference

Step 2: Calling the method
```java
changeName(employee);
```
Java copies the reference value into the method parameter.

Now both variables refer to the same Employee object.
![img.png](ObjRefExample.png)

Notice something important:

There are two reference variables, but only one Employee object.

Step 3: Modifying the object

Inside the method:
```java
employee.name = "Bob";
```
The method uses its copied reference to access the same object.

It modifies the object's name field.
![img.png](ObjRefExample2.png)

Step 4: Back to main()
```java
System.out.println(employee.name); //Bob
```
The object was modified, so the change is visible through the original reference too.

Important conclusion:

Java passes a copy of the object reference by value. Both references can access the same object.


### Modifying an object vs Reassigning a reference

Case 1: Modifying the original object
```java
class Employee {

    String name;

}

public class Main {

    public static void changeEmployee(Employee employee) {

        employee.name = "Bob";

    }

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.name = "Alice";

        changeEmployee(employee);

        System.out.println(employee.name); //Bob

    }
}
```
Why?

Because the method modifies the object to which both references point.


Case 2: Reassigning the method parameter

Now consider:
```java
class Employee {

    String name;

}

public class Main {

    public static void changeEmployee(Employee employee) {

        employee = new Employee();

        employee.name = "Bob";

    }

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.name = "Alice";

        changeEmployee(employee);

        System.out.println(employee.name); //Alice

    }
}
```
Why?

Let's understand:

Step 1: Initially, the original reference points to Employee object A.
```text
main.employee → Object A
name = "Alice"
```
Step 2: The method receives a copy of the reference.

Both references point to Object A.

Step 3: This statement executes:
```java
employee = new Employee();
```
A new object (Object B) is created.

The method's local reference is now changed to point to Object B.
```text
main()
employee → Object A
name = "Alice"

changeEmployee()
employee → Object B
name = "Bob"
```
Step 4: The method finishes.

The original reference in main() still points to Object A.

Therefore:
```java
System.out.println(employee.name); //Aliece
```
If we want Bob here To print Bob, we need to modify the existing object's property instead of creating a new object inside the method.
```java
  public static void changeEmployee(Employee employee) {

        employee.name = "Bob";

    }
```

or we can return the new object and assign it back to employee object
```java
class Employee {
    String name;
}

public class Main {

    public static Employee changeEmployee(Employee employee) {

        Employee newEmployee = new Employee();
        newEmployee.name = "Bob";

        return newEmployee;
    }

    public static void main(String[] args) {

        Employee employee = new Employee();
        employee.name = "Alice";

        employee = changeEmployee(employee);

        System.out.println(employee.name);
    }
}
```

