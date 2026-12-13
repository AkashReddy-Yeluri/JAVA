We are given an array of strings.

Our task is to find the longest common prefix among all the strings.

First, let's understand what a prefix means.

A prefix is a sequence of characters that appears at the beginning of a string.

For example, consider the word "flower":
- "f" is a prefix.
- "fl" is a prefix.
- "flo" is a prefix.
- "flow" is a prefix.
- "flower" is also a prefix.

But "low" is NOT a prefix because it doesn't start from the beginning.

Example 1
Input:
```java
strs = ["flower", "flow", "flight"]
```
Let's compare the strings:
- flower
- flow
- flight

Look at their characters:

| Position | flower | flow | flight | Common? |
|---:|:---:|:---:|:---:|:---:|
| 0 | f | f | f | Yes |
| 1 | l | l | l | Yes |
| 2 | o | o | i | No |

The first character f is common.

The second character l is also common.

But the third character is different.

Therefore, we stop comparing.

Output: "fl"

Example 2
Input:
```java
strs = ["dog", "racecar", "car"]
```
Compare the first characters:

d

r

c

They are different.

So, there is no common prefix.

Output: ""

###  Approach: Vertical Scanning
We will use an approach called Vertical Scanning.

Don't worry about the name. The logic is very simple.

Instead of comparing complete strings one by one, we compare characters at the same index across all strings.

Example: `["flower", "flow", "flight"]`

We compare:

Step 1: Compare index 0
```text
flower
flow
flight
 ^
```
All three characters are f.

So, we move to the next index.

Step 2: Compare index 1
```text
flower
flow
flight
  ^
```
All three characters are l.

So, we move to the next index.

Step 3: Compare index 2
```text
flower
flow
flight
   ^
```
The characters are:

flower → o

flow → o

flight → i

They are not equal.

Therefore, we stop and return "fl".

### Main logic
Start comparing characters from index 0.

Take the character from the first string.

Compare it with the character at the same index in every other string.

If any character is different, stop.

If all characters match, move to the next index.

Return the common prefix.

### Solution:
[Solution](LongestCommonPrefix.java)

### How Solution works:

**Step 1: Take the first string as a reference**
```java
for (int i = 0; i < strs[0].length(); i++)
```
Here:

strs[0] represents the first string.

strs[0].length() gives the length of the first string.

i represents the index of the character we are currently checking.

For example: `strs[0] = "flower";`

The loop checks:
```text
i = 0 → f
i = 1 → l
i = 2 → o
i = 3 → w
i = 4 → e
i = 5 → r
```
We use the first string as a reference because every character in the common prefix must also exist in the first string.

**Step 2: Store the current character**
```java
char ch = strs[0].charAt(i);
```
The charAt(i) method returns the character at a particular index.

**Step 3: Compare with the remaining strings**
```java
for (int j = 1; j < strs.length; j++)
```
This is our inner loop.

It checks the same character position in all the remaining strings.

Why does j start from 1?

Because strs[0] is already our reference string. We only need to compare it with the other strings.

Example: `strs = ["flower", "flow", "flight"];`

The inner loop checks:
```text
j = 1 → flow
j = 2 → flight
```

**Step 4: Check for mismatches**
```java
if (i >= strs[j].length() || strs[j].charAt(i) != ch)
```
There are two conditions here.

Condition 1:
```java
i >= strs[j].length()
```
This checks whether the current string has ended.

For example: `strs = ["flower", "flow"];`

When i = 4:

"flower" has a character at index 4.

"flow" has no character at index 4.

We must stop because the second string is shorter.

This condition also prevents an IndexOutOfBoundsException.

Condition 2:
```java
strs[j].charAt(i) != ch
```
This checks whether the current character is different from the character in the first string.

For example: `strs = ["flower", "flight"];`

When i = 2:
```text
flower → o
flight → i
```
Since o != i, the condition becomes true.

Therefore, we stop comparing.

Why do we use ||?

The || operator means OR.

If either condition is true, we execute the if block.

**Step 5: Return the common prefix**
```java
return strs[0].substring(0, i);
```
The substring() method extracts a part of a string.

Syntax: `string.substring(startIndex, endIndex);`

Important: The ending index is excluded.

For example:
```java
String str = "flower";

System.out.println(str.substring(0, 2)); //fl
```
So, when a mismatch occurs at index 2, we return all characters before index 2.

That gives us "fl".

**Step 6: Return the first string if everything matches**
```java
return strs[0];
```
What if the loop finishes without finding any mismatch?

It means the entire first string is a common prefix.

Example: `strs = ["flow", "flower", "flowing"];`

The complete first string "flow" matches the beginning of every other string.

So, we return: `flow`
