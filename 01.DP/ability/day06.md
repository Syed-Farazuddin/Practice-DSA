# Day 6 · Ability · Partition & interval DP

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Maximal Square | DP-2 · grid, `1 + min(3 neighbours)` | 🔀 from Day 5 (back to grids) |
| Q2 | Palindrome Partitioning II | DP-8 · front partition | 🔀 "try every first piece" |
| Q3 | Min Cost to Cut a Stick | DP-9 · interval DP (MCM) | 🔀 state is a range `(i, j)`, try every split |
| Q4 | Burst Balloons | DP-9 · "which one is last" | ➕ same loops, inverted thinking |

Every question today is a different idea except Q3 → Q4. If you solved Q1-Q2 and are stuck on Q3, you need
interval DP specifically; front partition won't stretch.

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** the state is a single start index, and the choice is **where the first piece ends**.
- **Learn:** [`study/07-partition-and-interval-dp.md`](../study/07-partition-and-interval-dp.md) · "Front partition: Palindrome Partitioning II".
- **Bridge drill:** for `"aab"`, list every first piece that's a palindrome (`"a"`, `"aa"`) and what's left (`"ab"`, `"b"`).
- **Retry with:** "From `i`, try each palindromic `s[i..j]`, then solve from `j + 1`."

## Solved Q2 → unlock Q3 🔀

- **What's new:** the state is a **range** `(i, j)`, and you try every split `k` inside it. Tabulation goes by
  increasing range length.
- **Learn:** same file · "How to spot it" + "Template: Matrix Chain Multiplication (MCM)" + "Minimum Cost to Cut a Stick".
  Solving [`good_to_practice/MatrixChainMultiplication.java`](../good_to_practice/MatrixChainMultiplication.java) first is the best bridge.
- **Bridge drill:** write the MCM loops from memory: `for len`, `for i`, `j = i + len`, `for k in (i, j)`.
- **Retry with:** "First cut at `k` splits `(i, j)` into `(i, k)` and `(k, j)`; this cut costs the segment length."

## Solved Q3 → unlock Q4

- **What's new:** picking the **first** balloon breaks independence. Pick the **last** one to burst in the range
  instead; its neighbours are then the range ends.
- **Learn:** same file · "Burst Balloons: think about the LAST one".
- **Bridge drill:** for `[3, 1, 5]` padded to `[1, 3, 1, 5, 1]`: if 5 bursts last, what does it score? (`1·5·1`) What's left on each side?
- **Retry with:** "`k` is the last one in `(i, j)`: score `a[i]·a[k]·a[j]` + left range + right range."
