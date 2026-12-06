
# 147. Insertion Sort List

**Difficulty:** Medium

## Problem Statement

Given the head of a singly linked list, sort the list using the insertion sort algorithm and return the head of the sorted list.

## Intuition & Approach

Use a separate sorted list and insert each node from the original list into its correct position.

A dummy node acts as the starting point of the sorted list, making insertion at the beginning easier.

For every node:
- Start searching from the dummy node.
- Move forward while the next node's value is less than or equal to the current node's value.
- Save the next node from the original list.
- Insert the current node at the correct position in the sorted list.
- Continue with the saved next node.

This sorts the list by rearranging links without creating new nodes for the elements.

## Strategy

1. Create a dummy node to represent the sorted list.
2. Traverse the original list using `curr`.
3. Find the insertion position by moving `prev` through the sorted list.
4. Save `curr.next` before changing any links.
5. Insert `curr` between `prev` and `prev.next`.
6. Move to the saved next node.
7. Return `dummy.next`.

## Complexity Analysis

- **Time Complexity:** O(n²) — Each node may require traversing the already sorted portion to find its insertion position.
- **Space Complexity:** O(1) — Sorting is performed by rearranging existing node links.

## Java Solution

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode();
        ListNode curr = head;

        while (curr != null) {
            ListNode prev = dummy;

            while (prev.next != null && prev.next.val <= curr.val) {
                prev = prev.next;
            }

            ListNode next = curr.next;
            curr.next = prev.next;
            prev.next = curr;

            curr = next;
        }

        return dummy.next;
    }
}
```

## Key Takeaway

Insertion sort can be implemented on a linked list by rearranging node pointers. A dummy node simplifies insertion at the beginning of the sorted list.
