Q: What is the difference between Collection, Collections and Collection Framework?

Answer:

| Term                  | Type          | Purpose                                                |
|-----------------------|---------------|--------------------------------------------------------|
| `Collection`          | Interface     | Root interface for most collection types              |
| `Collections`         | Utility class | Provides static utility methods                        |
| Collections Framework | Architecture  | Entire framework of interfaces, classes and algorithms |

==========================================================

Q: What is the difference between ArrayList and LinkedList?

Answer: 

ArrayList uses a resizable array, whereas LinkedList uses a doubly linked list. 
ArrayList is generally better for indexed access and appending; LinkedList supports efficient insertion and removal 
at its ends or at an already located node.

==========================================================

Q: What is the difference between ArrayList and Vector?

Answer:

| Feature            | ArrayList            | Vector                          |
|--------------------|----------------------|---------------------------------|
| Synchronization    | No                   | Individual methods synchronized |
| Internal structure | Resizable array      | Resizable array                 |
| Typical growth     | About 50% in OpenJDK | Doubles by default              |
| Legacy class       | No                   | Yes                             |
| Modern usage       | Common               | Usually avoided in new code     |

==========================================================

Q: If HashSet and LinkedHashSet both don't allow duplicates, why do we need LinkedHashSet?

Answer:

HashSet is used when uniqueness is important but insertion order doesn't matter.

LinkedHashSet is used when both uniqueness and insertion order are important.

==========================================================

Q: What happens if we insert an existing element again in LinkedHashSet?

Answer:

Nothing changes. The duplicate is ignored, and the original insertion position remains unchanged.

==========================================================

Q: How to choose the right Set in real applications?

Answer:

| Application Requirement | Recommended Implementation | Why? |
|---|---|---|
| Prevent duplicate email addresses | `HashSet` | Efficient uniqueness checking. |
| Maintain recently searched categories in order | `LinkedHashSet` | Preserves insertion order. |
| Maintain unique product prices in sorted order | `TreeSet` | Automatically sorts elements. |
| Store unique user permissions | `HashSet` | Uniqueness is important; fast lookup on average. |
| Display unique product tags in insertion order | `LinkedHashSet` | Preserves the original insertion sequence. |
| Find the next higher or lower price | `TreeSet` | Provides navigation methods such as `higher()`, `lower()`, `ceiling()`, and `floor()`. |

A practical rule:

Choose based on the required behavior, not simply because one implementation has a better time complexity.

For example, if you need sorted data, using HashSet and sorting it repeatedly is generally unnecessary when TreeSet already provides sorted storage.

===========================================================

Q: Can HashSet store null?

Answer:

Yes, one null element.

=======================================================

Q: Can TreeSet store null?

Answer:

With natural ordering, it generally cannot store null because null cannot be compared with other elements. A custom comparator that explicitly supports null can change this behavior.

=========================================================

Q: How does HashSet identify duplicate elements?

Answer:

HashSet internally uses:
- hashCode()
- equals()

When adding an element:
- Java calculates its hash code.
- It identifies the appropriate hash bucket.
- It uses equals() to check whether an equal element already exists.

Important interview point: If two objects are equal according to equals(), they must return the same hash code.

=======================================================

Q: What happens if we override equals() but not hashCode()?

Answer:

- This can cause unexpected duplicate entries in HashSet.
- Because objects that are equal according to your custom equals() implementation may still have different hash codes.
- Always override both methods consistently.

======================================================

Q: Can HashSet store heterogeneous objects?

Answer: Yes.
```java
Set<Object> set = new HashSet<>();

set.add(10);
set.add("Java");
set.add(10.5);
set.add(true);

System.out.println(set);
```
HashSet can store different object types because its elements are declared as Object

========================================================

Q: What happens if we add null multiple times to HashSet?
```java
HashSet<String> set = new HashSet<>();

set.add(null);
set.add(null);
set.add(null);

System.out.println(set.size());
```
Answer: 1

Explanation: HashSet allows only one null element because duplicates are not allowed.

======================================================

Q: What happens if we modify an object after inserting it into HashSet?

