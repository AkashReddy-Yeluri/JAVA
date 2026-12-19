## HashMap internals

### Why does HashMap exist?
First, lets understand the problem HashMap solves.

Imagine an e-commerce application.

You have 10,000 products stored in a List.
```java
List<Product> products = new ArrayList<>();
```
Each product has:
- Product ID
- Product name
- Price
- Quantity

Now suppose we want to find the product with ID 5005.

One way is to iterate through the List:
```java
Product result = null;

for (Product product : products) {
    if (product.getId() == 5005) {
        result = product;
        break;
    }
}
```
What is the problem?

In the worst case, Java must examine all 10,000 products.

Time complexity: O(n)

Now imagine this lookup happens thousands of times per second.

We need a more efficient approach.

This is where HashMap helps.
```java
Map<Integer, Product> productsById = new HashMap<>();

productsById.put(5005, product);

Product result = productsById.get(5005);
```
HashMap uses hashing to determine where an entry should be stored and where Java should look for it.

Its average lookup complexity is: O(1)

This is called constant-time average lookup.

**_Important_**: O(1) does not mean Java always accesses data in exactly one operation. 
Hashing, bucket access and equality checks still happen. It means the expected number of operations does not grow proportionally with the number of entries under normal hash distribution.

#### What is hashing?
Hashing is the process of converting an object into an integer hash value.

In Java, every object inherits the hashCode() method from the Object class unless we overrides it.

Example:
```java
String productName = "Laptop";

int hash = productName.hashCode();

System.out.println(hash);
```
The hashCode() method returns an integer.

For example, conceptually:
```text
"Laptop" → 123456789
```
The actual hash value depends on the object's implementation.

HashMap uses this hash value to help determine where the key-value entry should be stored.

The basic process is:
![img.png](HashingProcess.png)

There is an important distinction:
- hashCode() produces an integer hash code.
- HashMap processes that hash code.
- HashMap calculates a bucket index from the processed hash.

#### Internal data structure of HashMap
This is the foundation of the entire topic.

Internally, HashMap primarily uses:
**An array of buckets**

Each bucket can hold:
- Nothing.
- A single Node.
- A linked list of Nodes.
- A Red-Black Tree of Nodes.

In Java 8 and later, the internal structure is broadly represented as:
```java
transient Node<K,V>[] table;
```
Here:
- Node[] is an array.
- Each array position is a bucket.
- Each Node represents one key-value entry.

A simplified Node structure looks like this:
```java
static class Node<K,V> implements Map.Entry<K,V> {

    final int hash;

    final K key;

    V value;

    Node<K,V> next;
}
```
Let's understand every field.

| Field | Meaning |
|---|---|
| `hash` | Hash value stored for this key. |
| `key` | Key object. |
| `value` | Associated value. |
| `next` | Reference to the next node in the same bucket. |

Notice something important:

Each Node stores the hash value, key, value and a reference to the next Node.

That next reference is what allows multiple entries to exist in the same bucket through a linked list.

#### Visualising the HashMap array
Suppose we have:
```java
Map<Integer, String> employees = new HashMap<>();

employees.put(101, "John");
employees.put(102, "David");
employees.put(103, "Sarah");
employees.put(104, "Michael");
```
For illustration, imagine the internal bucket array looks like this:

![img.png](HashMapBucket.png)

Here:
- Array index 0 is bucket 0.
- Array index 1 is bucket 1.
- Array index 2 is bucket 2.
- And so on.

When we insert a key, HashMap determines which bucket should receive that entry.

But how does it calculate the bucket?

Let's understand that now.

#### How HashMap calculates the hash value
This is where things become interesting.

When we execute:
```java
employees.put(101, "John");
```
HashMap does not directly use 101 as the bucket index.

It first calculates a hash.

In Java 8+, HashMap uses a hash-spreading function.

The simplified implementation is:
```java
static final int hash(Object key) {

    int h;

    return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
}
```
**_What does `key.hashCode()` do?_**
Suppose:
```java
Integer key = 101;

int h = key.hashCode();
```
For Integer, the hash code is its integer value.

Therefore:
```text
h = 101
```
For String, Java uses String's hashCode implementation.

For custom objects, the result depends on the object's hashCode implementation.


#### How HashMap calculates the bucket index

HashMap calculates the bucket index using:
```text
index = (n-1) & hash
```
Where:
- n = current table capacity.
- hash = spread hash.
- & = bitwise AND.

Let's understand with an example.

Suppose:
```text
HashMap capacity = 16
Spread hash = 101
```
Then:
```text
index = (16 - 1) & 101
```
In binary:
```text
15  = 00001111
101 = 01100101
----------------
      00000101
```
Therefore:
```text
index = 5
```
The entry will be stored in bucket 5.

#### Why does HashMap use & instead of %?

