We are given a string s.

We need to check whether the string is a palindrome.

A palindrome is a word or sentence that reads the same forward and backward.

But there are two important conditions in this problem:

Convert all uppercase letters into lowercase letters.

Remove all non-alphanumeric characters (spaces, commas, special characters, etc.).

What are alphanumeric characters?

Letters: a-z and A-Z

Numbers: 0-9

Let's understand with examples.

Example 1
Input:
```text
s = "A man, a plan, a canal: Panama"
```
First, convert uppercase letters to lowercase:
```text
a man, a plan, a canal: panama
```
Next, remove spaces and special characters:
```text
amanaplanacanalpanama
```
Now, read it forward and backward.

Both are the same!

O/p: true

Example 2
Input:
```text
s = "race a car"
```
After removing spaces:
```text
raceacar
```
Read backward:
```text
racaecar
```
They are different.

Output: false

### Approach: Two Pointers
We will use an approach called Two Pointers.

This approach is simple and efficient.

Instead of creating another string after removing special characters, we can directly check the original string using two pointers.

What are two pointers?

We use two variables:
- leftPointer – Starts from the beginning of the string.
- rightPointer – Starts from the end of the string.

We compare characters from both sides.

```text
s = "madam"

    m   a   d   a   m
    ↑               ↑
  left            right
```
Compare m and m → Match.

Move both pointers inward.
```text
s = "madam"

    m   a   d   a   m
        ↑       ↑
      left    right
```
Compare a and a → Match.

Move both pointers inward.
```text
s = "madam"

    m   a   d   a   m
            ↑
       left = right
```
All characters matched!

Palindrome: true

### Main logic
Initialize leftPointer to 0.

Initialize rightPointer to s.length() - 1.

Skip any non-alphanumeric characters from the left.

Skip any non-alphanumeric characters from the right.

Convert the remaining characters to lowercase and compare them.

If they are different, return false.

If they are equal, move both pointers inward.

If all comparisons pass, return true.

### Solution
[Solution](ValidPalindrome.java)

### How solution works

**Step 1: Initialize two pointers**
```java
int leftPointer = 0;
int rightPointer = s.length() - 1;
```
Why s.length() - 1?

Because Java string indexes start from 0.

For a string of length 5, the last index is 4.

**Step 2: While loop**
```java
while (leftPointer < rightPointer)
```
This loop continues as long as the left pointer is before the right pointer.

Why?

Because we need to compare characters from both ends towards the middle.

Once both pointers meet or cross each other, we have completed all necessary comparisons.

**Step 3: Skip non-alphanumeric characters from the left**
```java
if (!Character.isLetterOrDigit(s.charAt(leftPointer))) {
    leftPointer++;
    continue;
}
```
Character.isLetterOrDigit()

This Java method checks whether a character is:

A letter(a, z, s, p) //true

A digit(5, 10) //true

When a non-alphanumeric character is found:
```java
leftPointer++;
```
We move the left pointer one position forward.

What does continue do?

continue skips the remaining statements in the current loop iteration and starts the next iteration.

This is important!

We don't want to compare a space or comma with another character.

**Step 4: Skip non-alphanumeric characters from the right**
```java
if (!Character.isLetterOrDigit(s.charAt(rightPointer))) {
    rightPointer--;
    continue;
}
```
This is similar to the previous step.

The only difference is that we move from right to left.

**Step 5: Convert characters to lowercase**
```java
char leftCharacter = Character.toLowerCase(s.charAt(leftPointer));

char rightCharacter = Character.toLowerCase(s.charAt(rightPointer));
```

**Step 6: Compare both characters**
```java
if (leftCharacter != rightCharacter) {
    return false;
}
```
This is the most important condition.

If the characters are different, the string is not a palindrome.

As soon as a mismatch occurs, return false.

**Step 7: Move both pointers**
```java
leftPointer++;
rightPointer--;
```
If both characters match, we don't need to check them again.

So:

Move the left pointer one step forward.

Move the right pointer one step backward.

We continue checking the remaining characters.

**Step 8: Return true**
```java
return true;
```
If the while loop finishes without finding any mismatch, the string is a palindrome.

Therefore, return true.

### Complete Dry Run
Let's take the main example:
```text
s = "A man, a plan, a canal: Panama";
```
After ignoring spaces and special characters and converting letters to lowercase, the effective string is:
```text
amanaplanacanalpanama
```
| Step | Left character | Right character | Result |
|---:|:---:|:---:|---|
| 1 | a | a | Match |
| 2 | m | m | Match |
| 3 | a | a | Match |
| 4 | n | n | Match |
| 5 | a | a | Match |
| 6 | p | p | Match |
| 7 | l | l | Match |
| 8 | a | a | Match |
| 9 | n | n | Match |
| 10 | a | a | Match |

All characters match.

Therefore:

Output: true

