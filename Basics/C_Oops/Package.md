## Package
A package in Java is a mechanism used to group related classes, interfaces, enums, and other types together.

Think of a large software application such as an Employee Management System.

It may contain hundreds of classes responsible for different functionalities:
- Employee management
- Authentication
- Database connectivity
- Reporting
- Email notifications
- File processing

Keeping all these classes in a single location would make the application difficult to maintain.

Instead, Java allows us to organize related classes into packages.

For example:
```text
EmployeeManagementSystem
│
└── src
    │
    └── com
        └── company
            │
            ├── employee
            │   ├── Employee.java
            │   ├── EmployeeService.java
            │   └── EmployeeRepository.java
            │
            ├── authentication
            │   ├── LoginService.java
            │   └── User.java
            │
            ├── database
            │   └── DatabaseConnection.java
            │
            └── reporting
                └── EmployeeReport.java
```
Here:
- com.company.employee is a package.
- com.company.authentication is another package.
- com.company.database is another package.
- com.company.reporting is another package.

Each package groups classes related to a particular responsibility

**Note**: A package is primarily a namespace and an access-control mechanism. It is not necessarily a separate application or module.

### Why Do We Need Packages?
Packages solve several problems in Java

1. Organizing classes

Instead of maintaining hundreds of classes together, we group related classes.

2. Avoiding naming conflicts

Two packages can contain classes with the same name.

For example:
```java
com.company.employee.Employee
com.company.contractor.Employee
```
Both classes are named Employee, but they belong to different packages.

Java can distinguish them using their fully qualified names.

3. Access control

Packages work together with access modifiers to control which classes and members can be accessed from other packages.

4. Maintainability

Developers can understand and maintain application code more easily when classes are organized logically.

### Types of Packages in Java
Java packages are generally discussed in two categories.

#### 2.1 Built-in Packages
Built-in packages are packages provided by the Java platform.

They contain predefined classes and interfaces that developers can use.

Some important packages:

| Package | Purpose | Examples |
|---|---|---|
| `java.lang` | Fundamental Java classes | `String`, `Object`, `System`, `Math` |
| `java.util` | Utility classes and collections | `ArrayList`, `HashMap`, `Scanner` |
| `java.io` | Input and output operations | `File`, `FileReader`, `BufferedReader` |
| `java.time` | Date and time API | `LocalDate`, `LocalTime` |
| `java.sql` | Database connectivity | `Connection`, `ResultSet`, `PreparedStatement` |
| `java.net` | Networking | `URL`, `Socket` |
| `java.nio` | Modern file and buffer operations | `Files`, `Path`, `ByteBuffer` |
Example:
```java
import java.util.ArrayList;

public class EmployeeManagement {

    public static void main(String[] args) {

        ArrayList<String> employees = new ArrayList<>();

        employees.add("Rahul");
        employees.add("Kiran");

        System.out.println(employees);
    }
}
```
Here ArrayList belongs to the java.util package

#### 2.2 User-Defined Packages
User-defined packages are packages created by developers to organize their own application classes.

Example:
```java
package com.company.employee;

public class Employee {

    public void display() {

        System.out.println("Employee details");
    }
}
```
Here: 
```java
package com.company.employee;
```
declares that the class belongs to the com.company.employee package.

### Package Declaration
A package declaration specifies which package a Java class or interface belongs to.

Syntax:
```text
package packageName;
```
Example:
```java
package com.company.employee;

public class Employee {

    int employeeId = 101;

    public void displayEmployee() {

        System.out.println("Employee ID: " + employeeId);
    }
}
```
The class Employee belongs to:
```text
com.company.employee
```

#### Important Rules for Package Declarations
1. A package declaration must appear before imports and type declarations.
2. A Java source file can have at most one package declaration.
3. If no package declaration is provided, the class belongs to the unnamed (default) package.
4. The package declaration determines the class's package identity, not just its folder name.
5. The directory structure should normally match the package name.

#### Correct structure:
```text
src/
└── com/
    └── company/
        └── employee/
            └── Employee.java
```
Corresponding declaration:
```java
package com.company.employee;
```

#### What Happens If We Don't Declare a Package?
Consider:
```java
public class Employee {

    public void display() {

        System.out.println("Employee");
    }
}
```
There is no package declaration.

Therefore, the class belongs to the unnamed package.

Important interview point: The unnamed package is not the same as a named package called default.

Also, classes in named packages cannot import classes from the unnamed package.

For real-world applications, it is generally better to use named packages.

#### Package Naming Conventions
Java package names are generally written in lowercase.

Examples:
```text
com.company.employee
com.company.authentication
com.company.database
com.company.reporting
```
A common convention is to use a reversed internet domain name followed by application-specific names.

For example:

If a company owns:`company.com`

