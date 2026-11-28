# Recursion → Memoization → Tabulation → Space Optimization

This is the single most important DP skill. Every DP problem in this folder can be converted the same way.
We'll do it on **Frog Jump** (`solve/day01/Q2_FrogJump.java`), then on a 2D problem.

> **Frog Jump:** the frog is on stair `0` and wants stair `n-1`. It can jump 1 or 2 stairs. A jump from `i` to `j` costs
> `|h[i] - h[j]|`. Minimum total cost?

## Step 1 · Recursion

Define the state: **`f(i)` = minimum cost to get from stair 0 to stair `i`.**

To land on stair `i`, the last jump came from `i-1` or from `i-2`:

```
f(i) = min( f(i-1) + |h[i] - h[i-1]| ,
            f(i-2) + |h[i] - h[i-2]| )     // only if i >= 2
f(0) = 0                                    // base case: already there
```

```java
int minCostRecursive(int[] h) {
    return f(h.length - 1, h);
}

int f(int i, int[] h) {
    if (i == 0) return 0;                                   // base case
    int one = f(i - 1, h) + Math.abs(h[i] - h[i - 1]);      // choice 1: came from i-1
    int two = Integer.MAX_VALUE;
    if (i > 1) two = f(i - 2, h) + Math.abs(h[i] - h[i - 2]); // choice 2: came from i-2
    return Math.min(one, two);
}
```

**Time O(2ⁿ)**: each call branches into two. **Space O(n)**: recursion stack.

Draw the recursion tree for `f(4)`: `f(2)` is computed twice and `f(1)` three times. Those repeats are the **overlapping subproblems**.

## Step 2 · Memoization (top-down DP)

Same recursion. Add a cache: before computing a state, check whether you already have it; after computing, store it.

The 3-line change:
1. Create `dp` with the size of the state space, filled with `-1` ("not computed").
2. `if (dp[i] != -1) return dp[i];` at the top.
3. `return dp[i] = ...;` at the bottom.

```java
int minCostMemo(int[] h) {
    int[] dp = new int[h.length];
    Arrays.fill(dp, -1);
    return f(h.length - 1, h, dp);
}

int f(int i, int[] h, int[] dp) {
    if (i == 0) return 0;
    if (dp[i] != -1) return dp[i];                          // (2) already solved
    int one = f(i - 1, h, dp) + Math.abs(h[i] - h[i - 1]);
    int two = Integer.MAX_VALUE;
    if (i > 1) two = f(i - 2, h, dp) + Math.abs(h[i] - h[i - 2]);
    return dp[i] = Math.min(one, two);                      // (3) store before returning
}
```

**Time O(n)**: each of the `n` states is solved once with O(1) work. **Space O(n) + O(n)** (dp array + recursion stack).

## Step 3 · Tabulation (bottom-up DP)

Remove the recursion. Fill the same `dp` array with a loop, from the base case up to the answer.

The conversion rules:
1. **Base case → initial values**: `dp[0] = 0`.
2. **Recursion parameter → loop variable**, running in the *opposite* direction of the recursion. The recursion went from `n-1` down to `0`, so the loop goes `1 → n-1`.
3. **Copy the recurrence**, replacing `f(x)` with `dp[x]`.
4. **Answer** = the state the recursion was first called with: `dp[n-1]`.

```java
int minCostTabulation(int[] h) {
    int n = h.length;
    int[] dp = new int[n];
    dp[0] = 0;                                              // 1. base case
    for (int i = 1; i < n; i++) {                           // 2. loop opposite to the recursion
        int one = dp[i - 1] + Math.abs(h[i] - h[i - 1]);    // 3. same recurrence
        int two = Integer.MAX_VALUE;
        if (i > 1) two = dp[i - 2] + Math.abs(h[i] - h[i - 2]);
        dp[i] = Math.min(one, two);
    }
    return dp[n - 1];                                       // 4. answer
}
```

**Time O(n). Space O(n)**, no recursion stack, so no `StackOverflowError` for big `n`.

## Step 4 · Space optimization

Look at the recurrence: `dp[i]` only reads `dp[i-1]` and `dp[i-2]`. Everything older is never used again, so keep **two variables** instead of the array.

