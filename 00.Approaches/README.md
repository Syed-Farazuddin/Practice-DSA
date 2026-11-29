# 00.Approaches · Every approach in one place

All the approaches used across the 30-day program, in one folder. Each approach has a **code** (like `DP-3` or
`G-9`). The same code is used in every topic's `hints/` and `ability/` files, so when a hint says "**G-9**", this is
where you look it up.

Each entry has: **Spot it** (what in the problem tells you to use it), **Idea**, a **Java skeleton** (most entries), **Used in**
(every problem in this repo that needs it, linked) and **Study** (where the deep explanation lives).

## Files

| File | Codes | Count |
|---|---|---|
| [`dp.md`](dp.md) | `DP-1` … `DP-14` | 14 |
| [`graphs.md`](graphs.md) | `G-1` … `G-20` | 20 |
| [`backtracking.md`](backtracking.md) | `B-1` … `B-12` | 12 |
| [`trees.md`](trees.md) | `T-1` … `T-16` | 16 |
| [`heaps-intervals.md`](heaps-intervals.md) | `H-1` … `H-6`, `I-1` … `I-3` | 9 |
| [`binary-search.md`](binary-search.md) | `S-1` … `S-7` | 7 |
| [`stack.md`](stack.md) | `K-1` … `K-7` | 7 |
| [`linked-list.md`](linked-list.md) | `L-1` … `L-8` | 8 |
| [`sliding-window-two-pointers.md`](sliding-window-two-pointers.md) | `W-1` … `W-9` | 9 |
| [`arrays-hashing.md`](arrays-hashing.md) | `A-1` … `A-12` | 12 |

---

## Pattern recognition: what in the problem tells you the approach

Read the problem, find the matching **signal**, jump to the approach. Use this table in mock interviews (Days 27-30)
when you don't know the topic in advance.

### Input shape

| Signal in the problem | Try first | Then |
|---|---|---|
| Sorted array, find a value / position | `S-1`, `S-2` | `S-3` if rotated |
| Sorted array, pair/triple with a sum | `W-1`, `W-2` | |
| "Minimum X such that it's possible" / "minimize the maximum" | `S-4` binary search on answer | `DP` if not monotonic |
| Contiguous subarray/substring, longest/shortest with a condition | `W-3`, `W-5` | `A-6` if negatives |
| Count subarrays with sum = k (negatives) | `A-6` | |
| Count subarrays with exactly K of something | `W-7` | |
| Max/min of every window of size k | `W-8` | |
| Next greater / smaller, "days until", spans | `K-3` | |
| Histogram, largest rectangle, sum of subarray minimums | `K-4`, `K-5` | |
| Brackets, calculators, nesting | `K-1`, `K-6` | |
| Kth largest / top k / k closest | `H-2` | `H-3` for frequencies |
| Running median | `H-4` | |
| Merge k sorted things | `H-5` | |
| Intervals: merge / insert / remove overlaps | `I-1`, `I-2`, `I-3` | |
| Linked list: reverse, middle, cycle, nth from end | `L-1`, `L-3` | `L-4` to combine |
| `O(1)` get/put with eviction | `L-5` | |
| Values in `1..n`, `O(1)` space | `A-7` | `A-2` |
| "For each `i`, combine everything **except** `i`" or "everything to the left / right of `i`" (no division) | `A-4` prefix / suffix passes | |
| Many range-sum queries on a static array | `A-4` prefix sums | |

### "Find all" vs "count / best"

| Signal | Approach |
|---|---|
| "Return **all** subsets / permutations / combinations / partitions" | Backtracking `B-1` … `B-6` |
| "Place items so no two conflict" (queens, sudoku) | `B-8` |
| "**Number of ways**", "**min / max** cost", choices at each step with overlapping subproblems | DP |
| Choose a subset of items to hit a target sum | `DP-3` (once each), `DP-4` (unlimited) |
| Two strings, compare / edit / match | `DP-5` |
| Buy/sell, modes, cooldowns | `DP-6` |
| Longest increasing chain, nesting | `DP-7` |
| Split a string into valid pieces (min pieces / possible?) | `DP-8` |
| Best way to split / merge / burst a range | `DP-9` |
| `n ≤ 20` and "which items are used" matters | `DP-11` / `G-19` |

### Graphs (often hidden)

| Signal | Approach |
|---|---|
| Grid of cells, islands, regions | `G-2` |
| "Minimum time to spread", "distance to nearest" | `G-3` |
| Min steps, all moves cost the same | `G-8` |
| Weighted, non-negative, shortest | `G-9` |
| Path cost = biggest step on it | `G-9` minimax, `G-12`, or `S-4` + BFS |
| "At most K stops" | `G-10` |
| All pairs, small `n` | `G-11` |
| Dependencies / prerequisites / order | `G-6` |
| Dynamic "are these connected?", grouping by shared keys | `G-12` |
| Connect everything cheaply | `G-13` |
| Words one letter apart, buses, locks: you generate neighbours | `G-14` |
| Use every edge exactly once | `G-17` |
| Edge removal disconnects the graph | `G-16` |

### Trees

| Signal | Approach |
|---|---|
| Height, diameter, balanced, max path | `T-3` |
| Per level, views, width | `T-2` |
| Ancestors constrain the node (BST validity) | `T-4` |
| Need to move up the tree | `T-6` |
| BST + kth / iterator / sorted order | `T-9` |
| Prefixes, many words at once | `T-14` |
| Range queries with updates | `T-15` |

---

## How this connects to the topic folders

```
NN.Topic/
├── hints/dayXX.md     Hint 2 of every problem names its approach code ──┐
├── ability/dayXX.md   "Approach map" lists the code for every question ──┼──► 00.Approaches/<topic>.md
└── study/             deep explanations ◄── each approach links back here ┘
```
