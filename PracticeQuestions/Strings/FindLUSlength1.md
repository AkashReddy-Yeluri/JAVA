We are given two strings:
- a
- b

We need to find the length of the longest uncommon subsequence between these two strings.

An uncommon subsequence is a subsequence that belongs to exactly one of the two strings.

In simple words:
- It must be a subsequence of a but NOT of b.
- OR it must be a subsequence of b but NOT of a.

We need to return the length of the longest such subsequence.

Example 1
Input:
```java
a = "aba";
b = "cdc";
```
Let's look at both strings.

Can "aba" be found as a subsequence of a?

Yes, because it is the complete string itself.

Can "aba" be found as a subsequence of b?

No.

Therefore, "aba" is an uncommon subsequence.

Its length is 3.
```text
O/p: 3
```

Example 2
Input:
```text
a = "aaa";
b = "bbb";
```
The complete string "aaa" is a subsequence of a, but not of b.

Similarly, "bbb" is a subsequence of b, but not of a.

Both have length 3.

Output:3

Example 3
Input:
```java
a = "aaa";
b = "aaa";
```
Both strings are identical.

Every subsequence of a is also a subsequence of b.

Every subsequence of b is also a subsequence of a.

Therefore, there is no uncommon subsequence.

Output: -1

### Approach

Here comes the most important part of this problem.

We don't actually need complicated loops or Dynamic Programming.

We only need to compare the two strings.

There are just two possible situations.

Case 1: Both strings are identical

Case 2: Both strings are different

Now comes the important observation:

The entire string itself is always a subsequence of itself.

So, if a and b are different:
- If a is longer, the entire a is an uncommon subsequence.
- If b is longer, the entire b is an uncommon subsequence.
- If both have equal length, either complete string is an uncommon subsequence.

Therefore, the answer is simply the length of the longer string.

Our logic becomes:
```text
If a and b are equal:
    Return -1

Otherwise:
    Return the maximum length of a and b
```

### Solution
[Solution](FindLUSlength1.java)

### Explanation of the code

**Step 1: Compare both strings**
```java
if (a.equals(b))
```
Here, we check whether both strings contain exactly the same characters in the same order.

We use .equals() to compare the actual contents of two strings.

For example:
```java
String a = "aaa";
String b = "aaa";

System.out.println(a.equals(b)); //true
```

```java
String a = "aba";
String b = "abb";

System.out.println(a.equals(b)); //false
```
Remember we learned that:

== compares object references for strings.

.equals() compares string contents.

So we should use .equals() here.

**Step 2: Return -1 if both strings are identical**
```java
if (a.equals(b)) {
    return -1;
}
```
Why do we return -1?

Because if both strings are identical, every subsequence of one string is also a subsequence of the other.

Therefore, no uncommon subsequence exists.

**Step 3: Find the maximum length**
```java
return Math.max(a.length(), b.length());
```
Let's understand this line.
- a.length() gives the length of string a.
- b.length() gives the length of string b.
- Math.max() returns the larger of two numbers.

Example:
```text
a = "abcdef";
b = "xyz";
```
Their lengths:
```text
a.length() = 6;
b.length() = 3;
```
So:
```text
Math.max(6, 3);
```
O/p:
```text
6
```
Why is this correct?

Because the entire longer string is a subsequence of itself, but cannot be a subsequence of the shorter string if their lengths differ.

If both lengths are equal but strings are different, neither complete string can be a subsequence of the other. Otherwise, two equal-length strings with one being a subsequence of the other would have to be identical.

