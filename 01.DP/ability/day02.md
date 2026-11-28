# Day 2 · Ability · DP on grids

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Unique Paths | DP-2 · count paths | 🔀 from Day 1: two indices instead of one |
| Q2 | Unique Paths II | DP-2 · count, with blocked cells | ➕ one extra base case |
| Q3 | Minimum Path Sum | DP-2 · min cost | ➕ `+` → `min` (same jump as Day 1 Q1 → Q2) |
| Q4 | Triangle | DP-2 · fixed start, variable end | ➕ flip direction: compute "from here to the bottom" |
| Q5 | Min Falling Path Sum | DP-2 · variable start and end, 3 moves | ➕ try every start + an extra move |

---

## Solved Day 1 but stuck on Q1

- **What's new:** the state needs **two numbers** `(i, j)`, so memo and table are 2D.
- **Learn:** [`study/02-recursion-to-space-optimized.md`](../study/02-recursion-to-space-optimized.md) · "The same 4 steps on a 2D problem: Unique Paths".
- **Bridge drill:** fill a 3×3 table by hand: first row and column are all 1, every other cell = up + left. Bottom-right should be 6.
- **Retry with:** "Which two cells can lead into `(i, j)`?"

## Solved Q1 → unlock Q2

- **What's new:** blocked cells. Purely a base-case change.
- **Learn:** [`study/03-1d-and-grid-dp.md`](../study/03-1d-and-grid-dp.md) · "Grid DP checklist" (order of base cases).
- **Bridge drill:** list the base cases of your Q1 in order. Insert "obstacle → 0" in the right spot (first!).
- **Retry with:** "A rock has zero ways to stand on it."

## Solved Q2 → unlock Q3

- **What's new:** min instead of count, and the "invalid" value is now `+∞`, not `0`.
- **Learn:** same file · "DP on grids: two indices". Use `1e9` for invalid, never `Integer.MAX_VALUE + x`.
- **Bridge drill:** Day 1 Q1 → Q2 was exactly this change. Reread your Frog Jump next to your Unique Paths.
- **Retry with:** "Pay for this cell, then come from the cheaper of up / left."

## Solved Q3 → unlock Q4

- **What's new:** the end isn't a single cell. The trick is to **reverse the meaning** of `f`: "best path from
  `(i, j)` to the bottom", so the free end becomes the base case and the fixed start becomes the answer.
- **Learn:** same file · "DP on grids: two indices" (fixed vs variable start/end).
- **Bridge drill:** rewrite Q3 as `f(i, j)` = cheapest path from `(i, j)` to bottom-right. Same answer, other direction.
- **Retry with:** "Start at the top; the bottom row is my base case."

## Solved Q4 → unlock Q5

- **What's new:** both ends are free (loop over every start), and three moves instead of two.
- **Learn:** same file · "Grid DP checklist", the "variable start" row.
- **Bridge drill:** take your Q4 bottom-up code. Change the moves to `j-1, j, j+1` with bounds checks.
- **Retry with:** "Row by row, each cell = itself + min of the three cells above. Answer = min of the last row."
