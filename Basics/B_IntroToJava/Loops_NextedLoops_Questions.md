Q.1: Difference b/w break and continue?

Answer:

| Feature | `break` | `continue` |
|---|---|---|
| **Purpose** | Terminates the loop | Skips the current iteration |
| **Control flow** | Control moves outside the loop | Control moves to the next iteration |
| **Loop execution** | Loop does not continue | Loop continues with the next iteration |
| **Usage** | Used to stop loop execution | Used to skip selected iterations |

Q.2: What is the output?
```text
for (int i = 1; i <= 5; i++) {
    System.out.print(i + " ");
    i++;
}
```

Answer: 1 3 5 

Explanation:

The for loop update and the i++ inside the body both increment i.

| Iteration | Value Printed | Value After Body `i++` | Value After `for` Update |
|---|---:|---:|---:|
| 1 | 1 | 2 | 3 |
| 2 | 3 | 4 | 5 |
| 3 | 5 | 6 | 7 |


Q.3: Print a triangle using stars.
```text
*
* *
* * *
* * * *
* * * * *
```

Answer:
```text
for (int i = 1; i <= 5; i++) {

    for (int j = 1; j <= i; j++) {
        System.out.print("* ");
    }

    System.out.println();
}
```
Explanation:

Notice the condition: `j <= i`

The number of stars depends on the outer loop variable.

Q.4: Print a inverted triangle using stars.
```text
* * * * *
* * * *
* * *
* *
*
```

Answer:
```text
for (int i = 5; i >= 1; i--) {

    for (int j = 1; j <= i; j++) {
        System.out.print("* ");
    }

    System.out.println();
}
```
Explanation:
- Outer loop starts from 5 and decreases.
- Inner loop prints stars based on the value of i.
- Every new row has one star less.


Q.5: Print a Pyramid pattern
```text
    *
   * *
  * * *
 * * * *
* * * * *
```

Answer:
```java
public class Main {
    public static void main(String[] args) {

        // Outer loop: controls rows
        for (int i = 1; i <= 5; i++) {

            // Inner loop: prints spaces
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }

            // Inner loop: prints stars
            for (int k = 1; k <= i; k++) {
                System.out.print("* "); //here the extra space do the magic of alignment
            }

            // Moves to the next line
            System.out.println();
        }
    }
}
```