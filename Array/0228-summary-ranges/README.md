
# 228. Summary Ranges

**Difficulty:** Easy

## Problem Statement

Given a sorted array of unique integers, return the smallest list of ranges that covers every element exactly once.

Represent each range as:
- `"a->b"` if the range contains multiple consecutive numbers.
- `"a"` if the range contains only one number.

## Intuition & Approach

Since the array is already sorted and contains unique elements, consecutive numbers can be grouped into continuous ranges.

Start from the first unprocessed element and extend the range as long as the next element is exactly one greater than the current element. Once a consecutive sequence ends, format and add the range to the result.

## Strategy

1. Initialize an empty result list.
2. Handle the empty array by returning the empty list.
3. Use `i` to track the beginning of each unprocessed range.
4. Store the starting value and use `j` to find the end of its consecutive sequence.
5. If the sequence contains only one element, add that number as a string.
6. Otherwise, add the range in `"start->end"` format.
7. Move `i` to the position immediately after the completed range.
8. Return the result.

## Complexity Analysis

- **Time Complexity:** `O(n)` — Each array element is visited once.
- **Space Complexity:** `O(1)` auxiliary space, excluding the output list. The output requires `O(r)` space, where `r` is the number of ranges.

## Java Solution

```java
class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();

        if (nums.length == 0) {
            return result;
        }

        int i = 0;

        while (i < nums.length) {
            int start = nums[i];
            int j = i;

            while (j + 1 < nums.length && nums[j + 1] == nums[j] + 1) {
                j++;
            }

            if (nums[j] == start) {
                result.add(String.valueOf(start));
            } else {
                result.add(start + "->" + nums[j]);
            }

            i = j + 1;
        }

        return result;
    }
}
```

## Key Takeaway

A single traversal with two pointers can group consecutive elements into ranges without requiring additional data structures.
