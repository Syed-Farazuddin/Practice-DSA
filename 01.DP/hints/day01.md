# Day 1 · Hints · 1D DP

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Climbing Stairs · [`Q1_ClimbingStairs.java`](../solve/day01/Q1_ClimbingStairs.java)

<details><summary>Hint 1 · Nudge</summary>

You are standing on step `n`. What was the very last move you made to get here? How many options were there?
</details>

<details><summary>Hint 2 · Approach</summary>

The last move was either a 1-step (from `n-1`) or a 2-step (from `n-2`). Every way to reach `n` is a way to reach
one of those, plus one move. Approach: **DP-1 · linear 1D recurrence**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`ways(n) = ways(n-1) + ways(n-2)`, with `ways(0) = 1`, `ways(1) = 1`. It's Fibonacci. Space-optimized: two variables
`prev2, prev1`.
</details>

---

## Q2 · Frog Jump · [`Q2_FrogJump.java`](../solve/day01/Q2_FrogJump.java)

<details><summary>Hint 1 · Nudge</summary>

Same picture as Climbing Stairs, but now you want the **cheapest** way, not the number of ways. What replaces the `+`?
</details>

<details><summary>Hint 2 · Approach</summary>

`f(i)` = min cost to reach stair `i`. You arrived from `i-1` or `i-2`; each arrival adds the cost of that jump.
Approach: **DP-1**, with `min` instead of `+`.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(0) = 0`. `f(i) = min(f(i-1) + |h[i]-h[i-1]|, f(i-2) + |h[i]-h[i-2]|)`, and only take the second option when `i > 1`.
</details>

---

## Q3 · Frog Jump with K Distances · [`Q3_FrogJumpK.java`](../solve/day01/Q3_FrogJumpK.java)

<details><summary>Hint 1 · Nudge</summary>

In Frog Jump you had 2 previous stairs to come from. How many do you have now?
</details>

<details><summary>Hint 2 · Approach</summary>

Replace the two fixed options with a loop over `j = 1..k`. Approach: **DP-1** with a loop of choices.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i) = min over j in 1..k, i-j >= 0 of f(i-j) + |h[i]-h[i-j]|`. Time `O(n·k)`. For step 4 you'd need the last `k`
values, so a rolling window of size `k` (or just say why the full array is fine).
</details>

---

## Q4 · House Robber · [`Q4_HouseRobber.java`](../solve/day01/Q4_HouseRobber.java)

<details><summary>Hint 1 · Nudge</summary>

Look at the last house only. You have exactly two choices for it. What does each choice forbid?
</details>

<details><summary>Hint 2 · Approach</summary>

**Pick / not pick.** Pick house `i` → you can't use `i-1`, jump to `i-2`. Skip it → go to `i-1`. Approach:
**DP-1 · pick / not pick**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i) = max(nums[i] + f(i-2), f(i-1))`, `f(0) = nums[0]`, `f(negative) = 0`. Two variables are enough.
</details>

---

## Q5 · House Robber II · [`Q5_HouseRobberII.java`](../solve/day01/Q5_HouseRobberII.java)

<details><summary>Hint 1 · Nudge</summary>

The only new rule: first and last houses are neighbours. Can an answer ever contain **both** of them?
</details>

<details><summary>Hint 2 · Approach</summary>

No. So every answer either excludes the first house or excludes the last one. Each case is a straight line again,
which is just Q4. Approach: **DP-1** + **break the circle**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`max(rob(nums[0..n-2]), rob(nums[1..n-1]))`. Edge case: `n == 1` → `nums[0]` (both ranges would be empty).
</details>
