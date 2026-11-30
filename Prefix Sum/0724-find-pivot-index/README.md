
# 724. Find Pivot Index (Easy)

## Problem Statement

Given an integer array `nums`, find the leftmost pivot index where the sum of all elements strictly to its left equals the sum of all elements strictly to its right.

Return the pivot index if one exists; otherwise, return `-1`.

## Intuition & Approach

The solution uses the total array sum and a running left sum to calculate both sides efficiently.

Instead of calculating the left and right sums separately for every index, calculate the total sum once.

For each index:
- `leftSum` stores the sum of elements before the current index.
- `rightSum` is calculated as `totalSum - leftSum - nums[i]`.

If both sums are equal, the current index is the pivot index. Since the array is traversed from left to right, the first matching index is automatically the leftmost pivot.

If no index satisfies the condition, return `-1`.

## Strategy

1. Calculate the total sum of all array elements.
2. Initialize `leftSum` to `0`.
3. Traverse the array from left to right.
4. Calculate the right sum by subtracting the left sum and current element from the total sum.
5. If `leftSum` equals `rightSum`, return the current index.
6. Otherwise, add the current element to `leftSum`.
7. Return `-1` if no pivot index is found.

## Complexity Analysis

- **Time Complexity:** O(n) — Two linear traversals are performed: one to calculate the total sum and another to find the pivot index.
- **Space Complexity:** O(1) — Only a constant number of variables are used.

## Java Solution

```java
class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for (int num: nums) totalSum += num;

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum) return i;

            leftSum += nums[i];
        }

        return -1;
    }
}
```

## Key Takeaway

The total sum allows the right-side sum to be calculated in constant time at each index, avoiding repeated summation and achieving O(n) time complexity.
