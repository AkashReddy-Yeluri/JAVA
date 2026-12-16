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