```java
int minCostSpaceOptimized(int[] h) {
    int prev2 = 0;  // dp[i-2]
    int prev = 0;   // dp[i-1]   (starts as dp[0])
    for (int i = 1; i < h.length; i++) {
        int one = prev + Math.abs(h[i] - h[i - 1]);
        int two = Integer.MAX_VALUE;
        if (i > 1) two = prev2 + Math.abs(h[i] - h[i - 2]);
        int cur = Math.min(one, two);
        prev2 = prev;                                       // shift the window forward
        prev = cur;
    }
    return prev;
}
```

**Time O(n). Space O(1).**

This trick has several names: **space optimization**, **rolling variables**, or **rolling array** (for 2D tables).
It's what you remembered as "converting it into pointers": you keep a couple of variables (or rows) and slide them forward.

---

## The same 4 steps on a 2D problem: Unique Paths

> Robot in an `m x n` grid, moves only right or down. How many paths from `(0,0)` to `(m-1,n-1)`?

**State:** `f(i, j)` = number of paths from `(0,0)` to `(i, j)`. The last move came from above or from the left.

```java
// 1. Recursion: O(2^(m+n))
int f(int i, int j) {
    if (i == 0 && j == 0) return 1;
    if (i < 0 || j < 0) return 0;               // outside the grid: no path
    return f(i - 1, j) + f(i, j - 1);
}

// 2. Memoization: O(m·n) time, O(m·n) + stack space
int f(int i, int j, int[][] dp) {
    if (i == 0 && j == 0) return 1;
    if (i < 0 || j < 0) return 0;
    if (dp[i][j] != -1) return dp[i][j];
    return dp[i][j] = f(i - 1, j, dp) + f(i, j - 1, dp);
}

// 3. Tabulation: O(m·n) time and space
int uniquePathsTabulation(int m, int n) {
    int[][] dp = new int[m][n];
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (i == 0 && j == 0) { dp[i][j] = 1; continue; }
            int up = i > 0 ? dp[i - 1][j] : 0;
            int left = j > 0 ? dp[i][j - 1] : 0;
            dp[i][j] = up + left;
        }
    }
    return dp[m - 1][n - 1];
}

// 4. Space optimization: row i only reads row i-1 → keep one previous row. O(n) space.
int uniquePathsSpaceOptimized(int m, int n) {
    int[] prev = new int[n];                    // row i-1
    for (int i = 0; i < m; i++) {
        int[] cur = new int[n];                 // row i
        for (int j = 0; j < n; j++) {
            if (i == 0 && j == 0) { cur[j] = 1; continue; }
            int up = i > 0 ? prev[j] : 0;
            int left = j > 0 ? cur[j - 1] : 0;
            cur[j] = up + left;
        }
        prev = cur;                             // slide the window down one row
    }
    return prev[n - 1];
}
```

### Going further: one single 1D array

When `dp[i][j]` depends on `dp[i-1][j]` (directly above) and `dp[i][j-1]` (already updated, to its left), you can even
reuse **one** array: before the update `row[j]` still holds the value from row `i-1`.

```java
int[] row = new int[n];
row[0] = 1;
for (int i = 0; i < m; i++)
    for (int j = 1; j < n; j++)
        row[j] += row[j - 1];    // row[j] (old) = up, row[j-1] (new) = left
return row[n - 1];
```

The same trick is used in **0/1 knapsack**, where you loop the capacity **backwards** so you read the old row's values
before overwriting them. See [`04-subsequences-and-knapsack.md`](04-subsequences-and-knapsack.md).

---

## Conversion cheat sheet

| From | To | What changes |
|---|---|---|
| Recursion | Memoization | Add `dp` filled with `-1`; check it at the top; store at the bottom |
| Memoization | Tabulation | Base cases → initial values; parameters → nested loops (opposite direction); `f(...)` → `dp[...]`; watch the out-of-bounds checks |
| Tabulation | Space optimized | If `dp[i]` uses only `dp[i-1]` (and `dp[i-2]`): keep variables. If row `i` uses only row `i-1`: keep `prev` and `cur` arrays |

### When can't you space-optimize?
- When a state reads from **far back** (e.g. Frog Jump with K reads the last `k` values: you can keep a window of `k`, but no O(1)).
- When you need the **full table afterwards** to reconstruct the answer (e.g. *print* the LCS string, not just its length).
- Interval DP (`f(i, j)` over ranges) usually needs the whole 2D table.

### Tabulation loop direction, in one line
**Loop so that every value a state reads is already filled in.** If the recursion calls `f(i-1)`, loop `i` upwards.
If it calls `f(i+1)` (e.g. "from index i to the end"), loop `i` downwards.
