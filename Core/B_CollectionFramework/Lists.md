## What is List
In our previous topic, we learned that List is an interface that extends the Collection interface.
```text
Iterable
   |
Collection
   |
  List
   |
   |---- ArrayList
   |---- LinkedList
   |---- Vector
```
A List represents an ordered collection of elements.

Its important characteristics:
1. Maintains insertion order.
2. Allows duplicate elements.
3. Supports index-based access.
4. Allows multiple null elements in implementations such as ArrayList and LinkedList.
   
Let's understand these characteristics using a real application.

Imagine you're developing an e-commerce application.

A customer adds products to their shopping cart.
```java
List<String> shoppingCart = new ArrayList<>();

shoppingCart.add("Laptop");
shoppingCart.add("Wireless Mouse");
shoppingCart.add("Keyboard");
shoppingCart.add("Laptop");
```
The List contains:
```text
Index       Product
-------------------------
0           Laptop
1           Wireless Mouse
2           Keyboard
3           Laptop
```
Notice:
- The insertion order is maintained.
- Laptop appears twice.
- Each element has an index.
- Index starts from zero.
  
You can retrieve an element using its index:
```java
System.out.println(shoppingCart.get(0)); //Laptop
System.out.println(shoppingCart.get(2)); //keyboard
```

Now let's understand the two major List implementations.

### ArrayList
ArrayList is a resizable-array implementation of the List interface.

Let's break that definition down.
- **Array**: Elements are stored using an underlying array.
- **Resizable**: Its internal array can grow when additional elements are added.
- **List**: It supports ordering, duplicates, and index-based access.
  
In simple terms:

ArrayList internally uses an array to store elements, but unlike a normal array, it can grow automatically when needed.

Real-world example

Imagine an e-commerce application displaying products.

Initially, the application has 3 products.
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");
```
Now the application receives more products.
```java
products.add("Monitor");
products.add("Webcam");
```
We don't need to create a new array manually.

ArrayList manages its internal storage automatically.

#### How does ArrayList work internally?
Suppose we create an ArrayList:
```java
ArrayList<String> products = new ArrayList<>();
```
Internally, ArrayList maintains an array to store references to objects.

Conceptually:
![img.png](ArrayListStorage.png)

Here, understand two important terms.

Size: Number of elements currently stored.

Capacity: Number of elements the internal array can hold before it needs to grow.

In this example:
```text
Size     = 3
Capacity = 5
```
The internal array has five slots, but only three contain elements.

Important: Size and capacity are not the same.

You can check size using:
```java
products.size();
```
However, ArrayList does not provide a public capacity() method.

Capacity is an internal implementation detail.

#### Default capacity of ArrayList

What happens when we write:
```java
ArrayList<String> products = new ArrayList<>();
```
Does Java immediately create an internal array of size 10?

In modern OpenJDK implementations, an empty ArrayList initially uses a shared empty array. The default backing array is allocated when the first element is added.

For the common default-constructor case:
- First insertion: backing array grows to capacity 10.
- When capacity is exhausted: a larger array is allocated.
- Existing elements are copied into the new array.

Example:
```java
ArrayList<String> products = new ArrayList<>();

products.add("Laptop");
```
Conceptually, after adding the first element:
![img.png](InitialArrayListCapacity.png)
The default capacity is 10 in this common implementation scenario.

But remember: this is an implementation detail, not a guarantee that every Java implementation must use the same growth policy.

#### How does ArrayList grow?
Suppose the internal array currently has capacity 10.

You add elements until all 10 positions are occupied.

Now you try to add the 11th element.

What happens?

ArrayList cannot simply put the new element into the existing array because there is no empty slot.

It needs a larger array.

In modern OpenJDK implementations, the usual growth policy is approximately 1.5 times the old capacity.

For example:
![img.png](NewCapacityAllocationArrayList.png)
The process:
1. A new, larger array is created.
2. Existing element references are copied into it.
3. The internal reference is updated to point to the new array.
4. The new element is inserted.

**Interview point**: Resizing is an expensive operation because elements need to be copied into a new array. 
However, adding elements at the end is still O(1) amortized.

#### Important ArrayList methods

| Method | Purpose |
|---|---|
| `add(element)` | Adds an element at the end. |
| `add(index, element)` | Inserts an element at a particular index. |
| `get(index)` | Retrieves an element at the specified index. |
| `set(index, element)` | Replaces the element at the specified index. |
| `remove(index)` | Removes the element at the specified index. |
| `remove(object)` | Removes the first matching element. |
| `contains(object)` | Checks whether an element exists. |
| `indexOf(object)` | Returns the index of the first matching element. |
| `lastIndexOf(object)` | Returns the index of the last matching element. |
| `size()` | Returns the number of elements. |
| `isEmpty()` | Checks whether the List is empty. |
| `clear()` | Removes all elements. |
| `subList(from, to)` | Returns a view of a specified range of elements (`to` is exclusive). |


Example: Adding elements
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Mouse");
products.add("Keyboard");
```

