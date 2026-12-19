## Spread Hashing

Spread Hash is a technique used by Java HashMap to distribute hash values more effectively across buckets and reduce collision

definition is correct. But to understand how it works internally, lets understand one more time how HashMap works internally

Imagine you're managing (With I can manage skills😤) a warehouse with 16 storage rooms.

Each room has a number:
![img.png](RoomHashMap.png)

Now, whenever a new package arrives, you need to decide which room should store it.

You don't want to check all 16 rooms every time.

So you create a formula that tells you where to store each package.

That's essentially what Java HashMap does.
- Key = Package
- Hash code = Package identification number (They are not the values which associated with key)
- Bucket = Storage room
- HashMap = Warehouse

HashMap uses the hash code of a key to calculate its bucket index.

Example:
```java
HashMap<String, Integer> map = new HashMap<>();

map.put("Aliece", 50000); //(The 50000 is not Hash code its value of Aliece key)
map.put("Bob", 60000);
map.put("Root", 70000);
```
HashMap needs to determine where to store each key-value pair.

Same [Weeeeeeee](./HashMapInternals.md#how-hashmap-calculates-the-bucket-index) just re explained anthe

The simplified bucket calculation is:
```text
index = hash & (capacity - 1);
```
Here, suppose capacity is 16.
```java
index = hash & (16 - 1);

index = hash & 15;
```
now as it is 16 bit capacity as 2⁴ Java will use the last 4 bits of the hash to determine the bucket 

if we had used 32 bit capacity 2⁵ i.e [hash & (32 - 1)] Java will use the last 5 bit of the hash to determine the bucket 

So, its basically the power of 2 which determines how many bits we should consider 

And here is where the problem begins.

**_The problem: Hash codes can have similar lower bits_**

Let's say we have four different employees with the following hash codes.

| Employee | Hash Code (Decimal) | Binary (Last 8 Bits) |
|----------|---:|---|
| Aliece   | 16 | `00010000` |
| Bob      | 32 | `00100000` |
| Eve      | 48 | `00110000` |
| Root     | 64 | `01000000` |

Assume HashMap capacity = 16 (So, as per rule we will consider 4 lower bits only)

The bucket calculation is:
```text
index = hash & 15; //00001111  (15)
```

Let's calculate each one:

Bitwise & (Returns `1` when both bits are `1`)

**_Aliece_**
```text
  00010000  (16)
& 00001111  (15)
-----------
  00000000  (0)
```

**_Bob_**
```text
  00100000  (32)
& 00001111  (15)
-----------
  00000000  (0)
```

**_Eve_**
```text
  00110000  (48)
& 00001111  (15)
-----------
  00000000  (0)
```

**_Root_**
```text
  01000000  (64)
& 00001111  (15)
-----------
  00000000  (0)
```
What happened? All four employees went to the same bucket!
![img.png](HashCollision.png)

This is a collision problem. Different hash codes are producing the same bucket index

Why did this happen?

Because HashMap only looked at the last 4 bits.

It completely ignored the higher bits!

Even though the hash codes were different, their last 4 bits were all zero.

Java's solution: Spread Hashing.

### What exactly is Spread Hashing?
Spread hashing is a technique used by Java HashMap to mix the higher bits of a hash code into its lower bits.

Why?

Because HashMap uses the lower bits to calculate the bucket index.

So instead of allowing the higher bits to go unused, Java brings some of their information into the lower bits.

This helps distribute keys across buckets more effectively.

The actual formula in Java

In modern Java HashMap implementations, the spread function is essentially:
```java
static final int hash(Object key) {
    int h;

    return (key == null) ? 0 :
        (h = key.hashCode()) ^ (h >>> 16);
}
```
The important part is:
```text
spreadHash = h ^ (h >>> 16);
```
Let's understand this one piece at a time.

There are two operations here:
- `>>>` : Unsigned right shift
- `^` : Bitwise XOR.

#### Let's Understand >>> 16 with a numerical example

Let's take a hash code:
```text
h = 305419896
```
Its 32-bit binary representation is:
```text
00010010001101000101011001111000
```
Now Java performs:
```text
h >>> 16
```
This means:

Move all bits 16 positions to the right and fill the left side with zeros.

Before:
```text
00010010001101000101011001111000
```
After >>> 16:
```text
00000000000000000001001000110100
```
In decimal:
```text
h          = 305419896
h >>> 16   = 4660
```
Notice something interesting:

The original higher 16 bits have now moved into the lower 16-bit position.

That's exactly what we wanted!

#### Now understand XOR (^)

XOR compares two bits.

Its rules is simpull (Returns `1` when the bits are different)

Now let's apply XOR to our actual number(305419896)

Original hash:
```text
00010010001101000101011001111000
```
After >>> 16:
```text
00000000000000000001001000110100
```
Now we Perform XOR:
```text
  00010010001101000101011001111000
^ 00000000000000000001001000110100
-----------------------------------
  00010010001101000100010001001100
```
Result is 
```text
Spread hash = 305415244
```

#### Now let's see how spread hashing reduces collisions
Four warehouse delivery trucks

Imagine four delivery trucks have these hash codes:

| Truck | Hash Code |
|---|---:|
| Truck A | 65536 |
| Truck B | 131072 |
| Truck C | 196608 |
| Truck D | 262144 |

Assume HashMap capacity is 16.

First, without spread hashing:
```text
index = hash & 15; //index = hash & (capacity - 1);
```
| Truck | Hash Code (Decimal) | Binary (16 Bits) |     Bucket |
|---|---:|-------------------------------------------|-----------:|
| A | 65536 | `00000001 00000000`                       |          0 |
| B | 131072 | `00000010 00000000`                       |          0 |
| C | 196608 | `00000011 00000000`                       |          0 |
| D | 262144 | `00000100 00000000`                       |          0 |

Now let's apply spread hashing.

Formula:
```text
spreadHash = h ^ (h >>> 16);
```
Let's calculate Truck A.

Truck A

```text
Original hash = 65536

Binary:
00000000000000010000000000000000

h >>> 16:
00000000000000000000000000000001

XOR:
00000000000000010000000000000001 // 65537
```
Bucket index now: index = hash & (capacity - 1)
```text
65537 & 15
```
```text
65537     00000000000000010000000000000001
15      & 00000000000000000000000000001111
        -----------------------------------
          00000000000000000000000000000001
```
```text
Binary = 00000000000000000000000000000001
Decimal = 1
```
Now after spreadHash the truck A will go to Bucket 1:
```text
65537 & 15 = 1
```
Now let's calculate all four (Neeku H.W ah remaining trucks bucket identify kro)

| Truck | Original Hash | Shifted Value (`hash >>> 16`) | Spread Hash (`hash ^ (hash >>> 16)`) | Bucket |
|---|---:|---:|---:|---:|
| A | 65536 | 1 | 65537 | 1 |
| B | 131072 | 2 | 131074 | 2 |
| C | 196608 | 3 | 196611 | 3 |
| D | 262144 | 4 | 262148 | 4 |

![img.png](ResultSpreadHash.png)

ayipaay