everyone might expect:
```text
index = hash % capacity;
```
But HashMap uses:
```text
index = (n-1) & hash
```
This works because HashMap uses capacities that are powers of two.

For example:
```text
1, 2, 4, 8, 16, 32, 64, 128...
```
When capacity is a power of two:

```text
capacity - 1
```
has all lower bits set to 1.

This makes bitwise AND an efficient way to calculate the remainder for a non-negative hash.

HashMap's hash spreading function and masking handle the signed integer hash values as bit patterns.

Interview point: HashMap capacities are maintained as powers of two so that bucket-index calculation can efficiently use bitwise AND.

#### Why is HashMap capacity always a power of two?

HashMap maintains its table capacity as a power of two.

For example:

| Requested Capacity | Actual Table Capacity |
|---|---|
| 5 | 8 |
| 10 | 16 |
| 16 | 16 |
| 20 | 32 |
| 40 | 64 |

The requested initial capacity is rounded up to the next power of two.

| Calculation | Result |
|---|---:|
| 2⁰ | 1 |
| 2¹ | 2 |
| 2² | 4 |
| 2³ | 8 |
| 2⁴ | 16 |
| 2⁵ | 32 |
| 2⁶ | 64 |

if the requested capacity is 10 the next capacity as a power of two is 16 so the table capacity will be 16

### Initial capacity, load factor and threshold

#### Initial capacity
Capacity represents the number of buckets in the internal table.

For example:
```java
Map<Integer, String> employees = new HashMap<>(16);
```
The intended initial table capacity is 16.

In the default constructor:
```java
Map<Integer, String> employees = new HashMap<>();
```
The default initial capacity used when the table is first allocated is 16 in standard OpenJDK implementations.

However, the table is not necessarily allocated at the moment the HashMap object is created.

it is created when you insert the first key-value pair using put(), not when you create the HashMap object.

#### Load factor
Load factor determines how full the HashMap table can become before resizing is triggered.

The default load factor is: `0.75f`

This means the resize threshold is calculated as:
````text
threshold = capacity X load factor
````
lets assume our table is having capacity as For capacity 16:
```text
16 X 0.75 = 12
```
So:
```text
Capacity  = 16
Load factor = 0.75
Threshold = 12
```
When the number of entries exceeds the threshold of 12, HashMap resizes to 32 the next available capacity of power of 2.

#### Threshold
Threshold is the entry-count limit that triggers resizing.

Example:

| Capacity | Load Factor | Threshold |
|---:|---:|---:|
| 16 | 0.75 | 12 |
| 32 | 0.75 | 24 |
| 64 | 0.75 | 48 |
| 128 | 0.75 | 96 |

Remember:
- Capacity = number of buckets.
- Size = number of key-value mappings.
- Load factor = fullness policy.
- Threshold = resize trigger.
  
These are not interchangeable.


### How put() works internally
When we execute:

```text
employees.put(101, "John");
```
What happens internally?

Here is the logical flow.
1. Calculate the spread hash of the key.
2. Allocate the internal table if necessary.
3. Calculate the bucket index.
4. Check whether the bucket is empty.
5. If empty, insert a new Node.
6. If occupied, check for an existing matching key.
7. If the key exists, replace its value.
8. If the key does not exist, add a new Node to the bucket structure.
9. Check whether resizing is required.

Let's understand each step:

**_Step 1 — Calculate the spread hash_**
```java
int hash = hash(key);
```
HashMap calls the key's hashCode() and applies its spreading function.

(Spread Hash is a technique used by Java HashMap to distribute hash values more effectively across buckets and reduce collisions.)

agu agu confuse avaku lets see what is this thokalo spread hash [Spread Hash](./SpreadHash.md)

**_Step 2 — Allocate the table if necessary_**

If the internal table does not exist yet, HashMap allocates it.

For a default HashMap, the initial table capacity is 16 in common OpenJDK implementations.

**_Step 3 — Calculate the bucket index_**
```text
int index = (table.length - 1) & hash;
```
Example:
```text
Capacity = 16
Hash = 101
Index = 5
```
The entry should go into bucket 5.

**_Step 4 — Check whether the bucket is empty_**

Suppose bucket 5 is empty.

HashMap directly inserts a new Node.

Conceptually:
```java
table[5] = new Node<>(
    hash,
    key,
    value,
    null
);
```
Now the bucket contains one entry.

**_Step 5 — What if the bucket is already occupied?_**

This is where collisions come into the picture.

Suppose another key also maps to bucket 5.

HashMap cannot simply overwrite the existing entry.

Both entries have different keys and must be preserved.

It checks whether the new key is actually equal to an existing key.

If it is the same logical key, the old value is replaced.

Otherwise, a new entry is added to the bucket's linked list or tree structure.

We'll study collisions in detail shortly [Kindha ne undhi](#what-is-a-hash-collision)






















#### What is a Hash Collision?






























