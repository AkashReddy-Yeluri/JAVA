## Sets — HashSet, LinkedHashSet and TreeSet

We learned that Lists:
- Allow duplicate elements.
- Maintain insertion order.
- Support index-based access.

Now imagine a different requirement.

You're developing an e-commerce application. Customers can apply promotional coupon codes during checkout.

Suppose a customer enters:
```text
SAVE10
WELCOME20
SAVE10
FESTIVE30
WELCOME20
```
Should the application maintain duplicate coupon codes in the selected coupon list?

Probably not.

We need a data structure that stores only unique elements.

That's where the Set interface comes in.

**Set** is an interface in the Java Collections Framework that represents a collection of unique elements.

It extends the Collection interface.

```text
Iterable
   |
Collection
   |
  Set
   |
   |---- HashSet
   |
   |---- LinkedHashSet
   |
   |---- SortedSet
            |
         NavigableSet
            |
         TreeSet
```
#### Important characteristics of Set

| Characteristic | Set Behavior |
|---|---|
| Duplicates | Not allowed |
| Index-based access | Not supported |
| Null | Depends on implementation |
| Insertion order | Depends on implementation |
| Sorting | Depends on implementation |

One important clarification:

Set itself does not guarantee insertion order or sorted order. Those characteristics depend on the implementation.

#### Why do we need Set?
Let's understand with a real application scenario.

Imagine an employee management application.

Each employee can have multiple technical skills.

For example:
```text
Employee: Software Engineer

Skills:
Java
Spring Boot
Hibernate
SQL
Java
Spring Boot
```
If we use a List:
```java
List<String> skills = new ArrayList<>();

skills.add("Java");
skills.add("Spring Boot");
skills.add("Hibernate");
skills.add("SQL");
skills.add("Java");
skills.add("Spring Boot");

System.out.println(skills);
```
Output:
```text
[Java, Spring Boot, Hibernate, SQL, Java, Spring Boot]
```
Duplicates are retained.

But if we use a Set:
```java
Set<String> skills = new HashSet<>();

skills.add("Java");
skills.add("Spring Boot");
skills.add("Hibernate");
skills.add("SQL");
skills.add("Java");
skills.add("Spring Boot");

System.out.println(skills);
```
Conceptual output:
```text
[Java, Spring Boot, Hibernate, SQL]
```
The duplicate elements are not added.

Notice that the actual iteration order of a HashSet is not guaranteed.

The important point: Set helps us maintain uniqueness automatically without manually checking every element before inserting it.

### HashSet

HashSet is an implementation of the Set interface that uses a hash table internally to store elements.

In simple terms:
- It stores unique elements.
- It does not guarantee insertion order.
- It provides efficient insertion, deletion, and lookup on average.
- It permits one null element.
- It is not synchronized.

Example:
```java
Set<String> couponCodes = new HashSet<>();

couponCodes.add("SAVE10");
couponCodes.add("WELCOME20");
couponCodes.add("FESTIVE30");
couponCodes.add("SAVE10");

System.out.println(couponCodes);
```
Conceptual result:
```text
[SAVE10, WELCOME20, FESTIVE30]
```
The duplicate "SAVE10" is ignored.

#### How does HashSet work internally?
Let's understand.

Internally, HashSet uses a HashMap to store its elements.

Yes! HashSet is backed by HashMap.

Consider:
```java
Set<String> couponCodes = new HashSet<>();

couponCodes.add("SAVE10");
```
Conceptually, HashSet stores the element like this:
```java
internalMap.put("SAVE10", PRESENT);
```
Here:
- "SAVE10" becomes the key.
- PRESENT is an internal dummy value shared by HashSet.

Why does HashSet use a dummy value?

Because HashMap stores key-value pairs, whereas HashSet only needs to store unique keys.

The value is not important.
![img.png](HashSetInternalRep.png)

This explains why understanding HashMap internals is important before going deeper into HashSet.

We'll study hashing, buckets, collisions, equals(), hashCode(), resizing, and tree bins in a separate topic.

