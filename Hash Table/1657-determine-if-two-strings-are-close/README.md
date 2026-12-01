
# 1657. Determine if Two Strings Are Close (Medium)

## Problem Statement

Given two strings, `word1` and `word2`, determine whether they are close.

Two strings are considered close if one can be transformed into the other using:
1. Swapping any two existing characters.
2. Transforming all occurrences of one existing character into another existing character, and vice versa.

Return `true` if the strings are close; otherwise, return `false`.

## Intuition & Approach

The solution uses character frequency counting to verify the two necessary conditions for close strings.

Since swapping characters allows any rearrangement, the order of characters does not matter. Also, the second operation allows frequencies to be reassigned among existing characters.

Therefore, two strings are close if:

1. Both strings contain exactly the same set of distinct characters.
2. Both strings have the same collection of character frequencies, regardless of which character has each frequency.

First, create two frequency arrays of size 26 to count the occurrences of each lowercase English letter.

Next, compare the arrays to ensure that a character is either present in both strings or absent from both.

Then, sort both frequency arrays and compare their elements. If the sorted arrays match, both strings have the same frequency distribution.

## Strategy

1. Initialize two frequency arrays of size 26.
2. Count the frequency of every character in `word1` and `word2`.
3. Check that both strings contain exactly the same distinct characters.
4. Sort both frequency arrays.
5. Compare the sorted arrays element by element.
6. Return `true` if all conditions match; otherwise, return `false`.

## Complexity Analysis

- **Time Complexity:** O(n) — Frequency counting takes O(n), and sorting two fixed-size arrays of 26 elements takes constant time.
- **Space Complexity:** O(1) — Two fixed-size frequency arrays are used.

## Java Solution

```java
class Solution {
    public boolean closeStrings(String word1, String word2) {
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (char ch: word1.toCharArray()) freq1[ch - 'a']++;

        for (char ch: word2.toCharArray()) freq2[ch - 'a']++;

        for (int i = 0; i < 26; i++) {
            if ((freq1[i] == 0 && freq2[i] != 0) || (freq1[i] != 0 && freq2[i] == 0)) return false;
        }

        Arrays.sort(freq1);
        Arrays.sort(freq2);

        for (int i = 0; i < 26; i++) {
            if (freq1[i] != freq2[i]) return false;
        }

        return true;
    }
}
```

## Key Takeaway

When character rearrangement and frequency reassignment are allowed, the original character order and individual character frequencies do not matter. Only the set of distinct characters and the overall frequency distribution must match.
