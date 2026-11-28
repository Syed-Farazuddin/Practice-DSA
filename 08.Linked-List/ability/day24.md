# Day 24 · Ability · Linked lists

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Reverse Linked List | L-1 · reversal | start |
| Q2 | Merge Two Sorted Lists | L-2 · dummy head + merge | 🔀 build a new chain |
| Q3 | Linked List Cycle II | L-3 · slow / fast (Floyd) | 🔀 two speeds |
| Q4 | Reorder List | L-4 · middle + reverse + merge | ➕ Q1 + Q2 + Q3's tools combined |
| Q5 | LRU Cache | L-5 · HashMap + doubly linked list | 🔀 design question |
| Q6 | Reverse Nodes in k-Group | L-4 · reversal in chunks + reconnect | ➕ (of Q1) with careful wiring |

Q1-Q3 are three separate **tools**. Q4 and Q6 combine them. Q5 is a design problem.

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** a **dummy** node so the head isn't a special case.
- **Learn:** [`study/01-linked-list-patterns.md`](../study/01-linked-list-patterns.md) · "Tool 1 · Dummy head" + "Tool 4 · Merge two sorted lists".
- **Bridge drill:** write the merge without a dummy, then with. Count the if-statements you saved.
- **Retry with:** "`tail.next = smaller; tail = tail.next;`"

## Solved Q2 → unlock Q3 🔀

- **What's new:** slow/fast pointers and the Floyd "reset to head" trick.
- **Learn:** same file · "Tool 2 · Slow and fast pointers".
- **Bridge drill:** first solve "is there a cycle?" (LeetCode 141). Then draw a list with tail length 2 and cycle length 4; walk both pointers until they meet.
- **Retry with:** "After meeting, one pointer from head, one from the meeting point, both speed 1."

## Solved Q3 → unlock Q4

- **What's new:** nothing new, three tools in sequence, plus cutting the list in the middle.
- **Learn:** same file · "Combining the tools".
- **Bridge drill:** write the three helpers separately: `middle(head)`, `reverse(head)`, `mergeAlternate(a, b)`.
- **Retry with:** "Split, reverse the back half, zip."

## Solved Q4 → unlock Q5 🔀

- **What's new:** combining a **HashMap** (find a node fast) with a **doubly linked list** (move / remove a node fast).
- **Learn:** same file · "LRU Cache (the most asked design question)".
- **Bridge drill:** code just `remove(node)` and `addFront(node)` with sentinel `head`/`tail`. Test them alone.
- **Retry with:** "Map to nodes; most recent right after `head`; evict `tail.prev`."

## Solved Q5 → unlock Q6

- **What's new:** reversing a **bounded** segment and stitching it back between two groups.
- **Learn:** same file · "Tool 3 · Reversal" + "Combining the tools".
- **Bridge drill:** solve Reverse Linked List II (reverse positions `left..right`) on paper with `[1,2,3,4,5]`, `2..4` → `[1,4,3,2,5]`.
- **Retry with:** "`groupPrev`, find the `k`th, reverse, `groupPrev.next = kth`, move `groupPrev` to the old first node."