#### How does HashSet prevent duplicates?
Let's understand with an example.
```java
Set<String> skills = new HashSet<>();

skills.add("Java");
skills.add("Spring");
skills.add("Hibernate");

boolean result = skills.add("Java");

System.out.println(result);
```
Output: false

Why?

When we add an element, HashSet uses hashing and equality checks to determine whether an equivalent element already exists.

The general process:
1. Calculate the element's hash code.
2. Use the hash to locate the appropriate HashMap bucket.
3. Check existing keys in that bucket.
4. Use equality comparison to determine whether an equivalent key exists.
5. If it already exists, don't insert it.
6. Otherwise, insert it.

We'll study the exact mechanics in the HashMap internals topic.

(Thitukoku ani tharuvatha ante ippudu em chadhavali ra mari ani, order matters we maintain order 😅)

Important: hashCode() and equals()

HashSet depends on two important methods:
```java
hashCode()
equals()
```
The contract is:
- If two objects are equal according to equals(), they must have the same hashCode().
- Two objects having the same hash code does not necessarily mean they are equal.

This is especially important when storing custom objects in a HashSet.

#### Important HashSet methods
Since HashSet implements Set, it supports common Collection operations.

| Method | Purpose |
|---|---|
| `add(element)` | Adds an element if it doesn't already exist. |
| `remove(element)` | Removes the specified element. |
| `contains(element)` | Checks whether an element exists. |
| `size()` | Returns the number of elements. |
| `isEmpty()` | Checks whether the Set is empty. |
| `clear()` | Removes all elements. |
| `iterator()` | Returns an iterator to traverse the Set. |


Example:
```java
Set<String> registeredEmails = new HashSet<>();

registeredEmails.add("alice@gmail.com");
registeredEmails.add("bob@gmail.com");
registeredEmails.add("alice@gmail.com");

// Check whether an email exists
System.out.println(registeredEmails.contains("alice@gmail.com"));

// Remove an email
registeredEmails.remove("bob@gmail.com");

// Number of unique emails
System.out.println(registeredEmails.size());
```
O/p:
```text
true
1
```
Notice that add() returns a boolean.
```java
boolean added = registeredEmails.add("alice@gmail.com");
```
- true means the element was added.
- false means an equivalent element already existed.

This is useful when implementing registration systems where duplicate entries must be rejected

#### HashSet time complexity

| Operation | Average Time Complexity |
|---|---|
| `add()` | O(1) |
| `remove()` | O(1) |
| `contains()` | O(1) |
| Iteration | O(n) |

These are average-case expectations, not unconditional guarantees. Hash collisions can affect performance.

In modern Java HashMap implementations, heavily populated collision buckets can be converted into balanced trees under certain conditions, improving some worst-case operations.

We'll understand that in the HashMap internals topic😁

### LinkedHashSet
LinkedHashSet is an implementation of the Set interface that maintains the insertion order of elements.

In simple terms:
- Doesn't allow duplicates.
- Maintains insertion order.
- Uses hashing for efficient lookup.
- Allows one null element.
- Is not synchronized.
  
Let's understand with an application example.

Imagine a user searches for products on an e-commerce platform.

The application collects recently searched product categories.

We want:
- No duplicate categories.
- The order in which categories were first searched should be maintained.

This is a good use case for LinkedHashSet.
```java
Set<String> recentSearchCategories = new LinkedHashSet<>();

recentSearchCategories.add("Electronics");
recentSearchCategories.add("Furniture");
recentSearchCategories.add("Clothing");
recentSearchCategories.add("Electronics");

System.out.println(recentSearchCategories);
```
O/p:
```text
[Electronics, Furniture, Clothing]
```
Notice two things:
1. The duplicate Electronics entry was ignored.
2. The original insertion order was maintained.

#### LinkedHashSet time complexity

| Operation | Average Time Complexity |
|---|---|
| `add()` | O(1) |
| `remove()` | O(1) |
| `contains()` | O(1) |
| Iteration | O(n) |
It generally requires more memory than HashSet because it maintains additional links between entrie

#### HashMap v/s LinkedHashMap

