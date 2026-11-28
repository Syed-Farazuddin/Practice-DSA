# Subsequences and Knapsack

A **subsequence** keeps the order but may skip elements. "Choose some elements so that ..." problems are
solved with **pick / not pick on (index, remaining target)**.

## The core template: Subset Sum

> Is there a subset of `arr` with sum exactly `target`?

**State:** `f(i, t)` = can we make sum `t` using only `arr[0..i]`?

```
f(i, t) = f(i-1, t)                        // not pick arr[i]
       || f(i-1, t - arr[i])               // pick arr[i]  (only if arr[i] <= t)

f(i, 0)  = true                            // empty subset
f(0, t)  = (arr[0] == t)
```

```java
// Tabulation
boolean[][] dp = new boolean[n][target + 1];
for (int i = 0; i < n; i++) dp[i][0] = true;
if (arr[0] <= target) dp[0][arr[0]] = true;
for (int i = 1; i < n; i++)
    for (int t = 1; t <= target; t++) {
        boolean notPick = dp[i - 1][t];
        boolean pick = arr[i] <= t && dp[i - 1][t - arr[i]];
        dp[i][t] = notPick || pick;
    }
return dp[n - 1][target];
```

### Space optimization with ONE array (loop `t` backwards!)

Row `i` only reads row `i-1`, at index `t` and `t - arr[i]` (to its **left**). If you loop `t` from high to low,
`dp[t - arr[i]]` hasn't been overwritten yet, so it still holds row `i-1`'s value:

```java
boolean[] dp = new boolean[target + 1];
dp[0] = true;
for (int x : arr)
    for (int t = target; t >= x; t--)      // BACKWARDS = each item used at most once
        dp[t] = dp[t] || dp[t - x];
return dp[target];
```

## Problems that reduce to Subset Sum

| Problem | Reduction |
|---|---|
| **Partition Equal Subset Sum** | If `total` is odd → false. Else `subsetSum(total / 2)` |
| **Count subsets with sum K** | Same table with `int` counts: `dp[t] += dp[t - x]` |
| **Target Sum** (+/− signs) | Let `P` = plus-set, `N` = minus-set. `P - N = target`, `P + N = total` → `P = (total + target) / 2`. Count subsets with sum `P`. If `(total + target)` is odd or negative → 0 |
| **Last Stone Weight II** | Split into two groups with the smallest difference: find the largest reachable sum `≤ total / 2` |
| **Minimum subset sum difference** | Same as above |

Careful with **zeros** in counting problems: a `0` can be picked or not, doubling the count. The tabulation above handles it if `dp[0] = 1` and the inner loop includes `t = 0` when `x == 0` (`t >= x`).

## 0/1 Knapsack vs Unbounded Knapsack

| | 0/1 knapsack | Unbounded knapsack |
|---|---|---|
| Each item can be used | at most once | any number of times |
| After **picking** item `i`, recurse to | `f(i-1, ...)` | `f(i, ...)` (**stay** on `i`) |
| 1D array loop over capacity | **backwards** | **forwards** |
| Examples | Subset Sum, Partition, Target Sum, classic knapsack | Coin Change, Coin Change II, Rod Cutting |

### Classic 0/1 knapsack

> Items with `weight[i]`, `value[i]`, bag capacity `W`. Maximise value.

```
f(i, w) = max( f(i-1, w),                           // skip
               value[i] + f(i-1, w - weight[i]) )   // take (if weight[i] <= w)
```

### Coin Change (minimum coins, unbounded)

```
f(i, amt) = min( f(i-1, amt),                // don't use coin i any more
                 1 + f(i, amt - coins[i]) )  // use coin i (stay on i: can use again)
f(0, amt) = amt % coins[0] == 0 ? amt / coins[0] : INF
```

1D version, looping **forwards** because reuse is allowed:

```java
int[] dp = new int[amount + 1];
Arrays.fill(dp, (int) 1e9);
dp[0] = 0;
for (int c : coins)
    for (int a = c; a <= amount; a++)           // FORWARDS = unlimited reuse
        dp[a] = Math.min(dp[a], 1 + dp[a - c]);
return dp[amount] >= (int) 1e9 ? -1 : dp[amount];
```

### Coin Change II (count combinations, unbounded)

Same loops, `+=` instead of `min`, `dp[0] = 1`.

> **Why coins in the OUTER loop?** It counts **combinations** (`1+2` and `2+1` are the same). Swapping the loops
> (amount outside, coins inside) counts **permutations**, which is a different problem (Combination Sum IV).

## Checklist

1. State = `(index, remaining capacity/target)`.
2. Pick / not pick. Picking allowed only if it fits.
3. Reuse allowed? Stay on the same index after picking (unbounded).
4. Base case on index 0: handle it directly (or use an empty-prefix row with `n + 1` rows).
5. Space: one 1D array; loop direction = backwards (0/1) or forwards (unbounded).
