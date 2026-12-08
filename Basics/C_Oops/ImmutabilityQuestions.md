Q. What is the difference between shallow copy and deep copy?

Answer:

Shallow copying creates a new outer object but shares nested references. Deep copying also creates independent copies of the relevant nested mutable objects.

Q. What is the difference between shallow copy and deep copy?

Answer:

Shallow copying creates a new outer object but shares nested references. Deep copying also creates independent copies of the relevant nested mutable objects.

Q. Why are immutable objects useful in multithreading?

Answer:

Their state cannot change, so multiple threads can safely read them without synchronization for those state reads, provided the objects are properly constructed and safely published.

Q. Can an immutable class contain mutable objects?

Answer:

Yes, but it must prevent external modification of those objects. Defensive copying or immutable representations can be used.

Q. Is this class immutable?
```java
public final class Settings {

    private final List<String> roles;

    public Settings(List<String> roles) {
        this.roles = roles;
    }

    public List<String> getRoles() {
        return roles;
    }
}
```
Answer: No

Why?

The constructor stores the caller's list reference, and the getter returns the internal list reference. Both allow external modification.

Q. Is this implementation fully safe?
```java
public final class Settings {

    private final List<String> roles;

    public Settings(List<String> roles) {
        this.roles = new ArrayList<>(roles);
    }

    public List<String> getRoles() {
        return roles;
    }
}
```
Answer: No

Why?

The constructor protects against modification through the original list, but the getter exposes the internal list.

One fix make it implementation safe:
```java
public List<String> getRoles() {
return List.copyOf(roles);
}
```

Q. What is the output?
```java
StringBuilder builder = new StringBuilder("Little");

final StringBuilder reference = builder;

reference.append(" Terrorist");

System.out.println(reference);
```
Answer: Little Terrorist

Why?

The reference is final, so it cannot point to another object. But the StringBuilder object itself is mutable.

Q. Can an immutable object be modified using reflection?

Answer:
Under some circumstances, reflection or other low-level mechanisms may bypass ordinary access restrictions. 
Immutability is primarily a guarantee of the class's supported API and object design, 
not a claim that no privileged mechanism can ever alter memory.
