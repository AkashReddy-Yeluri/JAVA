## Object Relationships — Association, Aggregation, and Composition
Object relationships describe how two or more objects interact with each other in an application.

In real-world Java applications, objects rarely work independently. They collaborate to perform business operations.

For example, consider a Hospital Management System:
- A Doctor treats Patients.
- A Hospital has Departments.
- A Department contains Doctors.
- A Patient has a MedicalRecord.
  These relationships are not all the same.

Some objects simply interact with each other. Some objects contain other objects, but those contained objects can exist independently. In other cases, one object owns another object so strongly that its lifecycle depends on the owner.

Java represents these relationships through:
1. Association
2. Aggregation
3. Composition

| Relationship | Meaning | Main Idea |
|---|---|---|
| Association | One object interacts with another object | Uses / Knows |
| Aggregation | One object contains another independent object | Has-a, weak ownership |
| Composition | One object strongly owns another object | Has-a, strong ownership |


### 1. Association
Association in Java is a connection or relation between two separate classes that are set up through their objects. 
Association relationship indicates how objects know each other and how they are using each other’s functionality.

Consider a hospital:
- A Doctor treats a Patient.
- A Patient consults a Doctor.
- Both Doctor and Patient can exist independently.
  A doctor does not stop existing when a patient is discharged.

Similarly, a patient does not stop existing when a doctor leaves the hospital.
![img.png](AssociationUml.png)

#### Implementing Association in Java
Let's implement a Doctor and Patient relationship.

Doctor.java
```java
class Doctor {

    String doctorName;

    Doctor(String doctorName) {
        this.doctorName = doctorName;
    }

    void treatPatient(Patient patient) {

        System.out.println(
            doctorName + " is treating " + patient.patientName
        );
    }
}
```
Patient.java
```java
class Patient {

    String patientName;

    Patient(String patientName) {
        this.patientName = patientName;
    }
}
```
Main.java
```java
public class Main {

    public static void main(String[] args) {

        Doctor doctor = new Doctor("Dr. Doom");

        Patient patient = new Patient("Bob");

        doctor.treatPatient(patient);
    }
}
```
O/p:
```text
Dr. Doom is treating Bob
```
Explanation:

Look at this method:`void treatPatient(Patient patient)`

The Doctor receives a Patient object as a method parameter.

This establishes a relationship between the two objects.

Notice:
- Doctor does not create the Patient.
- Patient does not create the Doctor.
- Both objects can exist independently.
- Doctor simply interacts with Patient.

This is association.

#### Types of Association
Association can be classified based on the direction and number of objects involved.

A. **Unidirectional Association**

Unidirectional association means one object knows about another object, but the reverse relationship is not maintained.

Example:

A Doctor knows which Patients they are treating, but the Patient object does not maintain a reference to the Doctor.
```java
import java.util.List;

class Doctor {

    String doctorName;

    List<Patient> patients;

    Doctor(String doctorName, List<Patient> patients) {

        this.doctorName = doctorName;
        this.patients = patients;
    }
}

class Patient {

    String patientName;

    Patient(String patientName) {
        this.patientName = patientName;
    }
}
```
Here, Doctor maintains references to Patients, but Patient does not maintain a reference to Doctor.

B. **Bidirectional Association**

Bidirectional association means both objects know about each other.

Example:
- Doctor knows their Patients.
- Patient knows their Doctor.
```java
import java.util.ArrayList;
import java.util.List;

class Doctor {

    String doctorName;

    List<Patient> patients = new ArrayList<>();

    Doctor(String doctorName) {
        this.doctorName = doctorName;
    }

    void addPatient(Patient patient) {

        patients.add(patient);

        patient.setDoctor(this);
    }
}

class Patient {

    String patientName;

    Doctor doctor;

    Patient(String patientName) {
        this.patientName = patientName;
    }

    void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
}
```
Here:
- Doctor maintains a list of Patients.
- Patient maintains a reference to Doctor.
  Both objects know about each other.

**Important**: In bidirectional relationships, we must maintain consistency. 
If we update one side but not the other, the object graph can become inconsistent.

#### Association Based on Multiplicity

Multiplicity describes how many objects can participate in a relationship.

