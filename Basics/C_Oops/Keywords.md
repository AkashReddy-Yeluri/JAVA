## Keywords

Keywords in Java are reserved words that represent predefined actions, internal processes etc. Because of this, keywords cannot be used as names of variables, functions, objects etc.

The main difference between keywords and identifiers is that keywords are reserved words that represent predefined actions while identifiers are the names of variables, functions, objects etc.


There are many keywords in java:

| Keyword | Keyword | Keyword | Keyword |
|:---:|:---:|:---:|:---:|
| `abstract` | `assert` | `boolean` | `break` |
| `byte` | `case` | `catch` | `char` |
| `class` | `const` | `continue` | `default` |
| `do` | `double` | `else` | `enum` |
| `extends` | `final` | `finally` | `float` |
| `for` | `goto` | `if` | `implements` |
| `import` | `instanceof` | `int` | `interface` |
| `long` | `native` | `new` | `package` |
| `private` | `protected` | `public` | `return` |
| `short` | `static` | `strictfp` | `super` |
| `switch` | `synchronized` | `this` | `throw` |
| `throws` | `transient` | `try` | `void` |
| `volatile` | `while` | | |

But we will focus on 4 main keywords:

| Keyword | Primary Purpose |
|---|---|
| `this` | Refers to the current object |
| `super` | Refers to the immediate parent class |
| `static` | Makes a member belong to the class rather than individual instances |
| `final` | Restricts reassignment, overriding, or inheritance depending on usage |

### `this` Keyword in Java
What is **this**?

In simple words, whenever an instance method or constructor executes, this refers to the object on which that method or constructor is operating.

Remember our previous Student example:
```java
class Student {

    String name;
    int age;

    Student(String name, int age) {

        this.name = name;
        this.age = age;

    }

}
```
Here:
- this.name refers to the instance field of the current object.
- name refers to the constructor parameter.
- this.age refers to the instance field.
- age refers to the constructor parameter.

Without **this**, Java would interpret both names as the parameters because they shadow the instance fields.

Following are the usage of this keyword:
- this can be used to get the current object.
- this can be used to invoke current object's method.
- this() can be used to invoke current class constructor.
- this can be passed as a parameter to a method call.
- this can be passed as a parameter to a constructor.
- this can be used to return the current object from the method.

#### Restrictions of `this`

| Rule | Explanation |
|---|---|
| Instance context | `this` is available in instance methods and constructors |
| Static methods | Cannot use `this` directly |
| Constructor chaining | `this()` must be the first statement in a constructor |
| Current object | Refers to the object whose instance method or constructor is executing |
| Static members | Cannot use `this` to access static members because static context has no current object |

Example:
```java
class Student {

    String name;

    static void display() {

        // System.out.println(this.name); // Compilation error

    }

}
```
Why?

A static method belongs to the class, not a particular object. Therefore, there is no current object associated with the static method invocation.

### `super` Keyword in Java
What is super?






























