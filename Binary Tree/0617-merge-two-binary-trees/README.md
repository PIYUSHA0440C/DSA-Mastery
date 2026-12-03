
# 617. Merge Two Binary Trees (Easy)

## Problem Statement

Given the roots of two binary trees, merge them into a single binary tree.

When two nodes overlap, their values are added together. If only one node exists at a position, that non-null node is used in the merged tree.

Return the root of the merged binary tree.

## Intuition & Approach

The solution uses recursive Depth-First Search (DFS) to traverse both trees simultaneously.

There are three possible cases:

1. If `root1` is `null`, return `root2`.
2. If `root2` is `null`, return `root1`.
3. If both nodes exist, add their values and recursively merge their left and right subtrees.

The solution reuses and modifies the nodes of the first tree instead of creating a completely new tree.

## Strategy

1. Check whether `root1` is `null`. If so, return `root2`.
2. Check whether `root2` is `null`. If so, return `root1`.
3. Add `root2.val` to `root1.val`.
4. Recursively merge the left subtrees.
5. Recursively merge the right subtrees.
6. Return the modified `root1`.

## Complexity Analysis

Let `m` and `n` be the number of nodes in the two trees.

- **Time Complexity:** O(m + n) — Each node is visited at most once.
- **Space Complexity:** O(h) — The recursion stack depends on the maximum traversal depth. In the worst case, O(m + n) for a skewed tree.

## Java Solution

```java
class Solution {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null) return root2;
        if (root2 == null) return root1;

        root1.val += root2.val;

        root1.left = mergeTrees(root1.left, root2.left);
        root1.right = mergeTrees(root1.right, root2.right);

        return root1;
    }
}
```

## Key Takeaway

Recursive DFS simplifies tree merging by handling overlapping and non-overlapping nodes through base cases and combining corresponding subtrees.
