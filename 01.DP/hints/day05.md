# Day 5 · Hints · Stocks & LIS

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Best Time to Buy and Sell Stock · [`Q1_BestTimeToBuyAndSellStock.java`](../solve/day05/Q1_BestTimeToBuyAndSellStock.java)

<details><summary>Hint 1 · Nudge</summary>

If you **sell** on day `i`, which day should you have bought on?
</details>

<details><summary>Hint 2 · Approach</summary>

On the cheapest day before `i`. Walk once, remembering the minimum price so far. **DP-6** in its simplest form
(one running value is the whole "state").
</details>

<details><summary>Hint 3 · Almost there</summary>

`minSoFar = min(minSoFar, p)`; `best = max(best, p - minSoFar)`. `O(n)` time, `O(1)` space.
</details>

---

## Q2 · Best Time to Buy and Sell Stock II · [`Q2_BestTimeToBuyAndSellStockII.java`](../solve/day05/Q2_BestTimeToBuyAndSellStockII.java)

<details><summary>Hint 1 · Nudge</summary>

You can trade as often as you like, but hold at most one share. On any given day, what is the one fact about your
situation that decides what you're allowed to do?
</details>

<details><summary>Hint 2 · Approach</summary>

Whether you're holding a share. State = `(day, holding)`. Holding → sell or wait. Not holding → buy or wait.
**DP-6 · state machine**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(d, 1) = max(prices[d] + f(d+1, 0), f(d+1, 1))`, `f(d, 0) = max(-prices[d] + f(d+1, 1), f(d+1, 0))`, `f(n, *) = 0`.
Two variables are enough. (Greedy also works: sum every positive day-to-day rise.)
</details>

---

## Q3 · Best Time to Buy and Sell Stock with Cooldown · [`Q3_BestTimeToBuyAndSellStockWithCooldown.java`](../solve/day05/Q3_BestTimeToBuyAndSellStockWithCooldown.java)

<details><summary>Hint 1 · Nudge</summary>

Take your Q2 recurrence. After a sale you can't buy tomorrow. Which single transition needs to change?
</details>

<details><summary>Hint 2 · Approach</summary>

Only the sell transition: selling on day `d` sends you to day `d+2` instead of `d+1`. **DP-6**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(d, 1) = max(prices[d] + f(d+2, 0), f(d+1, 1))`. Base: `d >= n` → 0. Space-optimized needs the next **two**
days' values.
</details>

---

## Q4 · Longest Increasing Subsequence · [`Q4_LongestIncreasingSubsequence.java`](../solve/day05/Q4_LongestIncreasingSubsequence.java)

<details><summary>Hint 1 · Nudge</summary>

Suppose the LIS must **end** at index `i`. What could the element just before `nums[i]` be?
</details>

<details><summary>Hint 2 · Approach</summary>

Any earlier `j` with `nums[j] < nums[i]`. So `dp[i]` = 1 + the best `dp[j]` among those. **DP-7 · LIS**. `O(n²)`
first, then try the `O(n log n)` "tails" version.
</details>

<details><summary>Hint 3 · Almost there</summary>

`dp[i] = 1 + max(dp[j])` over valid `j` (or 1). Faster: keep `tails[len]` = smallest tail of an increasing
subsequence of length `len+1`; for each `x`, binary search the first tail `>= x` and replace it (or append).
Answer = `tails.size()`.
</details>

---

## Q5 · Russian Doll Envelopes · [`Q5_RussianDollEnvelopes.java`](../solve/day05/Q5_RussianDollEnvelopes.java)

<details><summary>Hint 1 · Nudge</summary>

Two dimensions is annoying. Can sorting make one of them "automatically fine", so you only have to think about the
other?
</details>

<details><summary>Hint 2 · Approach</summary>

Sort by width; then you need LIS on heights. **DP-7** after a sort. `n` is up to 1e5, so you need the
`O(n log n)` LIS.
</details>

<details><summary>Hint 3 · Almost there</summary>

The trap: two envelopes with equal width can't nest, but ascending heights would let LIS chain them. Sort equal
widths by height **descending** so they can never both be in an increasing sequence.
</details>