| Relationship | Meaning | Example |
|---|---|---|
| One-to-One | One object is associated with one object | Person and Passport |
| One-to-Many | One object is associated with multiple objects | Doctor and Patients |
| Many-to-One | Multiple objects are associated with one object | Patients and Hospital |
| Many-to-Many | Multiple objects are associated with multiple objects | Students and Courses |

For example, in a university:
- One student can enroll in multiple courses.
- One course can have multiple students.

### Aggregation
Aggregation is a specialized form of association where one object contains or groups another object, but the contained object can exist independently.

In simple terms:

Aggregation represents a weak has-a relationship.

Consider a University Management System.
- A University has multiple Departments.
- A Department can exist independently of a particular University.
- If a University closes, its Department objects do not necessarily have to be destroyed.

#### Implementing Aggregation in Java

Department.java
```java
class Department {

    String departmentName;

    Department(String departmentName) {

        this.departmentName = departmentName;
    }

    void displayDepartment() {

        System.out.println(departmentName);
    }
}
```
University.java
```java
import java.util.List;

class University {

    String universityName;

    List<Department> departments;

    University(String universityName, List<Department> departments) {

        this.universityName = universityName;

        this.departments = departments;
    }

    void displayUniversity() {

        System.out.println("University: " + universityName);

        for (Department department : departments) {

            department.displayDepartment();
        }
    }
}
```
Main.java
```java
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Department computerScience =
                new Department("Computer Science");

        Department electronics =
                new Department("Electronics");

        University university = new University(
                "ABC University",
                Arrays.asList(computerScience, electronics)
        );

        university.displayUniversity();
    }
}
```
O/p:
```text
University: ABC University
Computer Science
Electronics
```
Explanation:

Notice how the Department objects are created:
```java
Department computerScience = new Department("Computer Science");
```
They are created independently of the University.

Later, we pass them to the University:
```java
University university = new University(
        "ABC University",
        Arrays.asList(computerScience, electronics)
);
```
The University contains references to existing Department objects.

The University does not own their entire lifecycle.

If the University object becomes unreachable, the Department objects can still be referenced elsewhere.

For example:
```java
Department department =
        new Department("Computer Science");

University university =
        new University(
            "ABC University",
            Arrays.asList(department)
        );

university = null;

System.out.println(department.departmentName);
```
O/p:
```text
Computer Science
```
**Note**: Aggregation is a conceptual relationship. Java does not provide a special aggregation keyword. We implement it using object references.

#### Characteristics of Aggregation
1. It represents a weak has-a relationship.
2. One object contains references to other objects.
3. Both objects can have independent lifecycles.
4. The contained object can exist without the containing object.
5. The contained object may be shared with other objects.

### Composition
Composition is a specialized form of association where one object strongly owns another object.

In simple terms:

Composition represents a strong has-a relationship where the contained object's lifecycle is managed by the owning object.

Example:

A Car has an Engine.
- An Engine is a component of a particular Car in this model.
- The Car creates and owns its Engine.
- The Engine is not designed to be independently shared between multiple Cars.
- When the Car is destroyed, its Engine is no longer part of the application's object model.
![img.png](CarUml.png)
Here:
- Car is the whole.
- Engine is the part.
- Car owns Engine.
- Engine's lifecycle is controlled by Car.

#### Implementing Composition in Java
Engine.java
```java
class Engine {

    String engineType;

    Engine(String engineType) {

        this.engineType = engineType;
    }

    void start() {

        System.out.println(engineType + " engine started");
    }
}
```
Car.java
```java
class Car {

    private Engine engine;

    Car(String engineType) {

        this.engine = new Engine(engineType);
    }

    void startCar() {

        engine.start();

        System.out.println("Car started");
    }
}
```
Main.java
```java
public class Main {

    public static void main(String[] args) {

        Car car = new Car("Petrol");

        car.startCar();
    }
}
```
O/p:
```text
Petrol engine started
Car started
```
Explanation
Look at the Car constructor:
```java
Car(String engineType) {

    this.engine = new Engine(engineType);
}
```
The Car creates its own Engine object.

The Engine is managed as part of the Car.

Notice that we are not passing an existing Engine object from outside.

The Car is responsible for creating and maintaining its Engine.

