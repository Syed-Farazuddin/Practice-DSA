# Approaches · Dynamic Programming

Every DP approach in the program: how to spot it, the core idea, a skeleton, and every problem that uses it.
Deep explanations live in [`01.DP/study/`](../01.DP/study/); this page is the quick reference.

---

## DP-1 · Linear 1D recurrence (incl. pick / not pick)

**Spot it:** one index moves through an array or a number `n`; the answer at `i` depends on a few earlier answers. "Number of ways", "min cost", "max sum with no two adjacent".

**Idea:** `f(i)` = answer for the prefix ending at `i`. Write the last choice, then convert recursion → memo → table → two variables.

```java
// pick / not pick (House Robber)
int prev2 = 0, prev1 = 0;
for (int x : nums) { int cur = Math.max(prev1, prev2 + x); prev2 = prev1; prev1 = cur; }
return prev1;
```

**Used in:** [Climbing Stairs](../01.DP/solve/day01/Q1_ClimbingStairs.java) · [Frog Jump](../01.DP/solve/day01/Q2_FrogJump.java) · [Frog Jump K](../01.DP/solve/day01/Q3_FrogJumpK.java) · [House Robber](../01.DP/solve/day01/Q4_HouseRobber.java) · [House Robber II](../01.DP/solve/day01/Q5_HouseRobberII.java)
**Study:** `01.DP/study/02-recursion-to-space-optimized.md`, `03-1d-and-grid-dp.md`

---

## DP-2 · Grid DP

**Spot it:** a 2D grid, moves only in "forward" directions (right/down, down-left/down/down-right), count paths or min/max path cost. Also "largest square/shape ending at this cell".

**Idea:** `f(i, j)` = answer for reaching (or ending at) `(i, j)`. Fixed start → recurse toward it. Free end → flip the meaning ("from here to the end").

```java
int[] row = new int[n];             // one row is enough
for (int i = 0; i < m; i++)
    for (int j = 0; j < n; j++)
        row[j] = (i == 0 && j == 0) ? g[0][0]
               : g[i][j] + Math.min(i > 0 ? row[j] : INF, j > 0 ? row[j - 1] : INF);
```

**Used in:** [Unique Paths](../01.DP/solve/day02/Q1_UniquePaths.java) · [Unique Paths II](../01.DP/solve/day02/Q2_UniquePathsII.java) · [Minimum Path Sum](../01.DP/solve/day02/Q3_MinimumPathSum.java) · [Triangle](../01.DP/solve/day02/Q4_Triangle.java) · [Min Falling Path Sum](../01.DP/solve/day02/Q5_MinimumFallingPathSum.java) · [Maximal Square](../01.DP/solve/day06/Q1_MaximalSquare.java)
**Study:** `01.DP/study/03-1d-and-grid-dp.md`

---

## DP-3 · 0/1 knapsack (subset sum family)

**Spot it:** choose a **subset** of items, each used at most once, to hit / count / optimize a **target** sum. "Partition into two equal halves", "assign + / -".

**Idea:** state `(i, remaining)`; skip → `(i-1, t)`, take → `(i-1, t - a[i])`. Often the real work is a reduction ("target = total/2", "P = (total+target)/2").

```java
boolean[] dp = new boolean[target + 1]; dp[0] = true;
for (int x : arr)
    for (int t = target; t >= x; t--)      // DOWNWARD: each item once
        dp[t] |= dp[t - x];
```

**Used in:** [Subset Sum](../01.DP/solve/day03/Q1_SubsetSum.java) · [Partition Equal Subset Sum](../01.DP/solve/day03/Q2_PartitionEqualSubsetSum.java) · [Target Sum](../01.DP/solve/day03/Q3_TargetSum.java)
**Study:** `01.DP/study/04-subsequences-and-knapsack.md`

---

## DP-4 · Unbounded knapsack

**Spot it:** like DP-3 but each item can be used **unlimited** times: coins, rod cutting, "fewest pieces".

**Idea:** taking item `i` keeps you on `i`. In 1D, loop the amount **upward**. For counting combinations, items in the outer loop.

```java
int[] dp = new int[amount + 1]; Arrays.fill(dp, INF); dp[0] = 0;
for (int c : coins)
    for (int t = c; t <= amount; t++)      // UPWARD: reuse allowed
        dp[t] = Math.min(dp[t], 1 + dp[t - c]);
```

