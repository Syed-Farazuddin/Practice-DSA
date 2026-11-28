# Stocks (State-Machine DP) and LIS

## Stock problems = state machine

Every stock problem is: **on day `i`, am I holding a share or not?** Plus extra state when there's a limit.

```
f(i, holding):
    if holding:     max( f(i+1, 1),                  // keep holding
                         prices[i] + f(i+1, 0) )      // sell today
    if not holding: max( f(i+1, 0),                  // stay out
                         -prices[i] + f(i+1, 1) )     // buy today
f(n, any) = 0
answer = f(0, 0)
```

| Variant | Change to the template |
|---|---|
| I: one transaction | Easier: track the minimum price so far; profit = `price - minSoFar` |
| II: unlimited | The template above as is |
| III / IV: at most `k` transactions | Add `cap`: `f(i, holding, cap)`. Selling does `cap - 1`. `cap == 0` → 0 |
| With cooldown | Selling goes to `f(i+2, 0)` instead of `f(i+1, 0)` |
| With fee | Selling earns `prices[i] - fee` |

Space-optimized II:

```java
int hold = Integer.MIN_VALUE / 2, free = 0;   // best profit if holding / not holding after today
for (int p : prices) {
    int newHold = Math.max(hold, free - p);
    int newFree = Math.max(free, hold + p);
    hold = newHold;
    free = newFree;
}
return free;
```

For **k transactions**, keep arrays `hold[c]`, `free[c]` for `c = 0..k`. If `k >= n / 2`, it's the unlimited case.

---

## Longest Increasing Subsequence (LIS)

### O(n²) DP

**`dp[i]` = length of the longest increasing subsequence ending at index `i`.**

```java
int[] dp = new int[n];
Arrays.fill(dp, 1);
int best = 1;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < i; j++)
        if (nums[j] < nums[i]) dp[i] = Math.max(dp[i], dp[j] + 1);
    best = Math.max(best, dp[i]);
}
```

To **print** the LIS, also store `parent[i] = j` for the best `j` and walk back from the best `i`.

### O(n log n) with binary search (patience sorting)

Keep `tails`: `tails[len]` = the smallest possible tail of an increasing subsequence of length `len + 1`.
For each number, replace the first tail `>= x` (or append if `x` is bigger than all tails).

```java
List<Integer> tails = new ArrayList<>();
for (int x : nums) {
    int lo = 0, hi = tails.size();
    while (lo < hi) {                       // lower bound: first tail >= x
        int mid = (lo + hi) / 2;
        if (tails.get(mid) < x) lo = mid + 1; else hi = mid;
    }
    if (lo == tails.size()) tails.add(x); else tails.set(lo, x);
}
return tails.size();
```

`tails` is **not** an actual subsequence. Only its length is meaningful.

### The LIS family

| Problem | Trick |
|---|---|
| Russian Doll Envelopes | Sort by width ascending, **height descending for equal widths**, then LIS on heights (the descending tie-break stops two envelopes of the same width from nesting) |
| Longest Divisible Subset | Sort; `nums[i] % nums[j] == 0` instead of `<`; print with parent pointers |
| Number of LIS | Keep `count[i]` next to `dp[i]` |
| Longest Bitonic Subsequence | LIS from the left + LIS from the right − 1 |
| Longest String Chain | Sort by length; predecessor = remove one character |
