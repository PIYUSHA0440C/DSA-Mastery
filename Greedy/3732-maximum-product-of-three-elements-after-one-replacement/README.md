
# 3732. Maximum Product of Three Elements After One Replacement

**Difficulty:** Medium

## Problem Statement

Given an integer array `nums`, replace exactly one element with any integer in the range `[-10^5, 10^5]`.

After the replacement, find the maximum possible product of three elements at distinct indices.

Return the maximum achievable product as a `long`.

## Intuition & Approach

To maximize the product, choose the two existing elements with the largest absolute values and replace a third element with either `100000` or `-100000`, depending on the signs of the selected elements.

Since the replacement value can be chosen with either sign, the maximum possible product is:

`Largest Absolute Value × Second Largest Absolute Value × 100000`

Traverse the array once and maintain the two largest absolute values.

Convert each element to `long` before applying `Math.abs()` to handle negative values safely.

## Strategy

1. Initialize two variables to store the largest and second-largest absolute values.
2. Traverse the array and calculate the absolute value of each element.
3. Update the two maximum values whenever a larger absolute value is found.
4. Multiply both maximum values by `100000L`.
5. Return the result as a `long`.

## Complexity Analysis

- **Time Complexity:** O(n) — The array is traversed exactly once.
- **Space Complexity:** O(1) — Only two variables are maintained.

## Java Solution

```java id="m7x2qp"
class Solution {
    public long maxProduct(int[] nums) {
        long max = 0;
        long max2 = 0;

        for (int num: nums) {
            long value = Math.abs((long) num);

            if (value > max) {
                max2 = max;
                max = value;
            } else if (value > max2) {
                max2 = value;
            }
        }

        return max * max2 * 100000L;
    }
}
```

## Key Takeaway

When maximizing a product with one freely replaceable element, tracking the two largest absolute values is sufficient. Choosing the replacement's sign appropriately makes the product positive and maximal.
