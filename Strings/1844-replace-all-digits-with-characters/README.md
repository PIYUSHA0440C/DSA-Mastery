
# 1844. Replace All Digits with Characters

**Difficulty:** Easy

## Problem Statement

Given a string `s` containing lowercase English letters at even indices and digits at odd indices, replace every digit with the character obtained by shifting the previous character forward by that digit's value.

Return the modified string.

## Intuition & Approach

Use a character array to modify the string efficiently.

Since Java strings are immutable, convert the input string into a character array.

Traverse the array at odd indices:
- Read the previous character.
- Convert the current digit character into its integer value by subtracting `'0'`.
- Add that value to the previous character's ASCII value.
- Cast the result back to `char` and replace the digit.

Finally, convert the modified character array back into a string.

## Strategy

1. Convert the input string into a character array.
2. Traverse the array starting from index `1`, incrementing the index by `2`.
3. For each odd index, call the `shift()` method.
4. Calculate the shifted character using character arithmetic.
5. Replace the digit in the array.
6. Return the resulting string.

## Complexity Analysis

- **Time Complexity:** O(n) — The string is traversed once, processing only odd indices.
- **Space Complexity:** O(n) — The character array stores a copy of the input string.

## Java Solution

```java id="q7m2vx"
class Solution {
    public String replaceDigits(String s) {
        char[] ans = s.toCharArray();

        int len = s.length();
        for (int i = 1; i < len; i += 2) {
            ans[i] = shift(ans[i - 1], ans[i]);
        }

        return new String(ans);
    }

    private char shift(char ch, char digit) {
        int count = digit - '0';

        return (char) (ch + count);
    }
}
```

## Key Takeaway

Character arithmetic simplifies alphabet shifting. Subtracting `'0'` converts a digit character into its numeric value, which can then be added directly to the previous character.
