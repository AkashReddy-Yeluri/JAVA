We are given two strings:

haystack – The main string in which we need to search.

needle – The string that we want to find.

Our task is to find the index of the first occurrence of needle inside haystack.

If needle is not present in haystack, return -1.

Let's understand with an example.
```java
haystack = "sadbutsad";
needle = "sad";
```
Index positions:
```text
s  a  d  b  u  t  s  a  d
0  1  2  3  4  5  6  7  8
```
The word "sad" appears twice:

First occurrence starts at index 0.

Second occurrence starts at index 6.

We need the first occurrence.

Another Example:
```java
haystack = "leetcode";
needle = "leeto";
```
The word "leeto" does not exist inside "leetcode" so the out pur will be -1

### Approach: Brute Force (Character-by-Character Comparison)
We will use a simple approach called Brute Force.

Don't worry about the name. The idea is straightforward.

We will take each possible starting position in haystack and check whether the complete needle matches from that position.

Let's understand visually

Consider:
```java
haystack = "sadbutsad";
needle = "sad";
```
Step 1: Start from index 0
```text
haystack = sadbutsad
needle   = sad
           ^
```
Compare characters:
- s == s ✓
- a == a ✓
- d == d ✓

All characters match!

So, return index 0.

But what if the first position doesn't match?

Let's understand using another example.
```text
haystack = "hello";
needle = "ll";
```
Step 1: Start at index 0
```text
hello
ll
```
h != l, so no match.

Step 2: Start at index 1
```text
hello
 ll
```
e != l, so no match.

Step 3: Start at index 2
```text
hello
  ll
```
Compare:
- l == l ✓
- l == l ✓

All characters match.

Return 2.

### Solution
[Solution](IndexOfFirstOccurence.java)


### How Solution works:

**Step 1: Outer loop – Find possible starting positions**
```java
for (int startingIndex = 0;
     startingIndex <= haystack.length() - needle.length();
     startingIndex++)
```
This loop checks every possible position where needle can start inside haystack.

Example:
```text
haystack = "hello";
needle = "ll";
```
Lengths:
```text
haystack.length() = 5
needle.length() = 2
```
The condition becomes:
```text
startingIndex <= 5 - 2
startingIndex <= 3
```
So, the outer loop checks:
```text
startingIndex = 0
startingIndex = 1
startingIndex = 2
startingIndex = 3
```
Why don't we go beyond index 3?

Because the needle has 2 characters.

If we start at index 4, there is only one character remaining in haystack.

We cannot fit the complete needle there.

That's why we use:
```java
startingIndex <= haystack.length() - needle.length()
```

**Step 2: Assume the characters match**
```java
boolean isMatch = true;
```
We create a boolean variable.

It stores whether all characters of needle match at the current starting position.

Initially, we assume they match.

If all characters match, isMatch remains true.

If even one character is different, we change it to false.

**Step 3: Inner loop – Compare characters**
```java
for (int characterIndex = 0;
     characterIndex < needle.length();
     characterIndex++)
```
This loop compares each character of needle with the corresponding character in haystack.

For example:
```text
haystack = "hello";
needle = "ll";
```
Suppose:
```text
startingIndex = 2;
```
```text

```
Now the inner loop works like this:

| characterIndex | haystack index | haystack character | needle character |
|---:|---:|:---:|:---:|
| 0 | 2 + 0 = 2 | l | l |
| 1 | 2 + 1 = 3 | l | l |

Important: Why do we use startingIndex + characterIndex?

Because we are checking the needle from a particular starting position in the haystack.

For example:
```text
haystack.charAt(startingIndex + characterIndex)
```
If startingIndex = 2 and characterIndex = 1, then:
```text
haystack.charAt(2 + 1)
haystack.charAt(3)
```
This accesses the character at index 3.

**Step 4: Check whether characters are different**
```java
if (haystack.charAt(startingIndex + characterIndex) !=
    needle.charAt(characterIndex))
```
This checks whether the corresponding characters are different.

If they are different:
```text
isMatch = false;
break;
```
What does break do?

The break statement immediately stops the current loop.

Why do we need it?

Suppose we are comparing:
```text
haystack = "hello";
needle = "abc";
```
At the first character:
```text
h != a
```
We already know that the complete needle cannot match at this position.

There is no need to compare the remaining characters.

So, we set isMatch = false and stop the inner loop.

_Important_: break stops only the inner loop here. The outer loop continues with the next starting position.

**Step 5: Check whether the complete needle matches**
```java
if (isMatch) {
    return startingIndex;
}
```
After the inner loop finishes, we check the value of isMatch.

If it is true, all characters matched.

If it is false, at least one character didn't match.

If it is true, return the current starting position.

**Step 6: Return -1 if no match is found**
```java
return -1;
```
If the outer loop finishes without finding a match, it means the needle does not exist in the haystack.

So, we return -1.

### Complete Dry Run
Let's take:
```java
haystack = "hello";
needle = "ll";
```
| Starting index | Comparison | isMatch | Action |
|---:|---|:---:|---|
| 0 | `h != l` | `false` | Move to next position |
| 1 | `e != l` | `false` | Move to next position |
| 2 | `l == l`, `l == l` | `true` | Return `2` |


Final Output: 2

