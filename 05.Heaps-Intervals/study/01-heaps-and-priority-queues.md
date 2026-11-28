# Heaps and Priority Queues

A **binary heap** is a **complete binary tree** where every parent is ≤ its children (**min-heap**) or ≥ them
(**max-heap**). The root is always the smallest (or largest) element. It's stored in an array: children of `i` are
`2i + 1`, `2i + 2`, parent is `(i - 1) / 2`.

| Operation | Time |
|---|---|
| Peek min/max | O(1) |
| Insert (`offer`) | O(log n): add at the end, **sift up** |
| Remove top (`poll`) | O(log n): move the last element to the root, **sift down** |
| Build from n elements | O(n) (heapify), or O(n log n) with n inserts |
| Remove an arbitrary element | O(n) in Java's `PriorityQueue` (`remove(Object)`) |

## Java's PriorityQueue

```java
PriorityQueue<Integer> min = new PriorityQueue<>();                          // min-heap
PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder()); // max-heap
PriorityQueue<int[]> byDist = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
PriorityQueue<Map.Entry<Integer, Integer>> byCount =
        new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());          // highest count first

min.offer(5); min.peek(); min.poll(); min.size(); min.isEmpty();
```

> Prefer `Integer.compare(a, b)` over `a - b` in comparators: `a - b` overflows for large or negative values.

## Pattern 1 · Top-K / Kth largest

Keep a **min-heap of size k**. When it grows past k, pop the smallest. At the end the heap holds the k largest, and its
top is the kth largest.

```java
PriorityQueue<Integer> heap = new PriorityQueue<>();
for (int x : nums) {
    heap.offer(x);
    if (heap.size() > k) heap.poll();
}
return heap.peek();         // kth largest
```

O(n log k), better than sorting (n log n) when k is small.
**Kth smallest** → max-heap of size k. **Top K frequent** → count first, then a heap by count (or bucket sort by frequency for O(n)).

**Quickselect** finds the kth element in O(n) average (partition like quicksort, recurse into one side only).

## Pattern 2 · K-way merge

Merge k sorted lists/arrays: put the **head of each list** into a min-heap; pop the smallest, push its successor.
O(N log k) for N total elements. Problems: Merge k Sorted Lists, Kth Smallest in a Sorted Matrix, Smallest Range Covering K Lists.

## Pattern 3 · Two heaps (running median)

- `low`: a **max-heap** with the smaller half.
- `high`: a **min-heap** with the larger half.
- Keep `low.size() == high.size()` or `low.size() == high.size() + 1`.

```java
void addNum(int num) {
    low.offer(num);
    high.offer(low.poll());                       // move the largest of low to high
    if (high.size() > low.size()) low.offer(high.poll());
}

double findMedian() {
    return low.size() > high.size() ? low.peek() : (low.peek() + (double) high.peek()) / 2;
}
```

Also used for: Sliding Window Median, IPO (one heap of locked projects by capital, one heap of available ones by profit).

## Pattern 4 · Greedy with a heap

"At each step, take the best available option": Task Scheduler (most frequent task first), IPO, Meeting Rooms II
(min-heap of end times = rooms in use), Reorganize String, Last Stone Weight.

## Dijkstra and Prim

Both are a min-heap of `{node, cost}`. See `02.Graphs/study/04-shortest-paths.md` and `05-union-find-and-mst.md`.