It might use:`com.company`

Then organize application components:
```text
com.company.employee
com.company.authentication
com.company.reporting
```
This reduces the possibility of naming conflicts between different organizations.

### Import Statements
An import statement allows us to refer to classes or interfaces from another package using their simple names instead of writing their fully qualified names every time.

Example:
```java
public class Main {

    public static void main(String[] args) {

        java.util.ArrayList<String> employees =
                new java.util.ArrayList<>();

        employees.add("Alice");
        employees.add("Bob");

        System.out.println(employees);
    }
}
```
Here, we are using the fully qualified name of ArrayList.

We can simplify this using an import statement.
```java
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> employees = new ArrayList<>();

        employees.add("Alice");
        employees.add("Bob");

        System.out.println(employees);
    }
}
```
Now we can directly use ArrayList.

**Note**: Import statements improve readability. They do not copy classes into our project or load them into memory.

### Different Ways of Importing Classes
Java supports different import approaches.

A. Importing a Single Class

We can import a specific class.
```java
import java.util.ArrayList;
```

Example:
```java
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
    }
}
```
Only ArrayList is imported.

B. Importing All Types from a Package

We can use the wildcard (*) to import all accessible types declared in a particular package.
```java
import java.util.*;
```
Example:
```java
import java.util.*;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> employees = new ArrayList<>();

        HashMap<Integer, String> employeeMap = new HashMap<>();

        HashSet<String> departments = new HashSet<>();
    }
}
```
Here, we can use ArrayList, HashMap, and HashSet without writing their fully qualified names.

Important interview point:
```text
import java.util.* does not import classes from subpackages.
```

For example:
```text
import java.util.*;
```
does not import:
```text
java.util.concurrent.ConcurrentHashMap
```
You would need:
```text
import java.util.concurrent.ConcurrentHashMap;
```

C. Using Fully Qualified Class Names

We don't always need import statements.

We can directly use the fully qualified name.
```java
public class Main {

    public static void main(String[] args) {

        java.util.HashMap<Integer, String> employees =
                new java.util.HashMap<>();
    }
}
```
This is especially useful when two packages contain classes with the same name.

Example:
```text
com.company.employee.Employee
com.company.contractor.Employee
```
Both can be used in the same class:
```java
public class Main {

    public static void main(String[] args) {

        com.company.employee.Employee employee =
                new com.company.employee.Employee();

        com.company.contractor.Employee contractor =
                new com.company.contractor.Employee();
    }
}
```
We cannot import both classes with the same simple name and then use Employee to refer unambiguously to both.

### Package-Level Access (Default Access)
Package-level access means a class, variable, method, or constructor can be accessed from anywhere within the same package, but not directly from unrelated classes in another package.

In Java, package-level access is achieved by not specifying an access modifier.

It is also called:
- Default access.
- Package-private access.
- Package-level visibility.

Example:
```java
package com.company.employee;

class Employee {

    int employeeId = 101;

    void displayEmployee() {

        System.out.println(employeeId);
    }
}
```
Notice:
- Employee has no access modifier.
- employeeId has no access modifier.
- displayEmployee() has no access modifier.
  All three have package-private access.

This means they can be accessed by other classes in com.company.employee, but not directly from classes in other packages.

#### Accessing Package-Level Members Within the Same Package
Consider this project structure:
```text
src/
└── com/
    └── company/
        └── employee/
            ├── Employee.java
            └── EmployeeService.java
```
Employee.java
```java
package com.company.employee;

class Employee {

    int employeeId = 101;

    void displayEmployee() {

        System.out.println("Employee ID: " + employeeId);
    }
}
```
EmployeeService.java
```java
package com.company.employee;

public class EmployeeService {

    public void showEmployee() {

        Employee employee = new Employee();

        employee.displayEmployee();
    }
}
```
This works because both classes belong to the same package.

Even though Employee is not declared public, EmployeeService can access it.

#### Accessing Package-Level Members from Another Package
Now consider
```text
src/
└── com/
    └── company/
        ├── employee/
        │   └── Employee.java
        │
        └── reporting/
            └── EmployeeReport.java
```
Employee.java
```java
package com.company.employee;

public class Employee {

    int employeeId = 101;

    void displayEmployee() {

        System.out.println(employeeId);
    }
}
```
EmployeeReport.java
```java
package com.company.reporting;

import com.company.employee.Employee;

public class EmployeeReport {

    public void generateReport() {

        Employee employee = new Employee();

        // Compilation errors:
        // employee.employeeId;
        // employee.displayEmployee();
    }
}
```
Here:
- Employee is public, so another package can access the class.
- employeeId is package-private, so another package cannot access it.
- displayEmployee() is package-private, so another package cannot access it.

**Note**: Importing a class does not give us permission to access its package-private members.

