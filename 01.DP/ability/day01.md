# Day 1 · Ability · 1D DP

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Climbing Stairs | DP-1 · count ways, `f(n-1) + f(n-2)` | start |
| Q2 | Frog Jump | DP-1 · min cost | ➕ `+` → `min`, add a cost per move |
| Q3 | Frog Jump K | DP-1 · loop over k choices | ➕ fixed 2 choices → loop of choices |
| Q4 | House Robber | DP-1 · pick / not pick | ➕ choices are now "take or skip this element" |
| Q5 | House Robber II | DP-1 run twice | ➕ circle → two straight lines |

The whole day is **one approach**. If you're stuck, it's the 4-step conversion that needs practice, not a new algorithm.

---

## Solved Q1 → unlock Q2

- **What's new:** an *optimization* (min) instead of *counting* (+), and each move has a cost.
- **Learn:** [`study/02-recursion-to-space-optimized.md`](../study/02-recursion-to-space-optimized.md) · "Step 1 · Recursion".
  The rule: counting → `+`, minimum → `min(a + cost, b + cost)`.
- **Bridge drill:** Climbing Stairs where step `i` costs `cost[i]`: min total cost to the top (LeetCode 746).
- **Retry with:** "My last jump landed on `i`. It came from `i-1` or `i-2`, and paid for itself."

## Solved Q2 → unlock Q3

- **What's new:** the number of choices is a variable `k`, so the recurrence becomes a **loop**.
- **Learn:** same study file · "Step 3 · Tabulation": a tabulation cell can read any number of earlier cells.
- **Bridge drill:** write Frog Jump's tabulation as `for (j = 1; j <= 2; j++)`. Now replace `2` with `k`. Done.
- **Retry with:** "What's the cost of every one of the last `k` jumps into `i`?"

## Solved Q3 → unlock Q4

- **What's new:** the choice is no longer "where did I come from" but "**do I take this element or not**". Taking it
  forbids the neighbour.
- **Learn:** [`study/03-1d-and-grid-dp.md`](../study/03-1d-and-grid-dp.md) · "1D DP: one index" (pick / not pick).
- **Bridge drill:** on paper, for `[2, 7, 9, 3, 1]` write `f(0)..f(4)` by hand using
  `f(i) = max(nums[i] + f(i-2), f(i-1))`. You should get 12.
- **Retry with:** "Last house: rob it (skip its neighbour) or don't (look at `i-1`)."

## Solved Q4 → unlock Q5

- **What's new:** a **circular** constraint. DP wants a line; the trick is to break the circle into cases.
- **Learn:** same study file, and the general idea: when a constraint ties the ends together, split into "first
  excluded" vs "last excluded".
- **Bridge drill:** refactor your Q4 into `rob(nums, from, to)`. Q5 is then two calls.
- **Retry with:** "First and last can't both be robbed, so one of them is always out."
