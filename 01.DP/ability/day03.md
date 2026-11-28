# Day 3 · Ability · Subsequences & knapsack

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Subset Sum | DP-3 · 0/1 knapsack, boolean | 🔀 from Day 2: state = (index, remaining target) |
| Q2 | Partition Equal Subset Sum | DP-3 | ➕ reduce to Q1 with target = total / 2 |
| Q3 | Target Sum | DP-3 · counting | ➕ algebra reduction + count instead of `||` |
| Q4 | Coin Change | DP-4 · unbounded knapsack, min | 🔀 reuse allowed: stay on the same index |
| Q5 | Coin Change II | DP-4 · counting | ➕ min → `+`, and loop order matters |

**Two approaches today.** Q1-Q3 share DP-3. Q4-Q5 need DP-4. If you solved Q1-Q3 and Q4 is stuck, the gap is the
0/1 vs unbounded difference, not DP in general.

---

## Solved Day 2 but stuck on Q1

- **What's new:** the second dimension isn't a position on a board, it's a **remaining amount**.
- **Learn:** [`study/04-subsequences-and-knapsack.md`](../study/04-subsequences-and-knapsack.md) · "The core template: Subset Sum".
- **Bridge drill:** write the recursion tree for `arr = [1, 2]`, target 3 by hand: each level = one element, left = skip, right = take.
- **Retry with:** "For element `i`: skip it, or take it and the target drops by `arr[i]`."

## Solved Q1 → unlock Q2

- **What's new:** nothing algorithmic. It's a **reduction**: rephrase the question until it's Q1.
- **Learn:** same file · "Problems that reduce to Subset Sum".
- **Bridge drill:** before coding, write one sentence: "This is Subset Sum with target = ___".
- **Retry with:** "One half sums to total / 2."

## Solved Q2 → unlock Q3

- **What's new:** (1) an algebra reduction (`P - N = target`, `P + N = total`), (2) count subsets instead of
  checking existence, (3) zeros double the count.
- **Learn:** same file · "Problems that reduce to Subset Sum" (count version).
- **Bridge drill:** count subsets of `[1, 1, 1]` with sum 2 by hand (answer 3). Change your Q1 `||` into `+`.
- **Retry with:** "How many subsets sum to `(total + target) / 2`?"

## Solved Q3 → unlock Q4 🔀

- **What's new:** **unbounded** items. In 0/1 knapsack, taking item `i` moves you to `i-1`. Here you may take it
  again, so you **stay on `i`**. In 1D tabulation, the inner loop goes **upward** instead of downward.
- **Learn:** same file · "0/1 Knapsack vs Unbounded Knapsack" (the whole section, it's the key of today).
- **Bridge drill:** fill `dp[0..6]` for coins `[1, 3, 4]`, amount 6, by hand: `dp[t] = min(dp[t], 1 + dp[t-c])`. You should get 2.
- **Retry with:** "Take this coin and stay on it, or move to the next coin."

## Solved Q4 → unlock Q5

- **What's new:** count combinations. `min`/`1 +` → `+`, `dp[0] = 1`. Trap: coins must be the **outer** loop or
  you count `1+2` and `2+1` separately.
- **Learn:** same file · "0/1 Knapsack vs Unbounded Knapsack" + "Checklist".
- **Bridge drill:** amount 3, coins `[1, 2]`. Run both loop orders by hand. Coins-outer gives 2, amount-outer gives 3. Know why.
- **Retry with:** "Same as Q4, add instead of min, coins outside."