| Feature | HashSet | LinkedHashSet |
|---|---|---|
| Duplicates | Not allowed | Not allowed |
| Insertion order | Not maintained | Maintained |
| Internal implementation | HashMap | LinkedHashMap |
| Performance | Generally faster | Slightly slower |
| Memory | Less | More |
| Null values | One null allowed | One null allowed |
| Searching | O(1) average | O(1) average |
| Insertion | O(1) average | O(1) average |

#### Real-time examples: When to use what?

**Scenario 1: HashSet – Checking unique email IDs**

Suppose you are developing a registration application and want to ensure that no two users register with the same email ID.
```java
HashSet<String> emails = new HashSet<>();

emails.add("abc@gmail.com");
emails.add("xyz@gmail.com");
emails.add("abc@gmail.com");

System.out.println(emails.size()); //2
```
Why HashSet?
- We only care about uniqueness.
- We don't care about the order in which emails were registered.
- We want efficient duplicate checking.

**Scenario 2: LinkedHashSet – Maintaining user activity history**

Suppose a user visits different pages on an e-commerce website.

You want to maintain unique visited pages in the order they were visited.
```java
LinkedHashSet<String> pages = new LinkedHashSet<>();

pages.add("Home");
pages.add("Products");
pages.add("Cart");
pages.add("Payment");
pages.add("Products");

System.out.println(pages); //[Home, Products, Cart, Payment]
```
Why LinkedHashSet?
- Duplicate pages should not be stored.
- The original visiting order should be maintained.
- We need both uniqueness and insertion order.


Both use hashing to identify elements
![img.png](InternalHashing.png)

### TreeSet
TreeSet is an implementation of the Set interface that stores unique elements in **_sorted order_**.

Unlike HashSet and LinkedHashSet, TreeSet automatically maintains sorted order.

Let's take an inventory application.

Suppose the application maintains unique product prices.
```java
Set<Integer> prices = new TreeSet<>();

prices.add(1500);
prices.add(500);
prices.add(2500);
prices.add(1000);
prices.add(1500);

System.out.println(prices); //[500, 1000, 1500, 2500]
```
Notice:
- Duplicates are removed.
- Elements are automatically sorted in ascending order.
- Insertion order is not maintained.
  
Important: TreeSet maintains sorted order, not insertion order.

#### How does TreeSet work internally?
TreeSet uses a TreeMap internally.

More specifically, TreeMap uses a Red-Black Tree, which is a self-balancing binary search tree.

Let's understand the basic concept.

A binary search tree maintains elements according to ordering rules:
- Smaller elements go to the left.
- Larger elements go to the right.
  
For example, inserting:
```text
50, 30, 70, 20, 40, 60, 80
```
![img.png](BinarySearchTreeExample.png)
Why does TreeSet use a self-balancing tree?

Imagine inserting numbers that are already sorted:
```text
10, 20, 30, 40, 50, 60
```
An ordinary unbalanced binary search tree could become heavily skewed.

Searching could then take O(n).

A self-balancing tree maintains its height within O(log n), providing efficient operations.

TreeSet uses this property through its underlying TreeMap.

#### How does TreeSet identify duplicates?
TreeSet works differently from HashSet.

HashSet primarily uses:
```text
hashCode()
equals()
```
TreeSet uses ordering comparisons.

It determines whether two elements are equivalent in ordering by checking whether their comparison result is zero.

For natural ordering, it uses:
```java
compareTo()
```
For custom ordering, it uses:
```java
compare()
```

The main difference is:
- Natural Ordering: Sorting based on the object's default or predefined order.
- Custom Ordering: Sorting based on an order that we define according to our requirements.

Important interview point: TreeSet's uniqueness is based on comparison, not directly on equals().

Ideally, the ordering should be consistent with equals. Otherwise, TreeSet can treat two objects as equivalent even when equals() says they are different, or vice versa.

We'll study this more deeply in Comparable vs Comparator

#### Important TreeSet methods
Apart from normal Set methods, TreeSet supports navigation operations.

