## Bounds

#### What is a bound in Java generics?
A bound restricts the types that can be supplied as type arguments to a generic class, interface or method.

Without a bound:
```java
class Processor<T> {
    private T data;

    public Processor(T data) {
        this.data = data;
    }
}
```
All of these are valid:
```java
Processor<String> text = new Processor<>("Hello");
Processor<Integer> number = new Processor<>(100);
Processor<Order> order = new Processor<>(new Order());
```

But suppose our processor is specifically designed to process employees. Accepting arbitrary types would make the class too general.

We can restrict it:
```java
class PayrollProcessor<T extends Employee> {
    private final T employee;

    public PayrollProcessor(T employee) {
        this.employee = employee;
    }
}
```

Now T must be Employee or a subtype of Employee.
```java
PayrollProcessor<Employee> p1;
PayrollProcessor<FullTimeEmployee> p2;
PayrollProcessor<ContractEmployee> p3;

// Compilation error for:
// PayrollProcessor<Order> p4;
// PayrollProcessor<String> p5;
```
The compiler enforces this restriction before the application runs.

### Upper bounded type parameters
The syntax is:
```java
<T extends ParentType>
```

An upper bound means the supplied type must be the specified type or a subtype of it.

Consider this application domain:
```text
Employee
├── FullTimeEmployee
├── ContractEmployee
└── Intern

Order
Invoice
```
For `<T extends Employee>`:

| Type argument      | Valid? | Reason                              |
|--------------------|--------|-------------------------------------|
| `Employee`         | Yes    | The bound itself is allowed         |
| `FullTimeEmployee` | Yes    | Extends `Employee`                  |
| `ContractEmployee` | Yes   | Extends `Employee`                  |
| `Intern`           | Yes    | Extends `Employee`                  |
| `Order`            | No     | Unrelated type                      |
| `Object`           | No     | Parent of `Employee`, not a subtype  |
| `String`           | No     | Unrelated type                      |

The word upper refers to the upper limit in the type hierarchy. The permitted types are at or below that bound.

#### Let's implement a realistic example
payroll application

Step 1: Create the parent class
```java
abstract class Employee {
    private final String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateSalary();
}
```

Step 2: Create subclasses
```java
class FullTimeEmployee extends Employee {
    private final double monthlySalary;

    public FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}
```
```java
class ContractEmployee extends Employee {
    private final int hoursWorked;
    private final double hourlyRate;

    public ContractEmployee(String name, int hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}
```

Step 3: Create the bounded generic class
```java
class PayrollProcessor<T extends Employee> {
    private final T employee;

    public PayrollProcessor(T employee) {
        this.employee = employee;
    }

    public void process() {
        System.out.println("Employee: " + employee.getName());

        System.out.println("Salary: " + employee.calculateSalary());
    }

    public T getEmployee() {
        return employee;
    }
}
```

Step 4: Use it
```java
FullTimeEmployee fullTime = new FullTimeEmployee("Bob", 80000);

ContractEmployee contract = new ContractEmployee("Alice", 160, 500);

PayrollProcessor<FullTimeEmployee> fullTimeProcessor = new PayrollProcessor<>(fullTime);

PayrollProcessor<ContractEmployee> contractProcessor = new PayrollProcessor<>(contract);

fullTimeProcessor.process();
contractProcessor.process();
```

Output:
```text
Employee: Bob
Salary: 80000.0
Employee: Alice
Salary: 80000.0
```

#### Why is the bound important?
Because the compiler knows that every valid T is an Employee, it allows:
```java
employee.getName();
employee.calculateSalary();
```
Without the bound, T has an implicit upper bound of Object. The compiler cannot assume that an arbitrary object has employee-specific methods.

```java
class PayrollProcessor<T> {
    private T employee;

    public void process() {
        // Compilation error:
        // employee.calculateSalary();
    }
}
```
The bounded version gives us both:
1. Restriction: Only employee types are accepted.
2. Capability: Employee methods can be called without casting.

#### Why not simply use Employee instead of generics?
We absolutely can if we only need the common employee behavior.

```java
class PayrollProcessor {
    private final Employee employee;

    public PayrollProcessor(Employee employee) {
        this.employee = employee;
    }
}
```
The advantage of the generic version is that it preserves the specific type:
```java
FullTimeEmployee employee = fullTimeProcessor.getEmployee();
```
If the processor returned Employee, the caller would only have an Employee reference. Use generics when preserving the relationship between input, stored state and output types is useful.

### Bounded generic methods
A method can declare its own bounded type parameter even if its containing class is not generic.

Syntax:
```java
public static <T extends ParentType>
ReturnType methodName(T value) {
    // Method body
}
```
The type parameter declaration comes before the return type.

Example: Calculate salary for a batch
```java
class PayrollUtils {
    public static <T extends Employee>
    double totalSalary(List<T> employees) {
        double total = 0;

        for (T employee : employees) {
            total += employee.calculateSalary();
        }

        return total;
    }
}
```
Usage:
```java
List<FullTimeEmployee> employees = Arrays.asList(
        new FullTimeEmployee("A", 60000),
        new FullTimeEmployee("B", 90000)
);

double total = PayrollUtils.totalSalary(employees);

System.out.println(total); // 150000.0
```