**Used in:** [Coin Change](../01.DP/solve/day03/Q4_CoinChange.java) · [Coin Change II](../01.DP/solve/day03/Q5_CoinChangeII.java)
**Study:** `01.DP/study/04-subsequences-and-knapsack.md` · "0/1 Knapsack vs Unbounded Knapsack"

---

## DP-5 · Two-string DP (LCS family, matching)

**Spot it:** two strings (or a string and a pattern); "common subsequence", "edit", "convert", "how many times does t appear", "does pattern match".

**Idea:** `f(i, j)` on prefixes. Decide on the last characters: match → diagonal; mismatch → drop one side (or 3 ops for edit distance). Use `dp[n+1][m+1]` so row/col 0 = empty string.

```java
for (int i = 1; i <= n; i++)
    for (int j = 1; j <= m; j++)
        dp[i][j] = a.charAt(i-1) == b.charAt(j-1) ? 1 + dp[i-1][j-1]
                                                  : Math.max(dp[i-1][j], dp[i][j-1]);
```

**Used in:** [LCS](../01.DP/solve/day04/Q1_LongestCommonSubsequence.java) · [Longest Palindromic Subsequence](../01.DP/solve/day04/Q2_LongestPalindromicSubsequence.java) · [Delete Operation](../01.DP/solve/day04/Q3_DeleteOperationForTwoStrings.java) · [Edit Distance](../01.DP/solve/day04/Q4_EditDistance.java) · [Distinct Subsequences](../01.DP/solve/day04/Q5_DistinctSubsequences.java) · [Wildcard Matching](../01.DP/solve/day07/Q4_WildcardMatching.java) · [Regex Matching](../01.DP/solve/day07/Q5_RegularExpressionMatching.java)
**Study:** `01.DP/study/05-dp-on-strings.md`

---

## DP-6 · State machine DP (stocks)

**Spot it:** a timeline with a small set of **modes** (holding / not holding, cooldown, transactions left) and rules for switching.

**Idea:** state = `(day, mode...)`. Each rule is an arrow between modes. Draw the arrows, then each becomes one line.

```java
int hold = -prices[0], free = 0;
for (int i = 1; i < n; i++) {
    int newHold = Math.max(hold, free - prices[i]);
    int newFree = Math.max(free, hold + prices[i]);
    hold = newHold; free = newFree;
}
```

**Used in:** [Stock I](../01.DP/solve/day05/Q1_BestTimeToBuyAndSellStock.java) · [Stock II](../01.DP/solve/day05/Q2_BestTimeToBuyAndSellStockII.java) · [Stock with Cooldown](../01.DP/solve/day05/Q3_BestTimeToBuyAndSellStockWithCooldown.java) · [Stock IV](../01.DP/good_to_practice/BestTimeToBuyAndSellStockIV.java)
**Study:** `01.DP/study/06-stocks-and-lis.md` · "Stock problems = state machine"

---

## DP-7 · Longest Increasing Subsequence

**Spot it:** "longest chain where each next element is bigger", nesting (envelopes, boxes), often after a sort.

**Idea:** `dp[i]` = LIS ending at `i` (`O(n²)`), or patience sorting with `tails` + lower bound (`O(n log n)`).

```java
List<Integer> tails = new ArrayList<>();
for (int x : nums) {
    int i = Collections.binarySearch(tails, x);
    if (i < 0) i = -i - 1;
    if (i == tails.size()) tails.add(x); else tails.set(i, x);
}
return tails.size();
```

**Used in:** [LIS](../01.DP/solve/day05/Q4_LongestIncreasingSubsequence.java) · [Russian Doll Envelopes](../01.DP/solve/day05/Q5_RussianDollEnvelopes.java)
**Study:** `01.DP/study/06-stocks-and-lis.md` · "Longest Increasing Subsequence (LIS)"

---

## DP-8 · Front partition

**Spot it:** cut a string/array into pieces, each piece must satisfy a property (palindrome, dictionary word); minimize pieces or check feasibility.

**Idea:** `f(i)` = answer for the suffix starting at `i`; try every end `j` of the first piece.

```java
dp[n] = 0;
for (int i = n - 1; i >= 0; i--) {
    dp[i] = INF;
    for (int j = i; j < n; j++) if (valid(i, j)) dp[i] = Math.min(dp[i], 1 + dp[j + 1]);
}
```

**Used in:** [Palindrome Partitioning II](../01.DP/solve/day06/Q2_PalindromePartitioningII.java) · [Word Break](../01.DP/solve/day07/Q1_WordBreak.java)
**Study:** `01.DP/study/07-partition-and-interval-dp.md` · "Front partition"