| Method | Purpose |
|---|---|
| `first()` | Returns the smallest element. |
| `last()` | Returns the largest element. |
| `higher(e)` | Returns the least element strictly greater than `e`. |
| `lower(e)` | Returns the greatest element strictly smaller than `e`. |
| `ceiling(e)` | Returns the least element greater than or equal to `e`. |
| `floor(e)` | Returns the greatest element less than or equal to `e`. |
| `pollFirst()` | Retrieves and removes the first (smallest) element. |
| `pollLast()` | Retrieves and removes the last (largest) element. |

Example:
```java
TreeSet<Integer> prices = new TreeSet<>();

prices.add(500);
prices.add(1000);
prices.add(1500);
prices.add(2000);
prices.add(2500);

System.out.println(prices.first());
System.out.println(prices.last());

System.out.println(prices.higher(1500));
System.out.println(prices.lower(1500));

System.out.println(prices.ceiling(1600));
System.out.println(prices.floor(1600));
```
O/p:
```text
500
2500
2000
1000
2000
1500
```
These methods are useful when working with sorted data.

#### TreeSet time complexity

| Operation | Time Complexity |
|---|---|
| `add()` | O(log n) |
| `remove()` | O(log n) |
| `contains()` | O(log n) |
| `first()` | O(log n) worst case |
| `last()` | O(log n) worst case |
| Iteration | O(n) |

#### HashSet vs LinkedHashSet vs TreeSet

| Feature | HashSet | LinkedHashSet | TreeSet |
|---|---|---|---|
| Internal structure | HashMap | LinkedHashMap | TreeMap |
| Duplicate elements | Not allowed | Not allowed | Not allowed |
| Insertion order | Not guaranteed | Maintained | Not maintained |
| Sorted order | No | No | Yes (natural ordering or custom Comparator) |
| Null support | One null allowed | One null allowed | Generally no with natural ordering |
| Add | O(1) average | O(1) average | O(log n) |
| Remove | O(1) average | O(1) average | O(log n) |
| Search (`contains`) | O(1) average | O(1) average | O(log n) |
| Memory overhead | Lower | Higher than HashSet | Higher due to tree nodes |

#### Visual comparison
Let's insert the following elements in all three Sets, in this order:
````text
40, 10, 30, 20, 10
````
![img.png](SetsComp.png)


#### Storing custom objects in a Set
So far, we've used String and Integer.

But real Java applications generally work with custom objects.

For example:

```java
class Employee {

    private int employeeId;
    private String employeeName;

    public Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }
}
```
Now suppose we create:
```java
Set<Employee> employees = new HashSet<>();

employees.add(new Employee(101, "Alice"));
employees.add(new Employee(102, "Bob"));
employees.add(new Employee(101, "Alice"));
```
A common assumption is that HashSet will automatically identify the two Alice objects as duplicates because their 
fields contain the same values.

That assumption is incorrect.

By default, a normal Java class inherits equals() and hashCode() from Object.

These methods do not automatically compare all the fields of your class.

Therefore, two separately created Employee objects are generally treated as different objects.

If we want employee IDs to determine uniqueness, we must implement equals() and hashCode() appropriately.

Example:
```java
import java.util.Objects;

class Employee {

    private int employeeId;
    private String employeeName;

    public Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee)) {
            return false;
        }

        Employee other = (Employee) obj;

        return employeeId == other.employeeId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }
}
```
Now:
```java
Set<Employee> employees = new HashSet<>();

employees.add(new Employee(101, "Alice"));
employees.add(new Employee(102, "Bob"));

boolean added = employees.add(
    new Employee(101, "Alice")
);

System.out.println(added);
System.out.println(employees.size());
```
O/p:
```text
false
2
```
Because both objects have the same employee ID, they are considered equal.

Important interview connection: HashSet uniqueness for custom objects depends on a correct implementation of equals() and hashCode().

What about TreeSet and custom objects?

TreeSet needs a way to compare objects.

For example, if you want employees sorted by employee ID, you need to provide a natural ordering through Comparable or a custom ordering through Comparator.

We'll cover this in our Ordering topic😁

