## Fail-Fast Behaviour and Concurrent Modification

### What is Concurrent Modification?
Concurrent modification means that a collection is modified while an operation such as iteration is in progress, in a way that conflicts with the traversal mechanism.

Consider:
```java
List<String> products = new ArrayList<>();

products.add("Laptop");
products.add("Keyboard");
products.add("Mouse");

Iterator<String> iterator = products.iterator();

while (iterator.hasNext()) {

    String product = iterator.next();

    if (product.equals("Keyboard")) {
        products.remove(product);
    }
}
```

This code can throw:
```java
java.util.ConcurrentModificationException
```
Why?

Because:
1. We created an Iterator.
2. The Iterator started traversing the List.
3. We directly removed an element using the List.
4. The List's structural modification state changed.
5. The Iterator detected that the collection had been modified unexpectedly.

**Important**: Concurrent modification does not necessarily mean multiple threads are involved.

Even this single-threaded program can cause the exception.

#### Structural vs Non-Structural Modification
This distinction is fundamental to understanding ConcurrentModificationException.









































































