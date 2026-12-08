 ## SOLID principles

The SOLID principles are a set of design principles intended to make software designs more understandable, flexible, 
and maintainable. These principles, introduced by Robert C. Martin, are widely recognized as the foundation for 
good object-oriented design and programming. The acronym SOLID stands for:

| Letter | Principle | Main Idea |
|:---:|---|---|
| **S** | Single Responsibility Principle (SRP) | A class should have one responsibility. |
| **O** | Open/Closed Principle (OCP) | Open for extension, closed for modification. |
| **L** | Liskov Substitution Principle (LSP) | Child objects should be usable wherever parent objects are expected. |
| **I** | Interface Segregation Principle (ISP) | Prefer smaller, specific interfaces. |
| **D** | Dependency Inversion Principle (DIP) | Depend on abstractions, not concrete implementations. |


### Single Responsibility Principle
The single responsibility principle states that every class must have a single, focused responsibility, a single reason to change.

It does not mean a class should contain only one method.

A class can have multiple methods as long as those methods belong to the same responsibility.

#### Understanding the problem:
Imagine a hospital management application.

We need functionality to:
1. Store patient information.
2. Save patient information in the database.
3. Generate patient registration reports.
4. Send registration confirmation emails.

A developer might implement everything inside one class.

Bad design:
```java
public class PatientService {

    public void registerPatient(Patient patient) {

        // Validate patient
        System.out.println("Patient registered");
    }

    public void savePatient(Patient patient) {

        // Database logic
        System.out.println("Saving to database");
    }

    public void generateReport(Patient patient) {

        // Report generation logic
        System.out.println("Generating report");
    }

    public void sendEmail(Patient patient) {

        // Email sending logic
        System.out.println("Sending email");
    }
}
```
What is wrong with this design?

The class has multiple responsibilities:
- Patient registration.
- Database persistence.
- Report generation.
- Email communication.

Suppose the email provider changes.

We need to modify PatientService.

Suppose the database technology changes from MSSQL to PostgreSQL.

Again, we need to modify PatientService.

Suppose the report format changes.

Again, we need to modify the same class.

This creates several reasons for the class to change.

It also increases the risk of introducing bugs when modifying unrelated functionality.

Now let's apply SRP and separate the responsibilities into different classes

PatientService.java
```java
public class PatientService {

    public void registerPatient(Patient patient) {

        // Registration business logic

        System.out.println("Patient registered");
    }
}
```
PatientRepository.java
```java
public class PatientRepository {

    public void save(Patient patient) {

        // Database persistence logic

        System.out.println("Patient saved");
    }
}
```
PatientReportGenerator.java
```java
public class PatientReportGenerator {

    public void generate(Patient patient) {

        // Report generation logic

        System.out.println("Report generated");
    }
}
```
EmailNotificationService.java
```java
public class EmailNotificationService {

    public void send(Patient patient) {

        // Email communication logic

        System.out.println("Email sent");
    }
}
```
![img.png](SRP.png)

**Note**: SRP is about grouping responsibilities that change for the same reason and separating responsibilities that change for different reasons.


### Open/Closed Principle (OCP)
Software entities should be open for extension but closed for modification.

This means we should be able to introduce new functionality without repeatedly modifying existing, stable code.

#### Understanding the problem
Imagine a document management application that exports documents in different formats.

Initially, the application supports PDF export.
```java
public class DocumentExporter {

    public void export(String type, String content) {

        if (type.equals("PDF")) {
            System.out.println("Exporting PDF");
        }
    }
}
```
Later, the requirement changes.

We need to support:
- PDF
- Word
- Excel 

A developer might keep adding conditions:
```java
public class DocumentExporter {

public void export(String type, String content) {

        if (type.equals("PDF")) {
            System.out.println("Exporting PDF");
        }
        else if (type.equals("WORD")) {
            System.out.println("Exporting Word");
        }
        else if (type.equals("EXCEL")) {
            System.out.println("Exporting Excel");
        }
}
}
```
What happens when a new export format is introduced?

We must modify the existing class.

As the number of formats increases, the class becomes harder to maintain.

This design does not follow OCP well.

