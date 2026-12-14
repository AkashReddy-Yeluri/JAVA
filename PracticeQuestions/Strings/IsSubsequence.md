We are given two strings:

s – The string that we want to check.

t – The original string in which we need to find s.

Our task is to check whether s is a subsequence of t.

A subsequence means we can delete some characters from a string, but we must maintain the original order of the remaining characters.

Important: The characters don't need to be next to each other. They only need to appear in the same order.

Example 1 Input:
```text
s = "abc";
t = "ahbgdc";
```
Let's check whether we can find a, b, and c in t in the same order.
```text
t = a h b g d c
    ↑   ↑     ↑
    a   b     c
```
- First, we find a.
- After a, we find b.
- After b, we find c.

All characters are found in the correct order 

O/p: true

Example 2 Input:
```text
s = "axc";
t = "ahbgdc";
```
We need to find:
```text
a → x → c
```
We can find a, but there is no x anywhere in t.

Therefore, s is not a subsequence of t

O/p: false

### Approach: Two pointers
We will maintain two pointers:
- subsequenceIndex – Tracks the current character of s that we need to find
- originalStringIndex – Tracks the current character of t that we are checking

Consider:
```text
s = "abc";
t = "ahbgdc";
```
We start both pointers at index 0.
```text
s = a b c
    ↑
    subsequenceIndex

t = a h b g d c
    ↑
    originalStringIndex
```

**Step 1: Compare a with a.**

They match!

Move subsequenceIndex forward because we found the first required character.


**Step 2: Compare b with h.**

They don't match.

Move only originalStringIndex forward.

Why?

Because we are still searching for b.

**Step 3: Compare b with b.**

They match!

Move both pointers forward.

**Step 4: Continue searching for c.**

Eventually, we find c.

Now all characters of s have been found in the correct order.

Therefore, return true.

### Solution
[Solution](IsSubsequence.java)

### How solution works

**Step 1: Initialize two pointers**
```java
int subsequenceIndex = 0;
int originalStringIndex = 0;
```
We use two pointers because we need to compare characters from two different strings.

**Step 2: Understand the while loop**
```java
while (subsequenceIndex < s.length() && originalStringIndex < t.length())
```
This loop continues while:
1. We still have characters left to find in s.
2. We still have characters available in t.

We use && because both conditions must be true.

Why do we need these conditions?
- If we have found all characters of s, there is no need to continue.
- If we reach the end of t, there are no more characters to search.

**Step 3: Compare the characters**
```java
if (s.charAt(subsequenceIndex) == t.charAt(originalStringIndex))
```
This checks whether the current characters in both strings are equal.

For example:
```java
s.charAt(0) = 'a';
t.charAt(0) = 'a';
```
Since both characters are equal, the condition becomes true.

**Step 4: Move the subsequence pointer**
```java
subsequenceIndex++;
```
We execute this only when both characters match.

Why?

Because we have successfully found the current required character of s inside t.

So, we move to the next character that we need to find.

Important: We don't move this pointer when characters don't match.

We must continue searching for the same character.

**Step 5: Always move the original string pointer**
```java
originalStringIndex++;
```
This statement is outside the if condition.

That means it executes whether the characters match or not.

Why?

Because we need to examine every character in t in order.
- If characters match → Move both pointers.
- If characters don't match → Move only the pointer in t.

This is the most important logic in this problem.

**Step 6: Return the result**
```java
return subsequenceIndex == s.length();
```
This is how we decide whether s is a subsequence of t.

If subsequenceIndex reaches the length of s, it means we successfully found every character.

Therefore, return true.

Otherwise, return false.

###  Complete Dry Run

Let's take Example 1:
```text
s = "abc";
t = "ahbgdc";
```
Initially:
```text
subsequenceIndex = 0;
originalStringIndex = 0;
```

| Step | s character | t character | Match? | subsequenceIndex | originalStringIndex |
|---:|:---:|:---:|:---:|---:|---:|
| 1 | a | a | Yes | 1 | 1 |
| 2 | b | h | No | 1 | 2 |
| 3 | b | b | Yes | 2 | 3 |
| 4 | c | g | No | 2 | 4 |
| 5 | c | d | No | 2 | 5 |
| 6 | c | c | Yes | 3 | 6 |

Now the while loop stops because:
```java
subsequenceIndex == s.length() // 3 == 3
```

