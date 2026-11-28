# Partition DP and Interval DP

## How to spot it

- "Solve the problem on a **range** `[i..j]`, and the answer depends on **where you split** it."
- The order of operations matters: matrix multiplication order, which balloon bursts first, where to cut.
- The input size is small (n ≤ 500): O(n³) is expected.

## Template: Matrix Chain Multiplication (MCM)

> `arr` describes matrices `A1..An-1`, `Ai` is `arr[i-1] x arr[i]`. Minimum scalar multiplications to multiply all?

**State:** `f(i, j)` = min cost to multiply matrices `i..j`.

```
f(i, j) = min over k in [i, j-1] of:  f(i, k) + f(k+1, j) + arr[i-1] * arr[k] * arr[j]
f(i, i) = 0
answer  = f(1, n-1)
```

The three rules of partition DP:
1. Start with the **whole range**: `f(start, end)`.
2. Try **every split point** `k` in the range.
3. Combine the two halves + the cost of the split, take the best.

### Tabulation order: by range length

`f(i, j)` needs **shorter** ranges, so loop `i` **from the end** (and `j` from `i+1` up), or loop over the length:

```java
int[][] dp = new int[n][n];                 // dp[i][i] = 0
for (int i = n - 1; i >= 1; i--)
    for (int j = i + 1; j < n; j++) {
        int best = Integer.MAX_VALUE;
        for (int k = i; k < j; k++)
            best = Math.min(best, dp[i][k] + dp[k + 1][j] + arr[i - 1] * arr[k] * arr[j]);
        dp[i][j] = best;
    }
return dp[1][n - 1];
```

## Minimum Cost to Cut a Stick

Sort `cuts`, add `0` and `n` at the ends: `c = [0, cuts..., n]`.
`f(i, j)` = min cost to make every cut strictly between `c[i]` and `c[j]`.

```
f(i, j) = min over k in (i, j) of  (c[j] - c[i]) + f(i, k) + f(k, j)
f(i, i+1) = 0                      // no cut in between
```

## Burst Balloons: think about the LAST one

If you choose which balloon bursts **first**, its neighbours change and the subproblems aren't independent.
Choose which balloon in `(i, j)` bursts **last** instead: at that moment its neighbours are exactly `i` and `j`.

Pad: `a = [1, nums..., 1]`.

```
f(i, j) = max over k in (i, j) of  a[i] * a[k] * a[j] + f(i, k) + f(k, j)
f(i, i+1) = 0
answer  = f(0, n+1)
```

## Front partition: Palindrome Partitioning II

Not every partition problem needs `f(i, j)`. Here a 1D state is enough:

**`f(i)` = min number of palindromic pieces for `s[i..]`.**

```
f(i) = min over j >= i where s[i..j] is a palindrome of  1 + f(j+1)
f(n) = 0
answer = f(0) - 1      // pieces - 1 = cuts
```

Precompute `isPal[i][j]` in O(n²) (`isPal[i][j] = s[i]==s[j] && (j - i < 2 || isPal[i+1][j-1])`) so the total is O(n²).

## Maximal Square (2D, not interval, but a classic in this group)

`side(i, j)` = side of the largest all-ones square whose **bottom-right** corner is `(i, j)`.

```
side(i, j) = matrix[i][j] == '1' ? 1 + min(side(i-1, j), side(i, j-1), side(i-1, j-1)) : 0
answer = (max side)²
```

## Checklist

- Write `f(i, j)` and the meaning of `i` and `j` (inclusive? exclusive?).
- Base case: the smallest range (single element or empty).
- Every split `k`: is it `[i..k] + [k+1..j]` or `(i..k) + (k..j)`? Draw it.
- Tabulation: compute shorter ranges first.
