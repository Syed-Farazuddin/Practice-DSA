# Day 21 · Hints · Heaps & intervals

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Last Stone Weight · [`Q1_LastStoneWeight.java`](../solve/day21/Q1_LastStoneWeight.java)

<details><summary>Hint 1 · Nudge</summary>

Every round you need the two **largest** stones, and you may add a new stone back. Sorting every round is slow. Which structure gives you the max repeatedly?
</details>

<details><summary>Hint 2 · Approach</summary>

A max-heap. Just simulate. **H-1 · heap simulation**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`new PriorityQueue<>(Collections.reverseOrder())`. While size > 1: poll `y`, poll `x`; if `y != x` offer `y - x`. Return `isEmpty() ? 0 : peek()`.
</details>

---

## Q2 · Kth Largest Element in an Array · [`Q2_KthLargestElementInAnArray.java`](../solve/day21/Q2_KthLargestElementInAnArray.java)

<details><summary>Hint 1 · Nudge</summary>

If you kept only the `k` largest numbers seen so far, where would the answer be among them?
</details>

<details><summary>Hint 2 · Approach</summary>

The smallest of those `k`, so keep them in a **min**-heap of size `k`. **H-2 · top-K**. `O(n log k)`.
</details>

<details><summary>Hint 3 · Almost there</summary>

Offer each number; if size > `k`, poll. Answer = `peek()`. (Quickselect is `O(n)` average if they ask for better.)
</details>

---

## Q3 · Top K Frequent Elements · [`Q3_TopKFrequentElements.java`](../solve/day21/Q3_TopKFrequentElements.java)

<details><summary>Hint 1 · Nudge</summary>

Two steps: first get each number's frequency, then pick the `k` biggest frequencies. You know a tool for each step.
</details>

<details><summary>Hint 2 · Approach</summary>

`HashMap` counts, then Q2's size-`k` min-heap ordered by count. Or bucket sort: index = frequency. **H-2 / H-3**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Heap: `PriorityQueue<Integer>((a, b) -> cnt.get(a) - cnt.get(b))`. Buckets: `List<Integer>[] b = new List[n + 1]`, then read from `n` down until you have `k`.
</details>

---

## Q4 · Merge Intervals · [`Q4_MergeIntervals.java`](../solve/day21/Q4_MergeIntervals.java)

<details><summary>Hint 1 · Nudge</summary>

In random order, any interval could overlap any other. What ordering makes overlaps only happen between **neighbours**?
</details>

<details><summary>Hint 2 · Approach</summary>

Sort by start. Then each interval either extends the last merged one or starts a new one. **I-1 · sort & merge**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`if (cur[0] <= last[1]) last[1] = max(last[1], cur[1]); else add cur`. Note the `max`: `[1,10]` then `[2,3]`.
</details>

---

## Q5 · Find Median from Data Stream · [`Q5_FindMedianFromDataStream.java`](../solve/day21/Q5_FindMedianFromDataStream.java)

<details><summary>Hint 1 · Nudge</summary>

The median only depends on the middle one or two numbers. Split the numbers into a smaller half and a larger half: what do you need from each half?
</details>

<details><summary>Hint 2 · Approach</summary>

The max of the lower half and the min of the upper half. A max-heap + a min-heap. **H-4 · two heaps**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`add`: push to `low`, move `low.poll()` to `high`; if `high.size() > low.size()`, move `high.poll()` back to `low`. Median: sizes equal → average (as `double`), else `low.peek()`.
</details>
