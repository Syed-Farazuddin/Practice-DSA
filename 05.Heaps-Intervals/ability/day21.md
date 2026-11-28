# Day 21 · Ability · Heaps & intervals

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Last Stone Weight | H-1 · max-heap simulation | start |
| Q2 | Kth Largest | H-2 · size-k **min**-heap | ➕ heap of the opposite kind, capped |
| Q3 | Top K Frequent | H-2 on counts (or H-3 bucket sort) | ➕ count first, custom comparator |
| Q4 | Merge Intervals | I-1 · sort by start, merge | 🔀 not a heap: sort + sweep |
| Q5 | Find Median from Data Stream | H-4 · two heaps | 🔀 balance two heaps |

---

## Solved Q1 → unlock Q2

- **What's new:** using a **min**-heap capped at size `k` to keep the `k` largest. Counter-intuitive at first.
- **Learn:** [`study/01-heaps-and-priority-queues.md`](../study/01-heaps-and-priority-queues.md) · "Pattern 1 · Top-K / Kth largest".
- **Bridge drill:** stream `[3, 2, 1, 5, 6, 4]` into a min-heap capped at 2. Write the heap after each step. Top at the end = 5.
- **Retry with:** "Keep the k biggest; the smallest of them is the answer."

## Solved Q2 → unlock Q3

- **What's new:** count with a `HashMap` first, and order the heap by **count**, not by value (a comparator).
- **Learn:** same file · "Java's PriorityQueue" (comparators) + Pattern 1.
- **Bridge drill:** write `new PriorityQueue<Integer>((a, b) -> cnt.get(a) - cnt.get(b))` and explain why it's a min-heap.
- **Retry with:** "Count, then Kth-largest on frequencies."

## Solved Q3 → unlock Q4 🔀

- **What's new:** no heap at all. **Sorting** by start makes overlaps adjacent; one sweep merges them.
- **Learn:** [`study/02-intervals.md`](../study/02-intervals.md) · "Merge Intervals".
- **Bridge drill:** sort `[[8,10],[1,3],[2,6],[15,18]]` and merge by hand.
- **Retry with:** "Overlaps the last merged one? Extend. Otherwise start new."

## Solved Q4 → unlock Q5 🔀

- **What's new:** maintaining **two** heaps whose tops are the middle elements, rebalancing after each insert.
- **Learn:** `study/01-heaps-and-priority-queues.md` · "Pattern 3 · Two heaps (running median)".
- **Bridge drill:** insert `5, 15, 1, 3` and write `low` (max-heap) and `high` (min-heap) after each insert. Medians: 5, 10, 5, 4.
- **Retry with:** "Lower half in a max-heap, upper half in a min-heap, sizes differ by at most 1."
