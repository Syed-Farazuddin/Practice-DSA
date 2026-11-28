# Approaches · Linked List

Deep explanations: [`08.Linked-List/study/01-linked-list-patterns.md`](../08.Linked-List/study/01-linked-list-patterns.md).

---

## L-1 · Reversal

```java
ListNode prev = null, cur = head;
while (cur != null) { ListNode next = cur.next; cur.next = prev; prev = cur; cur = next; }
return prev;
```

**Used in:** [Reverse Linked List](../08.Linked-List/solve/day24/Q1_ReverseLinkedList.java) · [Reorder List](../08.Linked-List/solve/day24/Q4_ReorderList.java) · [Reverse Nodes in k-Group](../08.Linked-List/solve/day24/Q6_ReverseNodesInKGroup.java)
**Study:** "Tool 3 · Reversal"

---

## L-2 · Dummy head (+ merge)

**Spot it:** the head might change or be deleted; building a new list.

**Idea:** `ListNode dummy = new ListNode(0), tail = dummy;` always append to `tail`, return `dummy.next`.

**Used in:** [Merge Two Sorted Lists](../08.Linked-List/solve/day24/Q2_MergeTwoSortedLists.java) · [Remove Nth Node From End](../08.Linked-List/good_to_practice/RemoveNthNodeFromEndOfList.java) · [Add Two Numbers](../08.Linked-List/good_to_practice/AddTwoNumbers.java)
**Study:** "Tool 1 · Dummy head", "Tool 4 · Merge two sorted lists"

---

## L-3 · Slow & fast pointers

**Spot it:** cycle detection/start, middle node, nth from the end, palindrome list.

**Idea:** fast moves 2 (or starts `n` ahead). Floyd: after meeting, reset one to head; they meet at the cycle start.

**Used in:** [Linked List Cycle II](../08.Linked-List/solve/day24/Q3_LinkedListCycleII.java) · [Reorder List](../08.Linked-List/solve/day24/Q4_ReorderList.java) · [Remove Nth Node From End](../08.Linked-List/good_to_practice/RemoveNthNodeFromEndOfList.java) · [Sort List](../08.Linked-List/good_to_practice/SortList.java)
**Study:** "Tool 2 · Slow and fast pointers"

---

## L-4 · Combine the tools

**Spot it:** a rearrangement that needs the middle, a reversed part and a merge; reversing in chunks.

**Idea:** write `middle`, `reverse`, `merge` as helpers and chain them. Cut lists explicitly to avoid cycles.

**Used in:** [Reorder List](../08.Linked-List/solve/day24/Q4_ReorderList.java) · [Reverse Nodes in k-Group](../08.Linked-List/solve/day24/Q6_ReverseNodesInKGroup.java)
**Study:** "Combining the tools"

---

## L-5 · HashMap + doubly linked list (cache design)

**Spot it:** `O(1)` get/put with eviction by recency (LRU) or frequency (LFU).

**Idea:** map key → node; DLL with sentinels keeps order; LFU adds `freq → DLL` and `minFreq`.

**Used in:** [LRU Cache](../08.Linked-List/solve/day24/Q5_LRUCache.java) · [LFU Cache](../08.Linked-List/good_to_practice/LFUCache.java)
**Study:** "LRU Cache (the most asked design question)"

---

## L-6 · Deep copy with extra pointers

**Spot it:** clone a list (or graph) whose nodes point to arbitrary other nodes.

**Idea:** map original → copy (two passes), or interleave copies for `O(1)` space.

**Used in:** [Copy List with Random Pointer](../08.Linked-List/good_to_practice/CopyListWithRandomPointer.java) · [Clone Graph](../02.Graphs/good_to_practice/CloneGraph.java)
**Study:** "Deep copy with random pointers"

---

## L-7 · Merge sort on a list

**Spot it:** sort a linked list in `O(n log n)`.

**Idea:** split at the middle (L-3), sort halves, merge (L-2).

**Used in:** [Sort List](../08.Linked-List/good_to_practice/SortList.java)
**Study:** "Combining the tools"

---

## L-8 · Digit walk with carry

**Spot it:** numbers stored as lists of digits.

**Idea:** loop while either list or the carry remains.

**Used in:** [Add Two Numbers](../08.Linked-List/good_to_practice/AddTwoNumbers.java)
**Study:** "Tool 1 · Dummy head"
