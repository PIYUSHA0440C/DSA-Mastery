
# 2542. Maximum Subsequence Score

**Difficulty:** Medium

## Problem Statement

Given two integer arrays, `nums1` and `nums2`, of equal length, select exactly `k` indices.

The score of the selection is calculated as:

`(Sum of selected nums1 elements) * (Minimum of selected nums2 elements)`

Return the maximum possible score.

## Intuition & Approach

The key observation is that the minimum selected value from `nums2` determines the score multiplier.

To maximize the score, sort the paired elements in descending order of their `nums2` values. While processing the pairs, the current `nums2` value is the minimum among all processed elements.

For each position, we need the maximum possible sum of exactly `k` corresponding `nums1` values. A min-heap helps maintain the `k` largest `nums1` values seen so far.

## Strategy

1. Create pairs of corresponding elements from `nums1` and `nums2`.
2. Sort the pairs in descending order of their `nums2` values.
3. Traverse the sorted pairs while maintaining a min-heap of selected `nums1` values.
4. Maintain their running sum.
5. If the heap size exceeds `k`, remove the smallest element to retain the `k` largest values.
6. Whenever the heap contains exactly `k` elements, calculate `sum * current nums2 value` and update the maximum score.
7. Return the maximum score.

## Complexity Analysis

- **Time Complexity:** `O(n log n)` — Sorting takes `O(n log n)`, and each heap operation takes `O(log k)`.
- **Space Complexity:** `O(n)` — The paired array requires `O(n)` space, while the heap requires at most `O(k)` space.

## Java Solution

\```java
class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int[][] pairs = new int[n][2];

        for (int i = 0; i < n; i++) {
            pairs[i][0] = nums1[i];
            pairs[i][1] = nums2[i];
        }

        Arrays.sort(pairs, (a, b) -> b[1] - a[1]);

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        long sum = 0L;
        long maxScore = 0L;

        for (int i = 0; i < n; i++) {
            minHeap.offer(pairs[i][0]);
            sum += pairs[i][0];

            if (minHeap.size() > k) {
                sum -= minHeap.poll();
            }

            if (minHeap.size() == k) {
                maxScore = Math.max(maxScore, sum * pairs[i][1]);
            }
        }

        return maxScore;
    }
}
\```

## Key Takeaway

Sorting by the potential minimum and using a min-heap to maintain the largest `k` values is an effective greedy strategy for maximizing a sum multiplied by a minimum.