Example: Inserting at an index
```java
products.add(1, "Monitor");
```
```text
[Laptop, Monitor, Mouse, Keyboard]
```
Notice that Mouse and Keyboard shift one position to the right.

Example: Retrieving an element
```java
String product = products.get(2);

System.out.println(product); //Mouse
```

Example: Updating an element
```java
products.set(1, "Gaming Monitor");
```
This replaces the element at index 1.

It does not insert a new element.

#### How does ArrayList perform insertion in the middle?
Suppose an application displays a product ranking:
```text
Index  Product
0      Laptop
1      Mouse
2      Keyboard
3      Monitor
```
Now a newly launched product needs to be inserted at index 1.

```java
products.add(1, "Gaming Console");
```
What happens internally?

The elements from index 1 onward need to shift one position to the right.

The elements after the insertion point are shifted.

This means insertion at the beginning or middle can be expensive.

Similarly, removing an element from the beginning or middle requires shifting subsequent elements to fill the gap.

#### ArrayList time complexity
Let's assume the List contains n elements.

| Operation | Time Complexity | Reason |
|---|---|---|
| `get(index)` | O(1) | Direct index access. |
| `set(index, value)` | O(1) | Direct index replacement. |
| `add(element)` | O(1) amortized | Usually adds at the end; occasional resizing may take O(n). |
| `add(index, element)` | O(n) | Elements may need shifting. |
| `remove(index)` | O(n) | Elements may need shifting. |
| `remove(object)` | O(n) | Requires searching and potentially shifting elements. |
| `contains(object)` | O(n) | Linear search. |
| `indexOf(object)` | O(n) | Linear search. |
| Iteration | O(n) | Visits all elements. |


### LinkedList
LinkedList is a doubly linked list implementation of the List and Deque interfaces.

Unlike ArrayList, LinkedList does not store elements in a single continuous array.

Instead, it stores elements in individual nodes.

Each node contains:
1. Reference to the previous node.
2. The actual element.
3. Reference to the next node.
   
Let's understand this using an order-processing application.

Suppose an application maintains a sequence of pending orders.
```java
LinkedList<String> pendingOrders = new LinkedList<>();

pendingOrders.add("ORD-101");
pendingOrders.add("ORD-102");
pendingOrders.add("ORD-103");
```

Conceptually, the structure looks like this:
![img.png](DoublyLinkedListExample.png)
The important concept is that every node knows its previous and next node.

This is why it is called a doubly linked list.

#### How does LinkedList work internally?
Consider the following code:
```java
LinkedList<String> orders = new LinkedList<>();

orders.add("ORD-101");
orders.add("ORD-102");
orders.add("ORD-103");
```
Internally, Java creates nodes containing references to the elements and neighboring nodes.

A simplified representation of a node:
```java
class Node<E> {

    E item;

    Node<E> next;

    Node<E> previous;
}
```
This is an illustrative representation, not the exact source code.

The actual OpenJDK LinkedList implementation maintains:
- first reference to the first node.
- last reference to the last node.
- size to track the number of elements.

#### Important difference from ArrayList
ArrayList:
```text
Index-based array storage

[ORD-101] [ORD-102] [ORD-103]
```
LinkedList:
```text
Node <-> Node <-> Node
```
ArrayList accesses elements directly using indexes.

LinkedList generally needs to traverse nodes to reach a particular index.

#### How does insertion work in LinkedList?
Suppose we have:
```text
ORD-101 <-> ORD-102 <-> ORD-103
```
We want to insert a new order between ORD-101 and ORD-102.
```java
orders.add(1, "ORD-150");
```
Conceptually:
```text
Before
ORD-101
ORD-102
ORD-103

After
ORD-101
ORD-150
ORD-102
ORD-103
```
The links are updated:
1. ORD-101's next reference points to ORD-150.
2. ORD-150's previous reference points to ORD-101.
3. ORD-150's next reference points to ORD-102.
4. ORD-102's previous reference points to ORD-150.
   
Notice something:

LinkedList doesn't need to shift all subsequent elements like ArrayList.

It updates node references.

However, there is an important catch.

It still needs to locate the insertion position first.

For add(index, element), LinkedList generally traverses from the nearest end to find the position.

Therefore, arbitrary indexed insertion is O(n), not O(1).

#### How does deletion work in LinkedList?
Suppose we have:
```text
ORD-101 <-> ORD-102 <-> ORD-103
```
We want to remove ORD-102.

After removing the node:
```text
ORD-101 <-> ORD-103
```
The previous and next nodes are connected directly.

Unlike ArrayList, LinkedList doesn't need to shift all subsequent elements.

But again, finding the node by index or value can take O(n).

If we already have a reference to the relevant node through an iterator, unlinking that node is O(1).

This distinction is important:
- Finding the node: potentially O(n).
- Unlinking an already-known node: O(1).

#### LinkedList time complexity

