
# 3983. Subsequence After One Replacement

**Difficulty:** Medium

## Problem Statement

Given two strings `s` and `t`, you can replace at most one character in `s` with any lowercase English letter.

Determine whether it is possible to make `s` a subsequence of `t` after performing at most one replacement.

## Intuition & Approach

Use two counters to track two different matching states while traversing `t`.

- `a`: Number of characters matched in order without using any replacement.
- `b`: Number of characters matched in order when one replacement is allowed and used.

For every character in `t`:

1. Update `b` by considering two possibilities:
   - Use the current character as the one replacement for the next unmatched character in `s`, giving `a + 1`.
   - Match the current character directly with the next unmatched character represented by `b`.
2. Update `a` if the current character matches the next unmatched character in `s`.

The maximum operation keeps the best progress possible in the replacement-used state.

If `b` reaches the length of `s`, a valid subsequence can be formed.

## Strategy

1. Initialize two counters, `a` and `b`, to zero.
2. If `s` is longer than `t`, return `false`.
3. Traverse `t` from left to right.
4. Update `b` using either a replacement or an exact character match.
5. Update `a` whenever the current character matches the next character in `s`.
6. Return whether `b` has reached the length of `s`.

## Complexity Analysis

Let `n` be the length of `s` and `m` be the length of `t`.

- **Time Complexity:** O(m) — Each character of `t` is processed exactly once.
- **Space Complexity:** O(1) — Only two counters and a few variables are used.

## Java Solution

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int a = 0;
        int b = 0;

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);

            b = Math.max(a + 1, b < n && ch == s.charAt(b) ? b + 1 : b);

            if (a < n && ch == s.charAt(a)) a++;
        }

        return b >= n;
    }
}
```

## Key Takeaway

Two matching states can track subsequence progress with and without using a replacement, allowing the problem to be solved in one traversal with constant extra space.
