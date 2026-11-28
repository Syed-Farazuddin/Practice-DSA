# Day 3 · Hints · Subsequences & knapsack

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Subset Sum · [`Q1_SubsetSum.java`](../solve/day03/Q1_SubsetSum.java)

<details><summary>Hint 1 · Nudge</summary>

For each element you make one yes/no decision. What do you need to remember after deciding the first `i` elements?
Just the index? Or something more?
</details>

<details><summary>Hint 2 · Approach</summary>

State = `(index, remaining target)`. Take the element (target shrinks) or skip it. Approach:
**DP-3 · 0/1 knapsack (pick / not pick with a target)**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i, t) = f(i-1, t) || (arr[i] <= t && f(i-1, t - arr[i]))`. Base: `t == 0` → true; `i == 0` → `arr[0] == t`.
Step 4: one `boolean[target+1]`, loop `t` from high to low.
</details>

---

## Q2 · Partition Equal Subset Sum · [`Q2_PartitionEqualSubsetSum.java`](../solve/day03/Q2_PartitionEqualSubsetSum.java)

<details><summary>Hint 1 · Nudge</summary>

If the two halves are equal, what must each half sum to?
</details>

<details><summary>Hint 2 · Approach</summary>

Each half is `total / 2`. Find one subset with that sum and the rest automatically forms the other half.
It's Q1 with a computed target. **DP-3**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Odd total → `false` immediately. Otherwise `subsetSum(nums, total / 2)`.
</details>

---

## Q3 · Target Sum · [`Q3_TargetSum.java`](../solve/day03/Q3_TargetSum.java)

<details><summary>Hint 1 · Nudge</summary>

Split the numbers into a `+` group `P` and a `-` group `N`. You know `P - N`. What else do you know about `P` and `N`?
</details>

<details><summary>Hint 2 · Approach</summary>

`P + N = total` and `P - N = target`, so `P = (total + target) / 2`. Now it's **counting** subsets with that sum.
**DP-3**, counting version (`+` instead of `||`).
</details>

<details><summary>Hint 3 · Almost there</summary>

If `total + target` is odd or `|target| > total` → 0. Count with `f(i, t) = f(i-1, t) + f(i-1, t - nums[i])`.
Careful with zeros: base case `f(0, 0)` is `2` when `nums[0] == 0` (+0 and -0 are two different ways).
</details>

---

## Q4 · Coin Change · [`Q4_CoinChange.java`](../solve/day03/Q4_CoinChange.java)

<details><summary>Hint 1 · Nudge</summary>

What's different from Subset Sum? How many times can you use each coin?
</details>

<details><summary>Hint 2 · Approach</summary>

Unlimited copies. So after taking coin `i` you stay on `i`, you don't move to `i-1`. You want the min number of coins.
**DP-4 · unbounded knapsack**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i, t) = min(f(i-1, t), 1 + f(i, t - coins[i]))`. Base at `i == 0`: `t % coins[0] == 0 ? t / coins[0] : INF`.
1D version: `dp[t] = min(dp[t], 1 + dp[t - c])`, looping `t` **upward** (that's what allows reuse). Return `-1` if `INF`.
</details>

---

## Q5 · Coin Change II · [`Q5_CoinChangeII.java`](../solve/day03/Q5_CoinChangeII.java)

<details><summary>Hint 1 · Nudge</summary>

Same coins, same reuse. You want the number of ways now. What replaces `min` and `1 +`?
</details>

<details><summary>Hint 2 · Approach</summary>

**DP-4**, counting version: add the "skip" count and the "take (stay on i)" count.
</details>

<details><summary>Hint 3 · Almost there</summary>

`dp[0] = 1`; for each coin (outer loop!) for `t` from `coin` to `amount`: `dp[t] += dp[t - coin]`. Coins outside,
amounts inside counts combinations; swapping the loops counts permutations (wrong answer).
</details>
