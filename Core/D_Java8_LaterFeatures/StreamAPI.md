## Stream API

Java Stream API is a feature introduced in Java 8 that allows us to process collections of data in a declarative and functional programming style.

It makes operations like filtering, sorting, mapping, searching, and collecting data easier without writing traditional loops.

A stream is not a data structure. It does not normally store elements itself; it processes elements from a source such as a collection, array or generated sequence.

Suppose an order management application needs to find the total amount of all paid orders above ₹1,000.

Without Stream API
```java
List<Integer> paidOrderAmounts = List.of(500, 1200, 800, 2500, 1500);

int total = 0;

for (int amount : paidOrderAmounts) {
    if (amount > 1000) {
        total += amount;
    }
}

System.out.println(total); // 5200
```

With Stream API
```java
int total = paidOrderAmounts.stream()
        .filter(amount -> amount > 1000)
        .mapToInt(Integer::intValue)
        .sum();

System.out.println(total); // 5200
```
Here, we describe what we want to do rather than manually managing the iteration

### Imperative vs declarative programming
| Imperative                      | Declarative                               |
|---------------------------------|-------------------------------------------|
| Describes how to perform a task | Describes what result is required         |
| Explicit loops                  | Stream operations                         |
| Manual iteration control        | Internal iteration                        |
| Often uses mutable variables    | Often uses transformations and reductions |
| `for`, `while`                  | `filter`, `map`, `reduce`                 |

Note: Streams are not always faster or better than loops. A loop can be clearer for complex control flow, multiple early exits or operations requiring carefully managed mutable state.

### Stream pipeline structure
A stream pipeline consists of three parts:
![img.png](StreamPipeline.png)
```java
List<String> customerNames = orders.stream() // Source
        .filter(order -> order.isPaid())     // Intermediate
        .map(Order::getCustomerName)         // Intermediate
        .distinct()                          // Intermediate
        .toList();                            // Terminal
```
Stream.toList() was introduced in Java 16 and returns an unmodifiable list. For Java 8, we use .collect(Collectors.toList()) 

A pipeline can have zero or more intermediate operations and one terminal operation when it is evaluated

### Creating streams
1. From a collection
```java
List<String> customers = List.of("Alice", "Bob", "Charlie");

Stream<String> customerStream = customers.stream();
```

2. From an array
```java
int[] amounts = {100, 200, 300};

IntStream amountStream = Arrays.stream(amounts);

int total = Arrays.stream(amounts).sum();
```
For an object array, Arrays.stream() returns a `Stream<T>`.

3. Using Stream.of() and Stream.empty()

Java provides two useful methods to create streams directly:
- Stream.of() – Creates a stream containing the given elements.
- Stream.empty() – Creates an empty stream containing no elements.

Both methods are static methods of the Stream interface.
```java
Stream<String> statuses = Stream.of("PAID", "PENDING", "CANCELLED");

Stream<String> emptyStream = Stream.empty();
```

4. Using Stream.generate()
   
Stream.generate() is used to generate values automatically, one after another.

It uses a Supplier, which provides values whenever they are requested.

(A Supplier is a functional interface in Java that supplies (returns) a value whenever it is called. It does not take any input)
```java
List<Double> randomValues = Stream.generate(Math::random) //Math::random is the supplier
        .limit(3) // akes only 3 random numbers.
        .collect(Collectors.toList());
```

Possible O/p or may be differ due to random operation:
```text
[0.25, 0.78, 0.43]
```

5. Using primitive streams
```java
int total = IntStream.rangeClosed(1, 5).sum();

System.out.println(total); // 15
```
| Method                        | Generated values |
|-------------------------------|------------------|
| `IntStream.range(1, 5)`       | 1, 2, 3, 4       |
| `IntStream.rangeClosed(1, 5)` | 1, 2, 3, 4, 5    |
| `IntStream.of(10, 20)`        | 10, 20           |


Primitive streams include IntStream, LongStream and DoubleStream. T
hey avoid boxing each value into wrapper objects and provide operations such as sum(), average() and summaryStatistics().

### Intermediate operations
Intermediate operations are operations that transform or filter the data in a Stream.

