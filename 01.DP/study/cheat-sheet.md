# DP Cheat Sheet

| Pattern | State | Recurrence (core) | Time | Problems |
|---|---|---|---|---|
| Fibonacci-like | `f(i)` | `f(i-1) + f(i-2)` | O(n) | Climbing Stairs |
| Min cost steps | `f(i)` | `min over last k steps of f(i-j) + cost` | O(n·k) | Frog Jump, Frog Jump K |
| Pick / not pick | `f(i)` | `max(nums[i] + f(i-2), f(i-1))` | O(n) | House Robber I, II |
| Grid paths | `f(i, j)` | `f(i-1, j) + f(i, j-1)` | O(m·n) | Unique Paths I, II |
| Grid min sum | `f(i, j)` | `g[i][j] + min(up, left)` | O(m·n) | Min Path Sum, Triangle, Falling Path |
| Subset sum / 0-1 knapsack | `f(i, t)` | `f(i-1, t) ∥ f(i-1, t-a[i])` | O(n·T) | Subset Sum, Partition, Target Sum |
| Unbounded knapsack | `f(i, t)` | `min(f(i-1, t), 1 + f(i, t-c[i]))` | O(n·T) | Coin Change I, II |
| Two strings | `f(i, j)` | match: `f(i-1, j-1)`; else combine `f(i-1, j)`, `f(i, j-1)` | O(n·m) | LCS, Edit Distance, Distinct Subseq. |
| Stocks | `f(i, hold[, k])` | buy / sell / skip | O(n·k) | Stocks I-IV, Cooldown |
| LIS | `dp[i]` ends at i | `1 + max dp[j], a[j] < a[i]` | O(n²) / O(n log n) | LIS, Russian Doll |
| Partition (MCM) | `f(i, j)` | `min over k of f(i, k) + f(k+1, j) + cost` | O(n³) | MCM, Cut Stick, Burst Balloons |
| Front partition | `f(i)` | `min over valid j of 1 + f(j+1)` | O(n²) | Palindrome Partitioning II, Word Break |
| Tree DP | per node | return a pair/triple from children | O(n) | House Robber III, Max Path Sum, Cameras |
| Bitmask | `dp[mask]` | add one unused item | O(2ⁿ·n) | Min XOR Sum, K Partitions, TSP |
| Digit | `f(pos, tight, ...)` | try digits 0..limit | O(digits · 10 · extra) | Number of Digit One |

## Base values

| Problem type | Invalid state returns | Memo "not computed" |
|---|---|---|
| Count ways | `0` | `-1` |
| Minimum | `(int) 1e9` (safe to add to) | `-1` |
| Maximum | `(int) -1e9` | `Integer.MIN_VALUE` or a `Integer[]` with `null` |
| Possible? | `false` | `Boolean[]` with `null` |

## Space optimization rules

| Dependency | Keep |
|---|---|
| `dp[i]` ← `dp[i-1], dp[i-2]` | 2 variables |
| `dp[i]` ← last `k` values | window of `k` |
| `dp[i][*]` ← `dp[i-1][*]` | 2 rows (`prev`, `cur`) |
| 0/1 knapsack | 1 row, capacity loop **backwards** |
| Unbounded knapsack | 1 row, capacity loop **forwards** |
| Interval `f(i, j)` | usually the full table |

## In the interview

1. Say the state in one sentence.
2. Say the recurrence and the base cases.
3. Code memoization first (fastest to get right).
4. Give time = states × work per state, and space.
5. Offer tabulation + space optimization.