The same method also accepts a `List<ContractEmployee>`
```java
List<ContractEmployee> contractors = Arrays.asList(
        new ContractEmployee("C", 100, 500),
        new ContractEmployee("D", 120, 600)
);

double total = PayrollUtils.totalSalary(contractors);
```
A `List<String>` is rejected because String does not extend Employee.

#### Why not just accept List<Employee>?
```java
public static double totalSalary(
        List<Employee> employees) {
    // ...
}
```
We cannot pass a `List<FullTimeEmployee>` directly to that method. Although FullTimeEmployee extends Employee, `List<FullTimeEmployee>` does not extend List<Employee>.

The bounded generic method accepts lists of employee subtypes while retaining their element type.

For a method that only reads employees and does not need to preserve a type parameter, a wildcard is often simpler:

```java
public static double totalSalary(
        List<? extends Employee> employees) {
    // ...
}
```

Example: Return the same specific type
```java
public static <T extends Employee>
T highestPaid(T first, T second) {
    return first.calculateSalary() >= second.calculateSalary()
            ? first : second;
}
```

```java
FullTimeEmployee highest =
        highestPaid(
                new FullTimeEmployee("A", 70000),
                new FullTimeEmployee("B", 95000)
        );
```
Here the method preserves the type of its arguments in the return type. If we pass different employee subtypes, the compiler may infer a common supertype instead.


### Bounds with interfaces
Even when the bound is an interface, we use the keyword extends, not implements.
```java
interface Auditable {
    String auditDetails();
}
```

```java
class AuditService<T extends Auditable> {
    public void log(T record) {
        System.out.println(record.auditDetails());
    }
}
```
An application record can implement the interface:
```java
class Payment implements Auditable {
    private final String paymentId;
    private final double amount;

    public Payment(String paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    @Override
    public String auditDetails() {
        return paymentId + ": " + amount;
    }
}
```
```java
AuditService<Payment> audit = new AuditService<>();
audit.log(new Payment("PAY-101", 2500));
```
Any type implementing Auditable is eligible. It doesn't have to extend a particular application class

| Bound                   | Meaning                                          |
|-------------------------|--------------------------------------------------|
| `<T extends Employee>`  | Employee itself or any subclass of Employee       |
| `<T extends Auditable>` | Auditable itself or any type implementing it     |
| `<T extends Number>`    | Number itself or any subclass such as Integer     |
| `<T extends Runnable>`  | Runnable itself or any type implementing it      |

implements is used in a class declaration, not in a type parameter bound.

### Multiple bounds
Sometimes a generic type must satisfy more than one condition.

Syntax:
```java
<T extends ParentClass & InterfaceA & InterfaceB>
```
The & means the type must satisfy all the bounds, not just one of them.

Application example: Approval workflow

Suppose a financial approval system can approve only records that:
- Are business documents.
- Can be audited.
- Can be approved.

```java
abstract class BusinessDocument {
    private final String id;

    public BusinessDocument(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
```
```java
interface Auditable {
    String auditDetails();
}

interface Approvable {
    void approve();
}
```

```java
class ApprovalService<T extends BusinessDocument & Auditable & Approvable> {

    public void process(T document) {
        System.out.println("Document: " + document.getId());
        System.out.println(document.auditDetails());

        document.approve();
    }
}
```

A valid implementation:
```java
class ExpenseClaim extends BusinessDocument implements Auditable, Approvable {

    private boolean approved;

    public ExpenseClaim(String id) {
        super(id);
    }

    @Override
    public String auditDetails() {
        return "Expense claim: " + getId();
    }

    @Override
    public void approve() {
        approved = true;
        System.out.println("Claim approved");
    }
}
```

```java
ApprovalService<ExpenseClaim> service = new ApprovalService<>();

service.process(new ExpenseClaim("EXP-101"));
```

The compiler knows that T has methods from BusinessDocument, Auditable and Approvable

If another document implements only Auditable, it cannot be used as the type argument for this service.

Rules for multiple bounds
1. At most one class bound is allowed.
2. Multiple interface bounds are allowed.
3. If a class bound exists, it must appear first.
4. All bounds must be satisfied.

```java
// Valid:
<T extends BusinessDocument & Auditable & Approvable>

// Valid, assuming both are interfaces:
<T extends Auditable & Approvable>

// Invalid: class must come first
// <T extends Auditable & BusinessDocument>

// Invalid: two class bounds
// <T extends Employee & BusinessDocument>
```
Java does not support an OR bound such as `<T extends Employee | Order>`

### Bounded type parameters with Comparable
A common real-world use case is writing a generic method that compares values.

Suppose we want to find the larger of two values. Without a bound, the compiler cannot assume that T supports comparison.

```java
public static <T extends Comparable<T>>
T max(T first, T second) {
    return first.compareTo(second) >= 0 ? first : second;
}
```

Usage:
```java
System.out.println(max(1200, 950)); // 1200

System.out.println(max("INV-101", "INV-205")); // INV-205
```

Comparable<T> is an interface. The bound requires T to implement comparison against T.

We can also use a domain object:
```java
class Invoice implements Comparable<Invoice> {
    private final String id;
    private final double amount;

    public Invoice(String id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public int compareTo(Invoice other) {
        return Double.compare(this.amount, other.amount);
    }
}
```

```java
Invoice first = new Invoice("INV-101", 1200);
Invoice second = new Invoice("INV-102", 2500);

Invoice larger = max(first, second);

System.out.println(larger.getAmount()); // 2500.0
```

The method works with any type satisfying the bound, not just numbers.
