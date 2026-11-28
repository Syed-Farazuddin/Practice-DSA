# Good to practice · Hints · Linked List

Open one hint at a time. 10 more minutes after each.

---

## 1 · Remove Nth Node From End of List · [`RemoveNthNodeFromEndOfList.java`](../good_to_practice/RemoveNthNodeFromEndOfList.java)

<details><summary>Hint 1 · Nudge</summary>

In one pass: if one pointer is `n` steps ahead of another, where is the slow one when the fast one reaches the end?
</details>

<details><summary>Hint 2 · Approach</summary>

Right before the node to delete (if you start both at a dummy). **L-3 · fixed gap** + **L-2 · dummy head**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`fast` moves `n` steps from `dummy`; then both move until `fast.next == null`; `slow.next = slow.next.next`. Dummy handles deleting the head.
</details>

---

## 2 · Add Two Numbers · [`AddTwoNumbers.java`](../good_to_practice/AddTwoNumbers.java)

<details><summary>Hint 1 · Nudge</summary>

The digits are stored in reverse, so the head is the ones digit. That's exactly the order you add on paper.
</details>

<details><summary>Hint 2 · Approach</summary>

Walk both lists with a `carry`. **L-8 · digit walk with carry**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`while (a != null || b != null || carry != 0)`: sum = digits (0 if null) + carry; append `sum % 10`; `carry = sum / 10`.
</details>

---

## 3 · Copy List with Random Pointer · [`CopyListWithRandomPointer.java`](../good_to_practice/CopyListWithRandomPointer.java)

<details><summary>Hint 1 · Nudge</summary>

When copying `random`, its target's copy may not exist yet. How can you look up "the copy of node X"?
</details>

<details><summary>Hint 2 · Approach</summary>

`HashMap<original, copy>` in two passes. For `O(1)` space, interleave copies: `A → A' → B → B'`. **L-6 · deep copy**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Interleave: then `a.next.random = a.random == null ? null : a.random.next`; then split the lists, restoring the original.
</details>

---

## 4 · Sort List · [`SortList.java`](../good_to_practice/SortList.java)

<details><summary>Hint 1 · Nudge</summary>

`O(n log n)` on a list without random access. Which sorting algorithm only needs "split" and "merge"?
</details>

<details><summary>Hint 2 · Approach</summary>

Merge sort: middle via slow/fast, cut, sort both, merge (Q2 of today). **L-7**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Middle for splitting: start `fast = head.next` so a 2-node list splits into 1 + 1 (else infinite recursion). Base: 0 or 1 node.
</details>

---

## 5 · LFU Cache · [`LFUCache.java`](../good_to_practice/LFUCache.java)

<details><summary>Hint 1 · Nudge</summary>

LRU Cache, but eviction first looks at the **lowest frequency**, then recency within it. How do you keep a recency list per frequency?
</details>

<details><summary>Hint 2 · Approach</summary>

`key → node` and `freq → doubly linked list` (or `LinkedHashSet`), plus `minFreq`. **L-5**.
</details>

<details><summary>Hint 3 · Almost there</summary>

On access: remove from `freq` list, `freq++`, add to the new list; if the old list was `minFreq` and is now empty, `minFreq++`. New key → `minFreq = 1`. Evict from `minFreq`'s list (oldest). Capacity 0 → ignore puts.
</details>
