# Day 22 · Ability · Binary search

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Binary Search | S-1 · exact value | start |
| Q2 | First and Last Position | S-2 · lower bound | ➕ don't stop on a match |
| Q3 | Search in Rotated Sorted Array | S-3 · pick the sorted half | ➕ extra decision per step |
| Q4 | Koko Eating Bananas | S-4 · binary search on the answer | 🔀 searching a range of answers, not an array |
| Q5 | Median of Two Sorted Arrays | S-5 · binary search a partition | 🔀 search where to **cut** |

---

## Solved Q1 → unlock Q2

- **What's new:** "first index where a condition becomes true" (lower bound) with the `lo < hi`, `hi = mid` template.
- **Learn:** [`study/01-binary-search.md`](../study/01-binary-search.md) · "Template 2 · First index where a condition becomes true (lower bound)" + "Avoiding off-by-one bugs".
- **Bridge drill:** write `lowerBound(nums, x)` and test on `[5,7,7,8,8,10]` for `x = 8` (→3) and `x = 9` (→5).
- **Retry with:** "first = lowerBound(t); last = lowerBound(t + 1) - 1."

## Solved Q2 → unlock Q3

- **What's new:** at each step, first decide **which half is sorted**, then whether the target is inside it.
- **Learn:** same file · "Rotated sorted arrays".
- **Bridge drill:** for `[4,5,6,7,0,1,2]` and each possible `mid`, say which half is sorted.
- **Retry with:** "One side is sorted; is the target in its range?"

## Solved Q3 → unlock Q4 🔀

- **What's new:** there's no array to search. You search the **answer space** (speeds), using a monotonic yes/no check.
- **Learn:** same file · "Binary search on the answer".
- **Bridge drill:** for piles `[3,6,7,11]`, `h = 8`, compute hours for speeds 3, 4, 5 (`10, 8, 8`). Smallest "yes" = 4.
- **Retry with:** "Write `canFinish(k)` first. Then lower-bound over `k`."

## Solved Q4 → unlock Q5 🔀

- **What's new:** binary searching a **cut position** in one array so that two arrays together split in half correctly.
- **Learn:** same file · "Median of Two Sorted Arrays (the hard one)".
- **Bridge drill:** `A = [2]` (the smaller one), `B = [1,3]`, `half = 2`. Try `i = 0` (`j = 2`) and `i = 1` (`j = 1`) and check the two cross conditions. Only `i = 1` works → median `max(2, 1) = 2`.
- **Retry with:** "Binary search `i` in the smaller array; `j = half - i`; fix by comparing cross neighbours."
