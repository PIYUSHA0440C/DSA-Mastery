
# 1493. Longest Subarray of 1's After Deleting One Element (Medium)

## Problem Statement

Given a binary array `nums`, delete exactly one element and return the length of the longest non-empty contiguous subarray containing only `1`s in the resulting array.

If no such subarray exists, return `0`.

## Intuition & Approach

The problem can be solved using a variable-size sliding window.

Maintain a window containing at most one zero. This zero represents the element that can be deleted to form a consecutive sequence of ones.

Use two pointers:
- `start` represents the beginning of the window.
- `i` represents the end of the window.
- `zeroCount` tracks the number of zeroes in the current window.

Expand the window by moving `i`. If the window contains more than one zero, shrink it from the left until only one zero remains.

Update the maximum length using `i - start` instead of `i - start + 1`, because exactly one element must be deleted from the window.

## Strategy

1. Initialize `zeroCount`, `longestWindow`, and `start` to `0`.
2. Iterate through the array using `i`.
3. Increase `zeroCount` whenever the current element is `0`.
4. If `zeroCount` exceeds `1`, move `start` forward until the window contains at most one zero.
5. Update `longestWindow` using `i - start` to account for the mandatory deletion.
6. Return `longestWindow`.

## Complexity Analysis

- **Time Complexity:** O(n) — Each element is visited at most twice by the two pointers.
- **Space Complexity:** O(1) — Only a constant number of variables are used.

## Java Solution

```java
class Solution {
    public int longestSubarray(int[] nums) {
        int zeroCount = 0;
        int longestWindow = 0;

        int start = 0;

        for (int i = 0; i < nums.length; i++) {
            zeroCount += nums[i] == 0 ? 1 : 0;

            while (zeroCount > 1) {
                zeroCount -= nums[start] == 0 ? 1 : 0;
                start++;
            }

            longestWindow = Math.max(longestWindow, i - start);
        }

        return longestWindow;
    }
}
```

## Key Takeaway

When a problem requires deleting exactly one element, the sliding window can allow that element to remain inside the window while subtracting one from its length.
