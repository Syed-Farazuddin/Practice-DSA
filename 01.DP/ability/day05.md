# Day 5 · Ability · Stocks & LIS

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Buy and Sell Stock | running min (greedy) | 🔀 from Day 4 |
| Q2 | Buy and Sell Stock II | DP-6 · state machine `(day, holding)` | 🔀 a state flag instead of a running value |
| Q3 | Stock with Cooldown | DP-6 | ➕ sell jumps to `day + 2` |
| Q4 | Longest Increasing Subsequence | DP-7 · LIS | 🔀 "ends at i" DP, then binary search tails |
| Q5 | Russian Doll Envelopes | DP-7 · sort + LIS `O(n log n)` | ➕ sort trick + the fast LIS |

**Two separate families.** Q1-Q3 = stocks. Q4-Q5 = LIS. Solving Q1-Q3 says nothing about Q4: it's a new tool.

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** multiple transactions. A single running minimum isn't enough; you need to know **whether you hold a share**.
- **Learn:** [`study/06-stocks-and-lis.md`](../study/06-stocks-and-lis.md) · "Stock problems = state machine".
- **Bridge drill:** draw two boxes, "holding" and "free", with arrows: buy (free → holding, -price), sell (holding → free, +price), wait (self-loop).
- **Retry with:** "`f(day, holding)`: if holding, sell or wait; else buy or wait."

## Solved Q2 → unlock Q3

- **What's new:** one transition changes. That's the whole point of state machines: rules become arrows.
- **Learn:** same file · "Stock problems = state machine" (the cooldown row).
- **Bridge drill:** in your Q2 drawing, make the sell arrow skip one day. Write the new line of code.
- **Retry with:** "Sell on day `d` → next decision on day `d + 2`."

## Solved Q3 → unlock Q4 🔀

- **What's new:** a different state: `dp[i]` = longest increasing subsequence **ending at `i`**, looking back at every `j < i`.
  Then the `O(n log n)` version needs binary search (lower bound).
- **Learn:** same file · "Longest Increasing Subsequence (LIS)", and
  [`06.Binary-Search/study/01-binary-search.md`](../../06.Binary-Search/study/01-binary-search.md) · "Template 2 · lower bound" for the fast version.
- **Bridge drill:** for `[10, 9, 2, 5, 3, 7]` fill `dp[]` by hand (`1,1,1,2,2,3`). Then trace `tails`: `[10] → [9] → [2] → [2,5] → [2,3] → [2,3,7]`.
- **Retry with:** "What's the longest chain that ends right here?"

## Solved Q4 → unlock Q5

- **What's new:** 2D items reduced to 1D by **sorting**, plus the tie-break trick (equal widths sorted by height
  descending). `n` is large, so `O(n²)` LIS times out.
- **Learn:** same file · LIS section (`n log n` version).
- **Bridge drill:** sort `[[5,4],[6,4],[6,7],[2,3]]` with the rule, write the heights (`3,4,7,4`), run LIS → 3.
- **Retry with:** "Sort so width is handled, then LIS on height. Equal widths must not chain."
