
# 2256. Minimum Average Difference

**Difficulty:** Medium

## Problem Statement

Given an integer array `nums`, calculate the average difference for every index.

The average difference is the absolute difference between:
- The integer average of elements from index `0` to `i`.
- The integer average of elements from index `i + 1` to `n - 1`.

If the right subarray is empty, its average is considered `0`.

Return the index with the minimum average difference. If multiple indices have the same minimum difference, return the smallest index.

## Intuition & Approach

Use prefix and suffix sums to calculate both averages efficiently.

First, calculate the total sum of the array as `rightSum`. Then traverse the array while maintaining `leftSum` and updating `rightSum` by subtracting the current element.

At each index:
- Calculate the left average using `leftSum / (i + 1)`.
- Calculate the right average using the remaining sum and remaining element count.
- Find the absolute difference between both averages.
- Update the minimum difference and its index whenever a smaller difference is found.

Use `long` for sums and differences to avoid integer overflow.

## Strategy

1. Calculate the total sum of the array.
2. Initialize `leftSum` to `0` and `rightSum` to the total sum.
3. Traverse each index and update both sums.
4. Calculate the left and right integer averages.
5. Calculate their absolute difference.
6. Update the minimum difference and corresponding index.
7. Return the index with the minimum average difference.

## Complexity Analysis

- **Time Complexity:** O(n) — One traversal calculates the total sum, and another evaluates every index.
- **Space Complexity:** O(1) — Only a constant number of variables are used.

## Java Solution

```java
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long rightSum = 0;
        for (int x : nums) {
            rightSum += x;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;

        for (int i = 0; i < n; ++i) {
            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - 1 - i);
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}
```

## Key Takeaway

Maintaining running prefix and suffix sums avoids recalculating subarray sums at every index, reducing the solution to linear time and constant extra space.
