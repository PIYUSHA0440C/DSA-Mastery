
# 3561. Resulting String After Adjacent Removals

**Difficulty:** Medium

## Problem Statement

Given a string `s` containing lowercase English letters, repeatedly remove the leftmost pair of adjacent characters that are consecutive in the alphabet, in either order.

The alphabet is circular, so `'a'` and `'z'` are also considered consecutive.

Return the resulting string when no more removals are possible.

## Intuition & Approach

A Stack helps simulate the removal process efficiently.

While traversing the string, compare the current character with the top character of the stack.

- If their absolute ASCII difference is `1` or `25`, they are consecutive alphabetically. Remove the top character from the stack.
- Otherwise, push the current character onto the stack.

This automatically handles cascading removals because after removing a pair, the next character is compared with the new top of the stack.

## Strategy

1. Create a `StringBuilder` to use as a stack.
2. Traverse each character of the input string.
3. If the stack is not empty, calculate the absolute difference between its last character and the current character.
4. If the difference is `1` or `25`, remove the last character and skip appending the current character.
5. Otherwise, append the current character.
6. Return the resulting string.

## Complexity Analysis

- **Time Complexity:** O(n) — Each character is processed once, and each character is appended and removed at most once.
- **Space Complexity:** O(n) — The StringBuilder can store up to n characters.

## Java Solution

```java
class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char ch: s.toCharArray()) {
            if (st.length() > 0) {
                int d = Math.abs(st.charAt(st.length() - 1) - ch);

                if (d == 1 || d == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(ch);
        }

        return st.toString();
    }
}
```

## Key Takeaway

A StringBuilder can efficiently simulate a stack. Removing matching adjacent characters during traversal also handles cascading removals without repeatedly modifying the original string.
