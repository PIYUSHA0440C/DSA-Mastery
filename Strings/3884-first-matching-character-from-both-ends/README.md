
# 3884. First Matching Character From Both Ends (Easy)

## Problem Statement

Given a string `s`, return the smallest index `i` such that the character at index `i` matches the character at index `n - i - 1`.

If no matching pair exists, return `-1`.

## Intuition & Approach

The solution uses symmetric character comparison.

Starting from the beginning of the string, compare each character with its corresponding character from the end using `s.charAt(i)` and `s.charAt(len - i - 1)`.

Since we need the smallest matching index, iterate from left to right and immediately return the first matching index.

The loop runs up to `len / 2`, including the middle index when the string has an odd length.

If no matching characters are found, return `-1`.

## Strategy

1. Calculate the length of the string.
2. Iterate from index `0` to `len / 2`.
3. Compare `s.charAt(i)` with `s.charAt(len - i - 1)`.
4. Return `i` if both characters match.
5. Return `-1` if no matching index is found.

## Complexity Analysis

- **Time Complexity:** O(n) — At most half of the string is traversed.
- **Space Complexity:** O(1) — Only a constant number of variables are used.

## Java Solution

```java
class Solution {
    public int firstMatchingIndex(String s) {
        int len = s.length();

        for (int i = 0; i <= len / 2; i++) {
            if (s.charAt(i) == s.charAt(len - i - 1)) return i;
        }

        return -1;
    }
}
```

## Key Takeaway

Comparing symmetric positions from both ends allows the first matching index to be found without creating another string or using extra space.