Consider:
```java
class Employee {
    int id;

    Employee(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Employee)) return false;
        Employee e = (Employee) obj;
        return this.id == e.id;
    }
}
```
Now:
```java
Employee e = new Employee(10);

HashSet<Employee> set = new HashSet<>();
set.add(e);

e.id = 20;

System.out.println(set.contains(e));
```
Answer: Likely output: false

Explanation:
- Initially, the object was stored using hash code 10.
- We changed its ID to 20.
- Now its hash code is 20.
- HashSet searches using the new hash code and may look in a different bucket.

This is why fields used in equals() and hashCode() should not be modified while an object is stored in a HashSet.

======================================================

Q: Can we sort a HashSet?

Answer: 

HashSet itself does not maintain sorted order.

We can convert it into a TreeSet:
```java
HashSet<Integer> set = new HashSet<>();

set.add(50);
set.add(10);
set.add(30);

TreeSet<Integer> sorted = new TreeSet<>(set);

System.out.println(sorted); // [10, 30, 50]
```

======================================================

Q: What will be the O/p?
```java
Set<Integer> s1 = new HashSet<>();
Set<Integer> s2 = new LinkedHashSet<>();

s1.add(10);
s1.add(20);

s2.add(20);
s2.add(10);

System.out.println(s1.equals(s2));
```
Answer: Output: true

Explanation: Set equality is based on elements, not iteration order or implementation type.

======================================================

Q: What will be the O/p?
```java
Set<Integer> s1 = new HashSet<>(
    Arrays.asList(10, 20, 30)
);

Set<Integer> s2 = new HashSet<>(
    Arrays.asList(30, 40, 50)
);

s1.addAll(s2);

System.out.println(s1.size());
```
Answer: Output: 5

Explanation: addAll() performs a union of the two Sets. Duplicate 30 is stored only once.

======================================================

Q: What will be the O/p? (TreeSet with String length Comparator)
```java
TreeSet<String> set =
    new TreeSet<>(
        Comparator.comparingInt(String::length)
    );

set.add("Java");
set.add("Python");
set.add("Go");
set.add("C++");

System.out.println(set);
```
Answer: [Go, C++ , Java, Python]

Explanation:
- Go has length 2.
- C++ has length 3.
- Java has length 4.
- Python has length 6.

The Comparator sorts by length. Strings having the same length would be considered duplicates by this TreeSet, even if their contents differ.

======================================================

Q: Does Map extend Collection?

Answer: No. Map is part of the Java Collections Framework, but it does not extend the Collection interface.

======================================================

Q: Can we use custom objects as Map keys?

Answer:

Yes, but we need to understand equals() and hashCode().

Example:
```java
class Employee {
    private int employeeId;

    public Employee(int employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Employee)) return false;

        Employee other = (Employee) obj;
        return employeeId == other.employeeId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(employeeId);
    }
}
```
Now:
```java
Map<Employee, String> employees = new HashMap<>();

employees.put(new Employee(101), "John");

System.out.println(
    employees.get(new Employee(101))
);
```
O/p:
John

Even though we created two different Employee objects, they represent the same logical employee ID.

Correctly implementing equals() and hashCode() allows HashMap to identify equivalent keys.

======================================================

Q: What if we change the load factor?

Example: 
```java
Map<Integer, String> employees =
    new HashMap<>(16, 0.50f);
```
Threshold:
```text
16 x 0.50 = 8
```
The resize threshold is lower.

Compare:

| Load Factor | Capacity | Threshold |
|---:|---:|---:|
| 0.50 | 16 | 8 |
| 0.75 | 16 | 12 |
| 1.00 | 16 | 16 |

Answer:

A lower load factor generally means:
- More frequent resizing.
- More empty buckets.
- Potentially fewer collisions.
  
A higher load factor generally means:
- Less frequent resizing.
- Better space utilisation.
- Potentially more collisions.
  
The default 0.75 is a practical balance.

======================================================

Q: What happens when we insert a duplicate key?

Answer: The previous value is replaced.