---

## DP-9 · Interval DP (MCM)

**Spot it:** the answer for a range depends on **where you split it** or **which element is processed last** in it; small `n` (≤ 500). Merging, cutting, bursting, printing.

**Idea:** `f(i, j)` = best for range `i..j`; try every split `k`. Fill by increasing length.

```java
for (int len = 2; len < n; len++)
    for (int i = 0; i + len < n; i++) {
        int j = i + len; dp[i][j] = INF;
        for (int k = i + 1; k < j; k++)
            dp[i][j] = Math.min(dp[i][j], dp[i][k] + dp[k][j] + cost(i, k, j));
    }
```

**Used in:** [Min Cost to Cut a Stick](../01.DP/solve/day06/Q3_MinimumCostToCutAStick.java) · [Burst Balloons](../01.DP/solve/day06/Q4_BurstBalloons.java) · [Matrix Chain Multiplication](../01.DP/good_to_practice/MatrixChainMultiplication.java) · [Strange Printer](../01.DP/good_to_practice/StrangePrinter.java)
**Study:** `01.DP/study/07-partition-and-interval-dp.md`

---

## DP-10 · DP on trees

**Spot it:** a tree + a choice per node that constrains its neighbours (rob / not rob, camera / no camera).

**Idea:** postorder DFS returns a small array of answers, one per state of the node.

```java
int[] dfs(TreeNode n) {                    // {take, skip}
    if (n == null) return new int[]{0, 0};
    int[] l = dfs(n.left), r = dfs(n.right);
    return new int[]{ n.val + l[1] + r[1], Math.max(l[0], l[1]) + Math.max(r[0], r[1]) };
}
```

**Used in:** [House Robber III](../01.DP/solve/day07/Q2_HouseRobberIII.java) (see also T-13 Binary Tree Cameras)
**Study:** `01.DP/study/08-advanced-dp-trees-bitmask-digit.md` · "DP on trees"

---

## DP-11 · Bitmask DP

**Spot it:** `n ≤ 16..20` and the state needs "which items are already used" (assignment, partition into groups, visiting all nodes).

**Idea:** the set is an int `mask`; `dp[mask]` = best for that set. Transition: add one unused item.

```java
int[] dp = new int[1 << n]; Arrays.fill(dp, INF); dp[0] = 0;
for (int mask = 0; mask < (1 << n); mask++) {
    if (dp[mask] == INF) continue;
    int i = Integer.bitCount(mask);
    for (int j = 0; j < n; j++) if ((mask & (1 << j)) == 0)
        dp[mask | (1 << j)] = Math.min(dp[mask | (1 << j)], dp[mask] + cost(i, j));
}
```

**Used in:** [Partition to K Equal Sum Subsets](../01.DP/solve/day07/Q3_PartitionToKEqualSumSubsets.java) · [Minimum XOR Sum](../01.DP/good_to_practice/MinimumXORSumOfTwoArrays.java) (see also G-19)
**Study:** `01.DP/study/08-advanced-dp-trees-bitmask-digit.md` · "Bitmask DP"

---

## DP-12 · Digit DP

**Spot it:** "count numbers in `[0, n]` whose digits satisfy X", `n` up to 1e9 or more.

**Idea:** go digit by digit with a `tight` flag (still equal to `n`'s prefix?); or count per digit position with `high / cur / low`.

**Used in:** [Number of Digit One](../01.DP/good_to_practice/NumberOfDigitOne.java)
**Study:** `01.DP/study/08-advanced-dp-trees-bitmask-digit.md` · "Digit DP"

---

## DP-13 · DFS + memo on a DAG

**Spot it:** longest/shortest path where moves can't cycle (strictly increasing values, prerequisites).

**Idea:** `f(node)` = best path starting here; memoize. No visited set needed because there are no cycles.

**Used in:** [Longest Increasing Path in a Matrix](../01.DP/good_to_practice/LongestIncreasingPathInAMatrix.java) (see also G-20)
**Study:** `01.DP/study/08-advanced-dp-trees-bitmask-digit.md` · "DP on graphs: DFS + memo"

---

## DP-14 · Two walkers moving together

**Spot it:** two agents move through a grid in lockstep (same row / same step count), collecting values.

**Idea:** since they share a coordinate, state = `(row, col1, col2)`; try all move pairs.

**Used in:** [Cherry Pickup II](../01.DP/good_to_practice/CherryPickupII.java)
**Study:** `01.DP/study/03-1d-and-grid-dp.md`