#### Characteristics of Composition
1. It represents a strong has-a relationship.
2. The containing object owns the contained object.
3. The contained object is generally not shared independently.
4. The containing object controls the contained object's lifecycle.
5. It helps represent tightly connected components.

**Important technical clarification**: Java does not automatically destroy an object when its owner is destroyed. 
Java uses garbage collection based on object reachability. Composition is a design-level ownership relationship, not an automatic memory-management feature.

![img.png](ObjectRelationship.png)

## Composition vs Inheritance: The Actual Difference
Both inheritance and composition help us reuse code, but they achieve code reuse differently.

| Feature | Inheritance | Composition |
|---|---|---|
| Relationship | IS-A | HAS-A |
| Implementation | `extends` | Object reference |
| Code reuse | Inherits methods and fields | Delegates to contained objects |
| Coupling | Generally tighter | Generally looser |
| Flexibility | Behavior determined largely by class hierarchy | Components can be replaced |
| Runtime behavior changes | Limited by inheritance structure | Easier through object replacement |
| Multiple behavior combinations | Can cause subclass explosion | Components can be combined |
| Encapsulation | Child can access inherited protected/public members | Internal component can remain private |
| Best suited for | Genuine type hierarchies | Reusable, interchangeable behaviors |

**Note**: Composition does not mean inheritance is bad. Both are useful. The important thing is selecting the relationship that correctly represents the design.

### Problems with Excessive Inheritance
Inheritance looks simple initially, but an unnecessarily deep or complicated hierarchy can make applications difficult to maintain.

Let's understand the problems through practical examples.

#### Problem 1: Tight Coupling
```java
class Report {

    void generate() {
        System.out.println("Generating report");
    }

    void exportToPDF() {
        System.out.println("Exporting PDF");
    }
}

class SalesReport extends Report {
}

class FinancialReport extends Report {
}
```
Here, both report classes inherit all the functionality of Report.

But imagine that PDF export is not required by every report.

For example:
- Sales reports may be exported to PDF.
- Financial reports may be exported to Excel.
- Audit reports may be exported to CSV.
  The parent class is now responsible for functionality that does not necessarily belong to every child.

We are mixing report generation with export functionality.

This creates unnecessary dependencies.

**Better Design**

Separate the responsibilities.
```java
class PDFExporter {

    void export() {
        System.out.println("Exporting PDF");
    }
}

class ExcelExporter {

    void export() {
        System.out.println("Exporting Excel");
    }
}

class SalesReport {

    private PDFExporter exporter = new PDFExporter();

    void generate() {

        System.out.println("Generating sales report");

        exporter.export();
    }
}
```
Now PDF export is a separate responsibility.

We can change the exporter without changing the entire report hierarchy.

This is one advantage of composition.

#### Problem 2: Subclass Explosion
Suppose we are developing a vehicle application.

we have different vehicles with different characteristics:
- Petrol Car
- Electric Car
- Petrol Bike
- Electric Bike
- Diesel Truck
- Electric Truck

If we try to represent every combination through inheritance, we may end up creating many specialized subclasses.
```text
Vehicle
│
├── PetrolVehicle
│   ├── PetrolCar
│   ├── PetrolBike
│   └── PetrolTruck
│
└── ElectricVehicle
    ├── ElectricCar
    ├── ElectricBike
    └── ElectricTruck
```
Now imagine adding more dimensions:
- Automatic vs Manual transmission.
- Two-wheel drive vs Four-wheel drive.
- Connected vs Non-connected vehicles.

The number of subclasses can grow rapidly.

This is called Subclass Explosion.

Better Design: Composition

Separate the behaviors into independent components.
```java
interface Engine {

    void start();
}

class PetrolEngine implements Engine {

    public void start() {
        System.out.println("Petrol engine started");
    }
}

class ElectricMotor implements Engine {

    public void start() {
        System.out.println("Electric motor started");
    }
}
```
Now create a Car that uses an Engine.
```java
class Car {

    private Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }

    void startCar() {
        engine.start();
    }
}
```
Usage:
```java
public class Main {

    public static void main(String[] args) {

        Car petrolCar = new Car(new PetrolEngine());

        Car electricCar = new Car(new ElectricMotor());

        petrolCar.startCar();

        electricCar.startCar();
    }
}
```
O/p:
```text
Petrol engine started
Electric motor started
```
Now we don't need separate classes for every engine and vehicle combination.