This is an important distinction:
- Same key different value: replace the existing value.
- Different key with same bucket: store another entry.
- Different key with same hash code: possible collision, but still separate if not equal.

=====================================================

Q:Can HashMap store null values? then how we differentiate null value key and no existing key value?

Answer: Yes, HashMap stores null value
```java
employees.put(101, null);
```
The key exists, but its value is null.

This is why:
```java
employees.get(101);
```
O/p will be null

the second part no existing key, assume we onl have key 101, 102, 103

and we try to get 
```java
employees.get(999);
```
this will also return null

how we differentiate the scenario

Answer: with help of containsKey()
```java
employees.containsKey(101); //true
employees.containsKey(999); //false
```

================================================================

Q: What happens if try to get the value after we modify a key after inserting it?

Answer: The lookup will return null

Because HashMap stored the entry using the hash calculated when the key was inserted.

After modification, the key produces a different hash.

HashMap searches a different bucket and may not find the old entry.

The original entry still exists inside the HashMap, but it may become difficult to retrieve.

Solution: Avoid modifying fields that participate in equals() and hashCode() while an object is being used as a HashMap key.

This is one reason immutable objects make good Map keys.

===================================================================

Q: Vector is fully thread safe?

Answer: No

Incorrect:

"Vector is synchronized, so any operation involving Vector is automatically thread-safe."

Correct:

Individual methods are synchronized. Compound operations and iteration still need appropriate synchronization.

===================================================================

Q: Is Vector deprecated?

Answer: 
No. It is a legacy class, but it is not deprecated.

===================================================================

Q: What is the purpose of trimToSize()?

Answer:

It reduces the internal array capacity to the current number of elements.

===================================================================

Q: What happens if two threads call add() on the same Vector?

Answer:

The synchronized methods serialize those individual method executions using the same Vector object's monitor.

==================================================================

Q: What happens when the stack is empty?

Answer:

- Stack.peek() and Stack.pop() throw EmptyStackException.
- ArrayDeque.peek() returns null.
- ArrayDeque.pop() throws NoSuchElementException.

==================================================================

Q: How do you reverse a List?

Answer:
```java
List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30));

Collections.reverse(numbers);

System.out.println(numbers); // [30, 20, 10]
```
Explanation: Collections.reverse() modifies the supplied list. It does not return a new list. It swaps elements from opposite ends.

Complexity: O(n) time and O(1) auxiliary space for the usual implementations.


Q: How would you reverse it without a utility method?😉

Answer:
```java
int left = 0;
int right = numbers.size() - 1;

while (left < right) {
    Integer temp = numbers.get(left);
    numbers.set(left, numbers.get(right));
    numbers.set(right, temp);
    left++;
    right--;
}
```

==================================================================

Q: How do you find duplicates in a list?

Answer:
```java
List<Integer> numbers =
        Arrays.asList(10, 20, 10, 30, 20, 10);

Set<Integer> seen = new HashSet<>();
Set<Integer> duplicates = new LinkedHashSet<>();

for (Integer number : numbers) {
    if (!seen.add(number)) {
        duplicates.add(number);
    }
}

System.out.println(duplicates); // [10, 20]
```
Explanation: HashSet.add() returns false when the element is already present. LinkedHashSet keeps the duplicate results in first-detected order.

Complexity: O(n) expected time and O(n) auxiliary space.


=====================================================================

Q: What is the difference between putIfAbsent, computeIfAbsent, computeIfPresent, compute and merge?

Answer;

| Method             | Behavior                                                                                       |
|--------------------|------------------------------------------------------------------------------------------------|
| `putIfAbsent()`    | Associates the supplied value if the key is absent or mapped to null.                           |
| `computeIfAbsent()`| Computes and associates a value if the key is absent or mapped to null.                        |
| `computeIfPresent()` | Recomputes the value only if the key is mapped to a non-null value.                           |
| `compute()`        | Recomputes using the key and current value, which may be null if absent or mapped to null.      |
| `merge()`          | Uses the supplied non-null value if absent or mapped to null; otherwise combines the two values. |
