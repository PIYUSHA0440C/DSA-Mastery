
# 2295. Replace Elements in an Array

**Difficulty:** Medium

## Problem Statement

Given an array of distinct positive integers and a list of replacement operations, replace each occurrence of `operations[i][0]` with `operations[i][1]`.

Each operation is guaranteed to replace an existing value with a value that does not currently exist in the array.

Return the array after applying all operations in order.

## Intuition & Approach

Use a HashMap to maintain the relationship between each array value and its index.

Initially, store every number and its index in the map.

For each replacement operation:
- Retrieve the index of the old value from the map.
- Update the array at that index with the new value.
- Remove the old value from the map.
- Store the new value with the same index.

This avoids searching the array for each replacement operation.

## Strategy

1. Create a HashMap to store each number and its corresponding array index.
2. Traverse the array and populate the map.
3. Process each operation in the given order.
4. Retrieve the index of the value being replaced.
5. Update the array at that index.
6. Remove the old mapping and insert the new mapping.
7. Return the modified array.

## Complexity Analysis

Let `n` be the array length and `m` be the number of operations.

- **Time Complexity:** O(n + m) expected — Building the map takes O(n), and each operation requires expected O(1) map operations.
- **Space Complexity:** O(n) — The HashMap stores one entry for each array element.

## Java Solution

```java id="x8p2ka"
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        int n = nums.length;
        int m = operations.length;

        for (int i = 0; i < n; i++) {
            indexMap.put(nums[i], i);
        }

        for (int[] operation: operations) {
            int oldVal = operation[0];
            int newVal = operation[1];

            int index = indexMap.get(oldVal);
            nums[index] = newVal;

            indexMap.remove(oldVal);
            indexMap.put(newVal, index);
        }

        return nums;
    }
}
```

## Key Takeaway

Maintaining value-to-index mappings in a HashMap makes repeated array replacements efficient without searching for elements each time.
