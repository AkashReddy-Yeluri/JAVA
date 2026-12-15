We are given:
- An integer array nums.
- An integer val.
  We need to remove all occurrences of val from the array.

There are two important conditions:
1. We must modify the original array (in-place). We should not create another array to store the result.
2. We must return the number of elements that are not equal to val.

Let's understand with examples.

Example 1
Input:
```text
nums = [3, 2, 2, 3]
val = 3
```
We need to remove all occurrences of 3.

After removing 3:
```text
nums = [2, 2]
```
Output: 2

Example 2
Input:
```text
nums = [0, 1, 2, 2, 3, 0, 4, 2]
val = 2
```
Remove all occurrences of 2.

Remaining elements:
```text
[0, 1, 3, 0, 4]
```
There are five elements remaining.

Output: 5

**Important**: The order of the remaining elements does not matter according to the problem. We only need to ensure that the first k positions contain all elements that are not equal to val.


### Approach: Two Pointers
We can solve this problem using two pointers.

We'll use two variables:
- currentIndex – Used to visit every element in the original array.
- nextPosition – Represents the position where the next valid element should be placed.
  
Initially:
```java
int nextPosition = 0;
```
Why zero?

Because we want to start placing valid elements from the beginning of the array.

Let's understand this with an example.
```text
nums = [0, 1, 2, 2, 3, 0, 4, 2]
val = 2
```
Initially:
```text
nextPosition = 0
currentIndex = 0
```
We move currentIndex from left to right and check every element.

Our rule is simple:
- If the current element is equal to val, ignore it.
- Otherwise, copy it to nextPosition and increment nextPosition.

Let's walk through it.

Step 1
```text
nums = [0, 1, 2, 2, 3, 0, 4, 2]
        ↑
   currentIndex
```
Current element:
```java
nums[0] = 0
```
Is 0 equal to 2?

No.

Therefore, keep it at the next valid position.
```java
nums[nextPosition] = nums[currentIndex];
nextPosition++;
```
Array:
```text
[0, 1, 2, 2, 3, 0, 4, 2]
```
Now:
```text
nextPosition = 1
```
Step 2
Current element:
```java
nums[1] = 1
```
Is 1 equal to 2?

No.

Copy it to the next valid position.
```text
[0, 1, 2, 2, 3, 0, 4, 2]
```
Now:
```text
nextPosition = 2
```
Step 3
Current element:
```text
nums[2] = 2
```
Is 2 equal to 2?

Yes.

Ignore it.

Do not increment nextPosition.
```text
nextPosition = 2
```
Why is nextPosition still 2?

Because we haven't placed a valid element yet.

The next valid element should still be placed at index 2.

When the next iteration finds 3, this happens:
```text
nums[2] = nums[4];
```
Array becomes:
```java
[0, 1, 3, 2, 3, 0, 4, 2]
```
Notice that the unwanted 2 at index 2 gets overwritten by 3.

Key concept: We don't immediately delete unwanted elements. We leave them temporarily and overwrite them when we find valid elements.

### Main Logic
Now let's summarize the algorithm before writing Java code.
1. Initialize nextPosition = 0.
2. Use a for loop to visit every element in the array.
3. Check whether the current element is equal to val.
4. If it is equal, ignore it.
5. If it is not equal, copy it to nums[nextPosition].
6. Increment nextPosition.
7. After the loop finishes, return nextPosition.
   
Why do we return nextPosition?

Because it represents the number of valid elements we have placed in the beginning of the array.

### Solution
[Solution](RemoveElement.java)


### How the Solution Works

**Step 1: Initialize nextPosition**
```java
int nextPosition = 0;
```
This variable represents the index where we should place the next valid element.

Initially, it is 0 because we want to start filling the array from the beginning.

**Step 2: For loop**
```java
for (int currentIndex = 0; currentIndex < nums.length; currentIndex++)
```
We use a for loop to visit every element in the array.

Here:
- currentIndex = 0: Start from the first element.
- currentIndex < nums.length: Continue until the last element.
- currentIndex++: Move to the next element.
  
Why do we need two indexes?

Because they have different responsibilities.
- currentIndex ->	Reads every element in the original array.
- nextPosition -> Tracks where the next valid element should be placed.

**Step 3: Check whether the element is valid**
```java
if (nums[currentIndex] != val)
```
This condition checks whether the current element is different from val.

_Important_: When the condition is false, we don't increment nextPosition. This is how we skip unwanted elements.

**Step 4: Copy the valid element**
```java
nums[nextPosition] = nums[currentIndex];
```
It copies the current valid element into the next available position.

For example:
```java
nums = [0, 1, 2, 2, 3, 0, 4, 2]

currentIndex = 4
nextPosition = 2
```
Current element:
```text
nums[4] = 3
```
We execute:
```text
nums[2] = nums[4];
```
Array becomes:
```text
[0, 1, 3, 2, 3, 0, 4, 2]
```
We have overwritten an unwanted element with a valid element.

This is how we remove elements without creating another array.

**Step 5: Increment nextPosition**
```java
nextPosition++;
```
We have successfully placed one valid element.

Therefore, we move to the next available position.

Why don't we increment nextPosition when the element equals val?

Because we haven't placed any valid element.

We should keep the same position available for the next valid element.

**Step 6: Return nextPosition**
```java
return nextPosition;
```
After processing the entire array, nextPosition contains the total number of valid elements.

### Dry run
Example
```java
nums = [0, 1, 2, 2, 3, 0, 4, 2]
val = 2
```

| Step | currentIndex | Current element | Valid? | nextPosition after step | Action |
|---:|---:|---:|:---:|---:|---|
| 1 | 0 | 0 | Yes | 1 | Place 0 at index 0 |
| 2 | 1 | 1 | Yes | 2 | Place 1 at index 1 |
| 3 | 2 | 2 | No | 2 | Ignore |
| 4 | 3 | 2 | No | 2 | Ignore |
| 5 | 4 | 3 | Yes | 3 | Place 3 at index 2 |
| 6 | 5 | 0 | Yes | 4 | Place 0 at index 3 |
| 7 | 6 | 4 | Yes | 5 | Place 4 at index 4 |
| 8 | 7 | 2 | No | 5 | Ignore |