lets apply **OCP** here

Instead of checking the format using conditions, define an abstraction.

DocumentExporter.java
```java
public interface DocumentExporter {

    void export(String content);
}
```
Now create separate implementations.

PdfExporter.java
```java
public class PdfExporter implements DocumentExporter {

    @Override
    public void export(String content) {
        System.out.println("Exporting PDF");
    }
}
```

WordExporter.java
```java
public class WordExporter implements DocumentExporter {

    @Override
    public void export(String content) {
        System.out.println("Exporting Word");
    }
}
```

ExcelExporter.java
```java
public class ExcelExporter implements DocumentExporter {

    @Override
    public void export(String content) {
        System.out.println("Exporting Excel");
    }
}
```
Now the client depends on the interface.
```java
public class DocumentService {

    public void exportDocument(
            DocumentExporter exporter,
            String content) {

        exporter.export(content);
    }
}
```
Usage:
```java
DocumentService service = new DocumentService();

DocumentExporter exporter = new PdfExporter();

service.exportDocument(exporter, "Annual Report");
```
If we need CSV export tomorrow, we create a new implementation:
```java
public class CsvExporter implements DocumentExporter {

    @Override
    public void export(String content) {
        System.out.println("Exporting CSV");
    }
}
```
We do not need to change DocumentService.
![img.png](OCP.png)

#### How does polymorphism help OCP?
Polymorphism allows us to work with different implementations through a common interface.

```java
DocumentExporter exporter = new PdfExporter();
exporter.export("Report");
```
Later:
```java
DocumentExporter exporter = new WordExporter();
exporter.export("Report");
```
The calling code remains the same.

The implementation changes, but the client does not need to know the concrete class.

**Note**: OCP is commonly achieved using interfaces, abstraction, polymorphism, composition, and dependency injection.

### Liskov Substitution Principle (LSP)
Objects of a child class should be usable wherever objects of the parent class are expected, without breaking the correctness of the application.

In simple terms:

A child class should behave according to the contract established by its parent class.

#### Understanding the problem
Consider a vehicle hierarchy.
```java
public class Vehicle {

    public void startEngine() {
        System.out.println("Engine started");
    }
}
```
A car extends Vehicle:
```java
public class Car extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Car engine started");
    }
}
```
A motorcycle also extends Vehicle:
```java
public class Motorcycle extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started");
    }
}
```
Both subclasses support the behavior expected from **Vehicle**.

This is a reasonable inheritance relationship.

Now imagine adding an electric scooter that does not have a conventional engine-starting mechanism.
```java
public class ElectricScooter extends Vehicle {

    @Override
    public void startEngine() {
        throw new UnsupportedOperationException(
                "Electric scooter does not have an engine"
        );
    }
}
```
Now consider:
```java
public class VehicleService {

    public void startVehicle(Vehicle vehicle) {
        vehicle.startEngine();
    }
}
```
Usage:
```java
VehicleService service = new VehicleService();

service.startVehicle(new Car());

service.startVehicle(new ElectricScooter());
```
The first call works.

The second call throws an exception.

The ElectricScooter cannot safely substitute for every Vehicle in code that expects startEngine() to work.

This violates LSP.

Let's apply LSP and solve this:

The problem is that the parent class promises behavior that not all child classes can provide.

We should separate the concepts.
```java
public interface Vehicle {

    void move();
}
```
```java
public interface EnginePowered {

    void startEngine();
}
```
Now implement the interfaces
```java
public class Car implements Vehicle, EnginePowered {

    @Override
    public void move() {
        System.out.println("Car is moving");
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started");
    }
}
```
```java
public class ElectricScooter implements Vehicle {

    @Override
    public void move() {
        System.out.println("Electric scooter is moving");
    }
}
```
Now:
- Every Vehicle can move.
- Only engine-powered vehicles promise startEngine().
- No class is forced to provide behavior it cannot support.

#### LSP and inheritance
Remember:
- Inheritance means one class extends another.
- LSP means the inheritance relationship is behaviorally valid.

A class can compile successfully and still violate LSP.

### Interface Segregation Principle (ISP)







































