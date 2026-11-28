
# 1004. Max Consecutive Ones III (Medium)

## Problem Statement

Given a binary array `nums` and an integer `k`, find the maximum length of a contiguous subarray containing only `1`s after flipping at most `k` zeroes to ones.

## Intuition & Approach

The problem can be solved using a variable-size sliding window.

Maintain a window using two pointers:
- `left` represents the starting index.
- `right` represents the ending index.
- `zeroCount` tracks the number of zeroes inside the current window.

Expand the window by moving `right`. Whenever a zero is encountered, increment `zeroCount`.

If the number of zeroes exceeds `k`, shrink the window from the left until the window contains at most `k` zeroes again.

For every valid window, update `maxLength` using its current length.

## Strategy

1. Initialize `left`, `maxLength`, and `zeroCount` to `0`.
2. Expand the window by iterating `right` through the array.
3. Increment `zeroCount` whenever the current element is `0`.
4. If `zeroCount > k`, move `left` forward and decrease `zeroCount` whenever a zero leaves the window.
5. Update the maximum window length.
6. Return `maxLength`.

## Complexity Analysis

- **Time Complexity:** O(n) — Both pointers traverse the array at most once, resulting in linear time.
- **Space Complexity:** O(1) — Only a constant number of variables are used.

## Java Solution

```java
class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, maxLength = 0, zeroCount = 0;

        for (int right = 0; right < nums.length; ++right) {
            if (nums[right] == 0) zeroCount++;

            while (zeroCount > k) {
                if (nums[left] == 0) zeroCount--;
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
```

## Key Takeaway

A variable-size sliding window is effective when a contiguous subarray must satisfy a constraint. Here, maintaining at most `k` zeroes allows the longest valid window to be found in O(n) time.