In simple words, they help us prepare or modify the data.

Important points:
- They return another Stream.
- We can use multiple intermediate operations together.
- They are lazy, meaning they don't execute immediately.
- They execute only when a terminal operation is called.

#### Some of the common Intermediate Operations

| **Operation**    | **Meaning**                                                     |
|------------------|-----------------------------------------------------------------|
| **`filter()`**   | Selects elements based on a condition                           |
| **`flatMap()`**  | converts/combines multiple small Streams into one single Stream |
| **`sorted()`**   | Sorts the elements                                              |
| **`distinct()`** | Removes duplicate elements                                      |
| **`limit()`**    | Takes only a specific number of elements                        |
| **`skip()`**     | Skips a specific number of elements                             |
| **`peek()`**     | Helps inspect elements while processing                         |

1. filter() — select elements
   
Signature:
```java
Stream<T> filter(Predicate<? super T> predicate)
```

The predicate returns true for elements to retain.
```java
List<Integer> amounts = Arrays.asList(500, 1200, 800, 2500);

List<Integer> result = amounts.stream()
        .filter(amount -> amount > 1000)
        .collect(Collectors.toList());

System.out.println(result); // [1200, 2500]
```
filter() does not change the type of each retained element.

2. map() — transform elements

Signature:
```java
<R> Stream<R> map(Function<? super T, ? extends R> mapper)
```
```java
List<String> customerNames = Arrays.asList("Alice", "Bob");

List<Integer> nameLengths = customerNames.stream()
        .map(String::length)
        .collect(Collectors.toList());

System.out.println(nameLengths); // [5, 3]
```
The output type can differ from the input type: here Stream<String> becomes Stream<Integer>

3. flatMap() — flatten nested data

Suppose each order contains multiple product names.
```java
List<List<String>> orderItems = Arrays.asList(
        Arrays.asList("Laptop", "Mouse"),
        Arrays.asList("Keyboard", "Monitor")
);

List<String> products = orderItems.stream()
        .flatMap(List::stream)
        .collect(Collectors.toList());

System.out.println(products);
```
Output: `[Laptop, Mouse, Keyboard, Monitor]`

| `map()`                                         | `flatMap()`                              |
|-------------------------------------------------|------------------------------------------|
| One output value per input                      | Zero or more output values per input     |
| Transforms elements                             | Transforms and flattens streams          |
| Can produce nested collections                  | Removes one level of stream nesting      |
| `map(List::stream)` gives `Stream<Stream<T>>`    | `flatMap(List::stream)` gives `Stream<T>` |

4. distinct() — remove duplicates
```java
List<Integer> result = Arrays.asList(10, 20, 10, 30, 20)
        .stream()
        .distinct()
        .collect(Collectors.toList());

System.out.println(result); // [10, 20, 30]
```
For objects, distinct() uses equality according to equals() if the equals() becomes true the first occurrence is retained

5. sorted() — sort elements
   
Natural ordering:
```java
List<Integer> result = Arrays.asList(30, 10, 40, 20)
        .stream()
        .sorted()
        .collect(Collectors.toList());
```
Output: [10, 20, 30, 40].

Custom ordering:
```java
List<Integer> descending = numbers.stream()
        .sorted(Comparator.reverseOrder())
        .collect(Collectors.toList());
```

6. limit() — restrict the number of elements
```java
List<Integer> firstThree = IntStream.rangeClosed(1, 10)
        .limit(3)
        .boxed()
        .collect(Collectors.toList());

// [1, 2, 3]
```

7. skip() — ignore the first N elements
```java
List<Integer> remaining = IntStream.rangeClosed(1, 6)
        .skip(2)
        .boxed()
        .collect(Collectors.toList());

// [3, 4, 5, 6]
```

Order matters:
```java
numbers.stream().filter(n -> n > 10).limit(3);
numbers.stream().limit(3).filter(n -> n > 10);
```
The first pipeline takes up to three matching elements. The second filters only the first three source elements.

8. peek() — inspect elements
```java
List<Integer> result = numbers.stream()
        .filter(n -> n > 10)
        .peek(n -> System.out.println("After filter: " + n))
        .map(n -> n * 2)
        .collect(Collectors.toList());
```
We Use it for debugging, not essential side effects.

