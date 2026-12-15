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











































