# Day 24 · Hints · Linked lists

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Reverse Linked List · [`Q1_ReverseLinkedList.java`](../solve/day24/Q1_ReverseLinkedList.java)

<details><summary>Hint 1 · Nudge</summary>

When you flip `cur.next` to point backwards, you lose the rest of the list. What must you save first?
</details>

<details><summary>Hint 2 · Approach</summary>

Three pointers: `prev`, `cur`, `next`. **L-1 · reversal**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`prev = null; while (cur != null) { next = cur.next; cur.next = prev; prev = cur; cur = next; } return prev;`
</details>

---

## Q2 · Merge Two Sorted Lists · [`Q2_MergeTwoSortedLists.java`](../solve/day24/Q2_MergeTwoSortedLists.java)

<details><summary>Hint 1 · Nudge</summary>

The annoying part is the head: it could come from either list, or a list could be empty. How do you avoid special-casing it?
</details>

<details><summary>Hint 2 · Approach</summary>

A **dummy** node before the result; always append to `tail`. **L-2 · dummy head + merge**.
</details>

<details><summary>Hint 3 · Almost there</summary>

While both non-null, attach the smaller and advance. Then `tail.next = (a != null) ? a : b`. Return `dummy.next`.
</details>

---

## Q3 · Linked List Cycle II · [`Q3_LinkedListCycleII.java`](../solve/day24/Q3_LinkedListCycleII.java)

<details><summary>Hint 1 · Nudge</summary>

With a `HashSet` it's easy. For `O(1)` space: a slow and a fast pointer will meet inside a cycle. Where exactly, relative to the cycle's start?
</details>

<details><summary>Hint 2 · Approach</summary>

Floyd: after they meet, the distance from head to the cycle start equals the distance from the meeting point to the cycle start (mod the cycle). **L-3 · slow / fast**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Meet → `p = head`; move `p` and `slow` one step at a time; where they meet is the start. No meeting (fast hits null) → `null`.
</details>

---

## Q4 · Reorder List · [`Q4_ReorderList.java`](../solve/day24/Q4_ReorderList.java)

<details><summary>Hint 1 · Nudge</summary>

`L0 → Ln → L1 → Ln-1 ...` takes from the front and the back alternately. Walking backwards is impossible... unless the back half were reversed.
</details>

<details><summary>Hint 2 · Approach</summary>

Three tools in a row: find the middle (slow/fast), reverse the second half, merge alternately. **L-4 · combine tools**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Cut the list at the middle (`slow.next = null`) or you'll build a cycle. Merge: `a.next = b; b.next = aNext;` and advance.
</details>

---

## Q5 · LRU Cache · [`Q5_LRUCache.java`](../solve/day24/Q5_LRUCache.java)

<details><summary>Hint 1 · Nudge</summary>

You need `O(1)` lookup by key **and** `O(1)` "move to most recent" and "remove least recent". One structure can't do both. Which two?
</details>

<details><summary>Hint 2 · Approach</summary>

`HashMap<key, Node>` + a doubly linked list ordered by recency. **L-5 · HashMap + DLL design**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Sentinel `head` and `tail` nodes. Helpers `remove(node)` and `addFront(node)`. `get`: move to front. `put`: update or insert at front; over capacity → remove `tail.prev` and its map entry.
</details>

---

## Q6 · Reverse Nodes in k-Group · [`Q6_ReverseNodesInKGroup.java`](../solve/day24/Q6_ReverseNodesInKGroup.java)

<details><summary>Hint 1 · Nudge</summary>

You can reverse a whole list. Now reverse only the next `k` nodes, then reconnect. Which two nodes need to be linked after each group?
</details>

<details><summary>Hint 2 · Approach</summary>

The previous group's tail → this group's new head; this group's new tail (old first node) → the next group. **L-4** with a dummy head.
</details>

<details><summary>Hint 3 · Almost there</summary>

`groupPrev = dummy`. Loop: find the `k`th node from `groupPrev` (missing → stop). Reverse between, using `kth.next` as the stop. Then `first = groupPrev.next; groupPrev.next = kth; groupPrev = first;`.
</details>
