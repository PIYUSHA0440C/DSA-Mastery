
# 2086. Minimum Number of Food Buckets to Feed the Hamsters

**Difficulty:** Medium

## Problem Statement

Given a string `hamsters`, where `'H'` represents a hamster and `'.'` represents an empty position, place food buckets at empty positions so that every hamster has at least one bucket immediately to its left or right.

Return the minimum number of buckets required, or `-1` if it is impossible to feed all hamsters.

## Intuition & Approach

Use a greedy approach by prioritizing placing a bucket to the right of the current hamster whenever possible.

A bucket placed to the right can potentially feed the next hamster as well.

- If the right position is empty, place a bucket there, increment the answer, and skip the next two positions.
- Otherwise, if the left position is empty, the current hamster can use the bucket already placed for the previous hamster.
- If neither side has an empty position, return `-1`.

This greedy strategy minimizes the number of buckets by sharing a bucket between adjacent hamsters whenever possible.

## Strategy

1. Traverse the string from left to right.
2. For every hamster, first check whether its right position is empty.
3. If yes, place a bucket there, increment the count, and skip the next two positions.
4. Otherwise, check whether its left position is empty.
5. If neither position is empty, return `-1`.
6. Return the total number of buckets.

## Complexity Analysis

- **Time Complexity:** O(n) — Each position is visited at most once.
- **Space Complexity:** O(1) — Only a counter and loop variable are used.

## Java Solution

```java
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;

        for(int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    ++ans;

                    i += 2;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    ++ans;
                } else {
                    return -1;
                }
            }
        }

        return ans;
    }
}
```

## Key Takeaway

Greedy placement works by choosing the right empty position first, allowing one bucket to serve multiple adjacent hamsters whenever possible.