#### Stateless vs stateful intermediate operations
This classification is important for understanding memory usage, lazy evaluation and parallel performance.

| Stateless   | Stateful     |
|-------------|--------------|
| `filter()`  | `distinct()` |
| `map()`     | `sorted()`   |
| `flatMap()` | `limit()`    |
| `peek()`    | `skip()`     |

Stateless operations can process an element without retaining information about previously processed elements. Stateful operations depend on information about other elements or the position in the sequence.

Not every stateful operation needs to buffer the entire stream. For example, sequential limit() can simply track how many elements have passed, whereas sorted() generally buffers its input.

### Terminal operations
Terminal operations are operations that produce the final result of a Stream or perform a final action.

In simple words, they tell Java: "Now execute the Stream operations and give me the result."

Important points:
- They do not return another Stream.
- They trigger the execution of intermediate operations.
- Once a terminal operation is used, that Stream cannot be reused.

#### Some of the Common Terminal Operations

| **Operation**     | **Meaning**                                    |
|-------------------|------------------------------------------------|
| **`forEach()`**   | Performs an action on every element            |
| **`collect()`**   | Collects elements into a List, Set, etc.       |
| **`count()`**     | Counts the number of elements                  |
| **`reduce()`**    | Combines elements into one result              |
| **`min()`**       | Finds the smallest element                     |
| **`max()`**       | Finds the largest element                      |
| **`anyMatch()`**  | Checks whether any element matches a condition |
| **`allMatch()`**  | Checks whether all elements match a condition  |
| **`noneMatch()`** | Checks whether no elements match a condition   |
| **`findFirst()`** | Returns the first element                      |


1. forEach() — perform an action
```java
List<String> statuses = Arrays.asList("PAID", "PENDING");

statuses.stream().forEach(System.out::println);
```
forEach() accepts a `Consumer<T>` and returns void.

For simply iterating over a collection, statuses.forEach(...) is also available; a stream is not required

2. collect() — accumulate into a container(List, Set, etc...)
```java
List<String> paidStatuses = statuses.stream()
        .filter(status -> status.equals("PAID"))
        .collect(Collectors.toList());
```
Common collectors:
```java
Collectors.toList()
Collectors.toSet()
Collectors.toMap()
Collectors.joining()
Collectors.groupingBy()
Collectors.partitioningBy()
```
Collectors.toList() does not guarantee a specific list implementation or mutability. If we specifically need an ArrayList, we use Collectors.toCollection(ArrayList::new).

3. reduce() — combine elements
```java
List<Integer> amounts = Arrays.asList(100, 200, 300);

int total = amounts.stream()
        .reduce(0, Integer::sum);

System.out.println(total); // 600
```
- 0 is the identity value.
- Integer::sum is the combining operation.
- The operation must be associative for correct parallel reduction, and the identity must be neutral.

Internally:
```text
0 + 100 = 100
100 + 200 = 300
300 + 300 = 600
```
Without an identity:
```java
Optional<Integer> total = amounts.stream()
        .reduce(Integer::sum);
```
The result is optional because the stream might be empty

4. count() — count elements
```java
long count = amounts.stream()
        .filter(amount -> amount >= 200)
        .count();

System.out.println(count); // 2
```
Note: count() returns long, not int.

5. min() and max() — find extremes
```java
Optional<Integer> highest = amounts.stream()
        .max(Integer::compareTo);

Optional<Integer> lowest = amounts.stream()
        .min(Integer::compareTo);
```
These return `Optional<T> `because an empty stream has no minimum or maximum.

### Streams are single-use
A stream cannot be reused after a terminal operation.
```java
Stream<Integer> stream = Arrays.asList(10, 20, 30).stream();

long count = stream.count();

stream.forEach(System.out::println); // IllegalStateException
```
A stream represents a one-time traversal pipeline, not a reusable collection.

### Lazy evaluation
Lazy evaluation means that intermediate stream operations generally do not process elements when they are declared. Processing begins when a terminal operation is invoked.

