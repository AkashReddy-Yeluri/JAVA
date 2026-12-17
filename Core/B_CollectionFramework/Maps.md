## Maps
A Map stores data in key-value pairs.

Each key is unique, but values can be duplicated.

Think about an e-commerce application:

| Product ID (Key) | Product Name (Value) |
|---|---|
| 101 | Laptop |
| 102 | Mobile |
| 103 | Keyboard |
| 104 | Laptop |

Here:
- Product ID is the key.
- Product name is the value.
- Each product ID must be unique.
- Multiple products can have the same name.

Instead of searching through an entire list to find a product by its ID, we can directly retrieve it using the key
```java
Map<Integer, String> products = new HashMap<>();

products.put(101, "Laptop");
products.put(102, "Mobile");
products.put(103, "Keyboard");
products.put(104, "Laptop");

System.out.println(products.get(102)); // Mobile
```
The important idea is:
```java
map.put(key, value);  // Store data
map.get(key);         // Retrieve data using key
```
#### Where does Map fit in the Collections Framework?

Remember our earlier Collections hierarchy:
![img.png](MapHierarchy.png)

Why doesn't Map extend Collection?

Because their purposes are different.
- Collection represents a group of individual elements.
- Map represents relationships between keys and values.

For example:
```java
List<String> products;
Set<String> uniqueEmails;
Map<Integer, String> productNames;
```
A Map doesn't store individual elements in the same way a List or Set does. It stores mappings.

#### Understanding the Map interface
Let's look at the most commonly used methods.
```java
Map<Integer, String> employees = new HashMap<>();
```

**_A. Adding elements — put()_**
```java
employees.put(101, "John");
employees.put(102, "David");
employees.put(103, "Sarah");
```
Each put() operation associates a key with a value.

Important: What happens when the key already exists?
```java
employees.put(101, "John");
employees.put(101, "Michael");

System.out.println(employees.get(101)); // Michael
```
The old value is replaced.

A Map cannot contain two separate entries with the same key.

**_B. Retrieving elements — get()_**
```java
String employeeName = employees.get(102);

System.out.println(employeeName); // David
```
If the key doesn't exist, get() returns null.
```java
System.out.println(employees.get(999)); // null
```

**_C. Checking whether a key exists — containsKey()_**
```java
if (employees.containsKey(101)) {
    System.out.println("Employee exists");
}
```
This is useful when we need to distinguish between a missing key and a key explicitly mapped to null.

**_D. Checking whether a value exists — containsValue()_**
```java
employees.containsValue("David"); // true
```
Note that containsValue() generally takes O(n) time in a HashMap because it may need to inspect all values

**_E. Removing elements — remove()_**
```java
employees.remove(102);
```
Removes the mapping associated with key 102.

**_F. Getting a default value — getOrDefault()_**
```java
String name = employees.getOrDefault(999, "Unknown");

System.out.println(name); // Unknown
```
Useful when a missing key should have a fallback value.

**_G. Adding only if absent — putIfAbsent()_**
```java
employees.putIfAbsent(101, "Alex");
```
If key 101 already maps to a non-null value, it remains unchanged.

If the key is absent or currently maps to null, the supplied value is inserted.

**_H. Updating an existing value — replace()_**
```java
employees.replace(101, "Robert");
```
Replaces the value only if key 101 already exists.

There is also a conditional version:
```java
employees.replace(101, "Robert", "James");
```
This replaces the value only if the current value is "Robert".

#### Understanding keySet(), values() and entrySet()
These three methods are particularly important.

Suppose we have:
```java
Map<Integer, String> employees = new HashMap<>();

employees.put(101, "John");
employees.put(102, "David");
employees.put(103, "Sarah");
```
1. keySet() — returns all keys
```java
Set<Integer> keys = employees.keySet();

System.out.println(keys); //101, 102, 103
```

2. values() — returns all values
```java
Collection<String> values = employees.values();

System.out.println(values); // John, David, Sarah
```

3. entrySet() — returns key-value entries
```java
Set<Map.Entry<Integer, String>> entries = employees.entrySet();

for (Map.Entry<Integer, String> entry : entries) {
    System.out.println(
        entry.getKey() + " : " + entry.getValue()
    );
}
```
O/p:
```text
101 John
102 David
103 Sarah
```
Use entrySet() when we need both keys and values.

Why?

Because you directly access each key-value entry rather than iterating through keys and separately looking up each value.

Important: These are backed views of the original Map, not independent copies. Changes to the Map can be reflected in these views, and certain modifications through the views affect the Map.

### he four important Map implementations
1. HashMap
2. LinkedHashMap
3. TreeMap
4. HashTable

#### HashMap


















