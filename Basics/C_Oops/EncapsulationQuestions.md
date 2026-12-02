Q.1: Is encapsulation possible without getters and setters?

Answer:
Yes. A class can expose specific business operations without providing getters or setters.

For example, a bank account can provide deposit() and withdraw() without exposing a setBalance() method.

Q.2: Is making all fields private sufficient to achieve good encapsulation?

Answer:
No. If methods expose internal mutable objects or accept invalid values, the class may still have poor encapsulation.

Q.3: Can a setter contain validation logic?

Answer:
Yes. A setter can validate incoming data before updating a field.

Q.4: Can we have a getter without a setter?

Answer:
Yes. This provides read-only access through that API.

Q.5: Can we have a setter without a getter?

Answer:
Yes. A class can allow modification without allowing callers to read the value directly.

Q.6: What is defensive copying?

Answer:
Creating a copy of an object or collection before exposing it, so external code cannot directly modify the internal object.

Q.7: Will this code compile?
```java
class Student {
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18) {
            this.age = age;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();

        s.setAge(15);

        System.out.println(s.getAge());
    }
}
```

Answer:
Yes, output: 0

Explanation: The field is an instance variable of type int, so it receives the default value 0. The setter rejects 15, and the original value remains unchanged.

Q.8 : Can constructor validation be skipped if a setter already has validation?
```java
class Student {
    private int age;

    public Student(int age) {
        this.age = age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    public int getAge() {
        return age;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student(-10);
        System.out.println(s.getAge());
    }
}
```

Answer: -10

Explanation:

The constructor directly assigns the invalid value. Setter validation does not protect constructor initialization.

Validate input in both places, preferably using a shared validation method.

#### Real-World Design Questions

| No. | Interview Question | Expected Answer |
|---:|---|---|
| 12 | A bank balance must never become negative. How would you design it? | Private balance with validated `deposit()` and `withdraw()` methods |
| 13 | An employee ID can be read but never changed. How? | Private `final` field with a getter |
| 14 | Why is a public setter for every private field not good design? | It permits unnecessary state changes and can bypass business rules |
| 15 | How do you protect a private list from external modification? | Defensive copy or unmodifiable view |
| 16 | Where should validation happen? | In the constructor and every relevant state-changing method |
| 17 | Can encapsulation exist without getters and setters? | Yes. Expose business operations instead |
| 18 | What is the difference between data hiding and encapsulation? | Data hiding restricts access; encapsulation is the broader design principle |
| 19 | Can a class be poorly encapsulated even if all fields are private? | Yes. For example, by exposing mutable internal objects |
| 20 | Should a bank account expose `setBalance()`? | Usually no. Expose operations such as `deposit()` and `withdraw()` |