Example 1: Proving lazy evaluation
```java
List<Integer> orderAmounts = Arrays.asList(100, 200, 300, 400);

Stream<Integer> pipeline = orderAmounts.stream()
        .filter(amount -> {
            System.out.println("Filtering: " + amount);
            return amount > 150;
        })
        .map(amount -> {
            System.out.println("Mapping: " + amount);
            return amount * 2;
        });

System.out.println("Pipeline created");

Optional<Integer> first = pipeline.findFirst();

System.out.println(first);
```
Output:
```text
Pipeline created
Filtering: 100
Filtering: 200
Mapping: 200
Optional[400]
```
Notice that:
- Neither filter() nor map() executes when the pipeline is created.
- findFirst() triggers evaluation.
- 100 is rejected by the filter.
- 200 passes the filter and is transformed to 400.
- The remaining elements are not processed because the first result has been found.

Example 2: Element-by-element processing

A common assumption is that a stream first filters every element, then maps every filtered element. 
For a sequential pipeline of stateless operations, processing can instead flow through the stages one element at a time.

```java
List<Integer> result = Arrays.asList(1, 2, 3, 4)
        .stream()
        .filter(number -> {
            System.out.println("Filter " + number);
            return number % 2 == 0;
        })
        .map(number -> {
            System.out.println("Map " + number);
            return number * 10;
        })
        .collect(Collectors.toList());
```

Output:
```text
Filter 1
Filter 2
Map 2
Filter 3
Filter 4
Map 4
```
Result: [20, 40]
![img.png](StreamElByElMapping.png)

The rejected elements never reach map(). This behavior is often called pipeline fusion or processing stages together.

Example 3: Short-circuiting

A short-circuiting operation can stop processing once it has enough information to produce a result.

```java
boolean found = Arrays.asList(10, 20, 30, 40)
        .stream()
        .peek(System.out::println)
        .anyMatch(number -> number > 15);

System.out.println(found);
```
Output:
```text
10
20
true
```
30 and 40 are not needed in this sequential example.

| Operation     | Short-circuit behavior                                           |
|---------------|------------------------------------------------------------------|
| `findFirst()` | Stops after obtaining the first element                          |
| `findAny()`   | Stops after obtaining an element                                 |
| `anyMatch()`  | Can stop at the first match                                      |
| `allMatch()`  | Can stop at the first failure                                    |
| `noneMatch()` | Can stop at the first match                                      |
| `limit(n)`    | Restricts the number of downstream elements                      |
| `takeWhile()` | Stops taking when the predicate first fails on an ordered stream |

Short-circuiting does not guarantee that only the minimum number of 
elements will be processed in parallel pipelines or when upstream operations require more work.


### Sequential vs parallel streams

```java
Stream<Integer> sequential = numbers.stream();

Stream<Integer> parallel = numbers.parallelStream();
```
A sequential stream processes its pipeline sequentially. A parallel stream can split work across multiple threads and combine results.

| Sequential streams                                        | Parallel streams                      |
|-----------------------------------------------------------|---------------------------------------|
| Sequential processing                                     | Potentially concurrent processing     |
| Lower coordination overhead                               | Splitting and combining overhead      |
| Easier to reason about                                    | Requires care with shared state       |
| Good default                                              | Useful for suitable large workloads   |
| Encounter order generally preserved by ordered operations | Order depends on source and operation |

When parallel streams can help
- Large datasets with sufficient independent work per element.
- CPU-intensive, stateless operations.
- Sources that split efficiently, such as arrays and ArrayList.
- Operations that combine results efficiently.

When to avoid them
- Small collections or very cheap operations.
- Blocking database or network calls without careful resource management.
- Shared mutable state or order-sensitive side effects.
- Situations where common-pool contention or predictable latency matters.

Incorrect example: shared mutable state
```java
List<Integer> result = new ArrayList<>();

numbers.parallelStream().forEach(result::add); // Unsafe
```
Multiple threads may mutate the same ArrayList concurrently.

Correct approach:
```java
List<Integer> result = numbers.parallelStream()
        .filter(n -> n > 10)
        .collect(Collectors.toList());
```
The collector manages accumulation and combination. 

Do not assume that the resulting list itself is thread-safe for later concurrent modifications.

