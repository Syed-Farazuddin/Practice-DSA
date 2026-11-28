# Day 2 · Hints · DP on grids

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Unique Paths · [`Q1_UniquePaths.java`](../solve/day02/Q1_UniquePaths.java)

<details><summary>Hint 1 · Nudge</summary>

You can only move right or down. So to stand on cell `(i, j)`, which two cells could you have just come from?
</details>

<details><summary>Hint 2 · Approach</summary>

Two indices now: `f(i, j)` = ways to reach `(i, j)`. Add the ways from above and from the left. Approach:
**DP-2 · grid DP**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(0, 0) = 1`, out of grid = `0`, `f(i, j) = f(i-1, j) + f(i, j-1)`. Step 4: one `int[n]` row, updated left to right
(`row[j] += row[j-1]`).
</details>

---

## Q2 · Unique Paths II · [`Q2_UniquePathsII.java`](../solve/day02/Q2_UniquePathsII.java)

<details><summary>Hint 1 · Nudge</summary>

How many ways are there to stand **on** a rock?
</details>

<details><summary>Hint 2 · Approach</summary>

Exactly Q1, plus one extra base case: an obstacle cell contributes `0`. **DP-2**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Check the obstacle **before** the start-cell base case, or a rock on `(0, 0)` gives `1` instead of `0`.
</details>

---

## Q3 · Minimum Path Sum · [`Q3_MinimumPathSum.java`](../solve/day02/Q3_MinimumPathSum.java)

<details><summary>Hint 1 · Nudge</summary>

Same moves as Unique Paths. What changes when you want the cheapest path instead of counting paths?
</details>

<details><summary>Hint 2 · Approach</summary>

`+` becomes `min`, and you pay for the cell you stand on. **DP-2** with min.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i, j) = grid[i][j] + min(f(i-1, j), f(i, j-1))`. Out of grid = a huge value (use `1e9`, not
`Integer.MAX_VALUE`, which overflows when you add to it).
</details>

---

## Q4 · Triangle · [`Q4_Triangle.java`](../solve/day02/Q4_Triangle.java)

<details><summary>Hint 1 · Nudge</summary>

The top is fixed but the bottom is not: you can finish on any cell of the last row. Which end is easier to start from?
</details>

<details><summary>Hint 2 · Approach</summary>

Define `f(i, j)` = cheapest path **from** `(i, j)` down to the bottom. Then the answer is `f(0, 0)`, and the variable
end becomes your base case. **DP-2**, fixed start / variable end.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i, j) = tri[i][j] + min(f(i+1, j), f(i+1, j+1))`. Base: last row = its own values. Tabulate from the bottom row
upward; one row array is enough.
</details>

---

## Q5 · Minimum Falling Path Sum · [`Q5_MinimumFallingPathSum.java`](../solve/day02/Q5_MinimumFallingPathSum.java)

<details><summary>Hint 1 · Nudge</summary>

Now both the start and the end are free. If you fix the start column, does it become a problem you've already solved?
</details>

<details><summary>Hint 2 · Approach</summary>

Three moves down: straight, down-left, down-right. Compute `f` for every start column of row 0 and take the min.
Bottom-up, every cell of row `i` reads three cells of row `i-1`. **DP-2**, variable start + variable end.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i, j) = m[i][j] + min(f(i-1, j-1), f(i-1, j), f(i-1, j+1))` (skip out-of-range columns). Answer = min of the last
row. Recursion from every start is `O(3^n)`, so memo/tabulation is required here.
</details>
