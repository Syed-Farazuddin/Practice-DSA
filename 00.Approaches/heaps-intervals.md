# Approaches · Heaps & Intervals

Deep explanations: [`05.Heaps-Intervals/study/`](../05.Heaps-Intervals/study/).

---

## H-1 · Heap simulation

**Spot it:** repeatedly take the largest/smallest, possibly put something back.

**Idea:** `PriorityQueue` (min by default; `Collections.reverseOrder()` for max) and just simulate.

**Used in:** [Last Stone Weight](../05.Heaps-Intervals/solve/day21/Q1_LastStoneWeight.java)
**Study:** `05.Heaps-Intervals/study/01-heaps-and-priority-queues.md` · "Java's PriorityQueue"

---

## H-2 · Top-K with a size-k heap (or quickselect)

**Spot it:** "kth largest", "k most frequent", "k closest".

**Idea:** to keep the k **largest**, use a **min**-heap capped at k; its top is the kth largest. `O(n log k)`.

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();
for (int x : nums) { pq.add(x); if (pq.size() > k) pq.poll(); }
return pq.peek();
```

**Used in:** [Kth Largest Element](../05.Heaps-Intervals/solve/day21/Q2_KthLargestElementInAnArray.java) · [Top K Frequent](../05.Heaps-Intervals/solve/day21/Q3_TopKFrequentElements.java)
**Study:** same file · "Pattern 1 · Top-K / Kth largest"

---

## H-3 · Counting + bucket sort

**Spot it:** top-k by frequency where frequencies are bounded by `n`.

**Idea:** `buckets[freq]` = list of values; read from high frequency down. `O(n)`.

**Used in:** [Top K Frequent](../05.Heaps-Intervals/solve/day21/Q3_TopKFrequentElements.java) (alt.)
**Study:** same file · "Pattern 1"

---

## H-4 · Two heaps (running median)

**Spot it:** median (or any split point) of a stream.

```java
PriorityQueue<Integer> low = new PriorityQueue<>(Collections.reverseOrder()), high = new PriorityQueue<>();
void add(int x) { low.add(x); high.add(low.poll()); if (high.size() > low.size()) low.add(high.poll()); }
double median() { return low.size() > high.size() ? low.peek() : (low.peek() + high.peek()) / 2.0; }
```

**Used in:** [Find Median from Data Stream](../05.Heaps-Intervals/solve/day21/Q5_FindMedianFromDataStream.java)
**Study:** same file · "Pattern 3 · Two heaps (running median)"

---

## H-5 · K-way merge

**Spot it:** merge k sorted lists/arrays; kth smallest across sorted rows.

**Idea:** heap of the current head of each list; poll, then push that list's next.

**Used in:** [Merge k Sorted Lists](../05.Heaps-Intervals/good_to_practice/MergeKSortedLists.java)
**Study:** same file · "Pattern 2 · K-way merge"

---

## H-6 · Greedy with a heap

**Spot it:** each round, pick the best option among those currently available (capital, cooldowns).

**Idea:** sort by availability; push newly available options into a heap by value; take the top.

**Used in:** [IPO](../05.Heaps-Intervals/good_to_practice/IPO.java) · [Task Scheduler](../05.Heaps-Intervals/good_to_practice/TaskScheduler.java)
**Study:** same file · "Pattern 4 · Greedy with a heap"

---

## I-1 · Sort by start + merge

**Spot it:** overlapping intervals to merge or count.

```java
Arrays.sort(iv, (a, b) -> a[0] - b[0]);
List<int[]> out = new ArrayList<>();
for (int[] cur : iv)
    if (out.isEmpty() || out.get(out.size() - 1)[1] < cur[0]) out.add(cur);
    else out.get(out.size() - 1)[1] = Math.max(out.get(out.size() - 1)[1], cur[1]);
```

**Used in:** [Merge Intervals](../05.Heaps-Intervals/solve/day21/Q4_MergeIntervals.java)
**Study:** `05.Heaps-Intervals/study/02-intervals.md` · "Merge Intervals"

---

## I-2 · Insert into sorted intervals (three phases)

**Spot it:** the intervals are already sorted and disjoint; add one more.

**Idea:** copy the ones before, merge the overlapping ones, copy the rest. `O(n)`.

**Used in:** [Insert Interval](../05.Heaps-Intervals/good_to_practice/InsertInterval.java)
**Study:** `05.Heaps-Intervals/study/02-intervals.md` · "Insert Interval"

---

## I-3 · Greedy by end time

**Spot it:** maximum number of non-overlapping intervals / minimum removals / minimum arrows.

**Idea:** sort by **end**; keep an interval whenever it starts after the last kept one ends.

**Used in:** [Non-overlapping Intervals](../05.Heaps-Intervals/good_to_practice/NonOverlappingIntervals.java)
**Study:** `05.Heaps-Intervals/study/02-intervals.md` · "Non-overlapping Intervals"