We can combine independent behaviors.
![img.png](SubClassExplosion.png)

#### Problem 3: Changes in Parent Classes Affect Child Classes
Consider:
```java
class Account {

    void withdraw(double amount) {

        System.out.println("Withdrawing: " + amount);
    }
}

class SavingsAccount extends Account {
}

class FixedDepositAccount extends Account {
}
```
Initially, this may appear reasonable.

But suppose Fixed Deposit accounts are not allowed to withdraw money before maturity.

The inherited **withdraw()** method does not represent the correct behavior of every account.

we might override it:
```java
class FixedDepositAccount extends Account {

    @Override
    void withdraw(double amount) {

        throw new UnsupportedOperationException(
            "Premature withdrawal is not allowed"
        );
    }
}
```
Now we have a design problem.

A FixedDepositAccount is an Account, but it cannot support an operation promised by the parent class.

This violates the Liskov Substitution Principle (LSP), which we will connect to this topic later.

The lesson is that inheritance should represent a genuine behavioral relationship, not merely common fields or methods.

### Composition Allows Runtime Flexibility
One of the biggest advantages of composition is that we can change the behavior of an object by replacing its component.

Let's understand this using a notification system.

Suppose an application needs to send notifications through:
- Email
- SMS
- WhatsApp

If we use inheritance, we might create:
```java
class EmailNotification {
    void send() {
        System.out.println("Email sent");
    }
}

class SMSNotification {
    void send() {
        System.out.println("SMS sent");
    }
}

class WhatsAppNotification {
    void send() {
        System.out.println("WhatsApp message sent");
    }
}
```
But what if the same notification service should support different channels depending on the user's preference?

We can use composition.

#### Step 1: Create an Interface
```java
interface NotificationChannel {

    void send(String message);
}
```
The interface defines what every notification channel must do.

#### tep 2: Create Implementations
```java
class EmailChannel implements NotificationChannel {

    public void send(String message) {

        System.out.println("Email: " + message);
    }
}
```
```java
class SMSChannel implements NotificationChannel {

    public void send(String message) {

        System.out.println("SMS: " + message);
    }
}
```
```java
class WhatsAppChannel implements NotificationChannel {

    public void send(String message) {

        System.out.println("WhatsApp: " + message);
    }
}
```
Each implementation has its own behavior.

#### Step 3: Use Composition
```java
class NotificationService {

    private NotificationChannel channel;

    NotificationService(NotificationChannel channel) {

        this.channel = channel;
    }

    void sendNotification(String message) {

        channel.send(message);
    }

    void changeChannel(NotificationChannel channel) {

        this.channel = channel;
    }
}
```
Notice:
```java
private NotificationChannel channel;
```
NotificationService contains a reference to a NotificationChannel.

It does not inherit from EmailChannel or SMSChannel.

#### Step 4: Use Different Implementations
```java
public class Main {

    public static void main(String[] args) {

        NotificationService service =
                new NotificationService(new EmailChannel());

        service.sendNotification("Your account was created");

        service.changeChannel(new SMSChannel());

        service.sendNotification("Your OTP is 123456");
    }
}
```
O/p:
```text
Email: Your account was created
SMS: Your OTP is 123456
```
What happened?
1. Initially, NotificationService uses EmailChannel.
2. We send a notification through email.
3. We replace EmailChannel with SMSChannel.
4. The same NotificationService now sends SMS notifications.

We changed the behavior without creating a new NotificationService subclass.

### Composition Over Inheritance Principle
There is a statement in JAVA `Favor composition over inheritance.`

It means:

When code reuse or behavior sharing is required, prefer composing objects when inheritance does not represent a genuine IS-A relationship.

It does NOT mean that inheritance should never be used.

Why is this principle recommended?
1. Loose coupling

A class depends on an interface or component rather than a specific implementation.

2. Better flexibility

Components can be replaced with different implementations.

3. Better maintainability

Changing one component does not necessarily require modifying an entire class hierarchy.

4. Better testability

You can replace real dependencies with mock or fake implementations during unit testing.

5. Better code reuse

The same component can be reused by unrelated classes.