| Operation | Time Complexity | Reason |
|---|---|---|
| `get(index)` | O(n) | Requires traversal to reach the node. |
| `set(index, value)` | O(n) | Requires finding the node before updating its value. |
| `add(element)` | O(1) | Adds at the tail (assuming a maintained tail reference). |
| `addFirst(element)` | O(1) | Updates head links. |
| `addLast(element)` | O(1) | Updates tail links. |
| `add(index, element)` | O(n) | Must locate the insertion position. |
| `removeFirst()` | O(1) | Removes the head node. |
| `removeLast()` | O(1) | Removes the tail node. |
| `remove(index)` | O(n) | Must locate the node before removing it. |
| `contains(object)` | O(n) | Requires linear search. |
| Iteration | O(n) | Visits nodes sequentially. |

One important detail: LinkedList is particularly useful for operations at the beginning and end, and it also implements Deque.

It is not automatically faster for arbitrary insertions and deletions.

#### ArrayList vs LinkedList

| Feature | ArrayList | LinkedList |
|---|---|---|
| Internal structure | Dynamic array | Doubly linked list |
| Memory layout | Array of references | Individual nodes |
| Index access | O(1) | O(n) |
| Search | O(n) | O(n) |
| Add at end | O(1) amortized | O(1) |
| Insert at beginning | O(n) | O(1) |
| Remove from beginning | O(n) | O(1) |
| Insert at arbitrary index | O(n) | O(n) |
| Memory overhead | Lower | Higher |
| Cache locality | Generally better | Generally poorer |
| Implements Deque | No | Yes |

#### Why is ArrayList usually faster for reading?
Suppose you have 100,000 product records.

You frequently need to retrieve products by index.

With ArrayList:
```java
Product product = products.get(50000);
```
It can directly access the corresponding array position.

With LinkedList:
```java
Product product = linkedProducts.get(50000);
```
It needs to traverse nodes to reach that position.

Therefore, ArrayList is generally better for index-based access.

#### Why does LinkedList require more memory?
ArrayList stores references in an underlying array.

LinkedList stores each element inside a node that also maintains previous and next references.

Therefore, LinkedList has additional memory overhead for node objects and references.

For large collections, this overhead can become significant.

#### What is cache locality?
This is a slightly deeper performance concept.

Modern processors use CPU caches to access frequently needed data faster.

ArrayList stores references in a contiguous array, which generally provides better memory locality.

LinkedList nodes are separate objects and may be scattered across memory.

As a result, ArrayList often performs better during sequential iteration too.

This is one reason why LinkedList can be slower than expected, even for some insertion/deletion-heavy workloads.


#### Iterating through Lists
Iteration means accessing elements one by one.

Java provides multiple ways to iterate over a List.

Let's use this example:
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Mouse");
products.add("Keyboard");
```
Method 1: Traditional for loop
```java
for (int i = 0; i < products.size(); i++) {

    System.out.println(products.get(i));
}
```
Useful when you need the index.

Method 2: Enhanced for loop
```java
for (String product : products) {

    System.out.println(product);
}
```
Useful when you only need the elements.

Method 3: Iterator
```java
Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    System.out.println(product);
}
```
Useful when you need controlled traversal and safe removal through the iterator.

Method 4: forEach
```java
products.forEach(product -> {

    System.out.println(product);

});
```
Uses Java's functional programming features.

We'll study these iteration mechanisms in a dedicated topic [Iteration topic](Iteration.md#5-foreach-method)

#### Coding Practice
Let's implement a small product inventory using ArrayList.
```java

import java.util.ArrayList;
import java.util.List;

public class ProductInventory {

    public static void main(String[] args) {

        List<String> products = new ArrayList<>();

        // Add products
        products.add("Laptop");
        products.add("Mechanical Keyboard");
        products.add("Wireless Mouse");

        // Insert a product at index 1
        products.add(1, "Monitor");

        // Display all products
        System.out.println("Product Inventory:");

        for (int i = 0; i < products.size(); i++) {

            System.out.println(
                i + " : " + products.get(i)
            );
        }

        // Update a product
        products.set(2, "Gaming Keyboard");

        // Remove a product
        products.remove("Wireless Mouse");

        System.out.println("\nUpdated Inventory:");

        for (String product : products) {

            System.out.println(product);
        }

        // Check whether a product exists
        System.out.println(
            "\nLaptop available: " +
            products.contains("Laptop")
        );

        // Total products
        System.out.println(
            "Total products: " + products.size()
        );
    }
}

```
O/p:
```text
Product Inventory:
0 : Laptop
1 : Monitor
2 : Mechanical Keyboard
3 : Wireless Mouse

Updated Inventory:
Laptop
Monitor
Gaming Keyboard

Laptop available: true
Total products: 3
```
Try modifying this program:
1. Add five products.
2. Insert a product at index 2.
3. Update the first product.
4. Remove the last product.
5. Check whether a particular product exists.
6. Print the final inventory.

