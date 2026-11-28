# Good to practice · Hints · Heaps & Intervals

Open one hint at a time. 10 more minutes after each.

---

## 1 · Insert Interval · [`InsertInterval.java`](../good_to_practice/InsertInterval.java)

<details><summary>Hint 1 · Nudge</summary>

The input is already sorted and non-overlapping. Relative to the new interval, every existing one is either fully before, overlapping, or fully after.
</details>

<details><summary>Hint 2 · Approach</summary>

Three phases in one pass: copy the "before" ones, merge the overlapping ones into the new interval, copy the rest. **I-2**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Before: `end < new.start`. Overlap: `start <= new.end` → `new = [min starts, max ends]`. Add `new`, then the rest.
</details>

---

## 2 · Non-overlapping Intervals · [`NonOverlappingIntervals.java`](../good_to_practice/NonOverlappingIntervals.java)

<details><summary>Hint 1 · Nudge</summary>

Minimum removals = `n` - maximum number you can **keep**. To keep as many as possible, which interval should you keep first?
</details>

<details><summary>Hint 2 · Approach</summary>

The one that **ends** earliest leaves the most room. Sort by end, greedily keep. **I-3 · greedy by end**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`lastEnd = -inf`; for each: `if (start >= lastEnd) { keep++; lastEnd = end; }`. Answer `n - keep`. Touching (`[1,2]`, `[2,3]`) doesn't overlap.
</details>

---

## 3 · Task Scheduler · [`TaskScheduler.java`](../good_to_practice/TaskScheduler.java)

<details><summary>Hint 1 · Nudge</summary>

The most frequent task decides the skeleton: `A _ _ A _ _ A`. How many slots does that skeleton have?
</details>

<details><summary>Hint 2 · Approach</summary>

`(maxCount - 1) * (n + 1) + (number of tasks with maxCount)`. Other tasks fill the gaps; if there are too many, no idle is needed. **H-6 · greedy** (or simulate with a heap).
</details>

<details><summary>Hint 3 · Almost there</summary>

Answer = `max(tasks.length, formula)`.
</details>

---

## 4 · Merge k Sorted Lists · [`MergeKSortedLists.java`](../good_to_practice/MergeKSortedLists.java)

<details><summary>Hint 1 · Nudge</summary>

The next node in the result is the smallest among the `k` current heads. How do you get the min of `k` things repeatedly?
</details>

<details><summary>Hint 2 · Approach</summary>

Min-heap of heads. Poll, append, push its `next`. **H-5 · k-way merge**. `O(N log k)`.
</details>

<details><summary>Hint 3 · Almost there</summary>

`PriorityQueue<ListNode>((a, b) -> a.val - b.val)`, skip null lists, dummy head for the result.
</details>

---

## 5 · IPO · [`IPO.java`](../good_to_practice/IPO.java)

<details><summary>Hint 1 · Nudge</summary>

Each round, among projects you can **afford now**, which one should you pick? Does picking it ever hurt later?
</details>

<details><summary>Hint 2 · Approach</summary>

The most profitable affordable one: capital only grows. Sort by capital; each round push newly affordable ones into a max-heap of profit. **H-6 · greedy with a heap**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Pointer `i` over projects sorted by capital. Round: `while (i < n && cap[i] <= w) heap.add(profit[i++])`; if heap empty break; `w += heap.poll()`.
</details>
