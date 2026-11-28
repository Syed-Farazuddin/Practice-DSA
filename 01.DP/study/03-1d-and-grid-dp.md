# 1D DP and DP on Grids

## 1D DP: one index

The state is a single index: `f(i)` = answer for the first `i` items (or for stair `i`, house `i`, day `i`).

### Pattern A · "From the last 1 or 2 steps" (Climbing Stairs, Frog Jump)

```
f(i) = combine( f(i-1), f(i-2) )
```

| Problem | Recurrence |
|---|---|
| Climbing Stairs (count ways) | `f(i) = f(i-1) + f(i-2)`, `f(0) = f(1) = 1` |
| Frog Jump (min cost) | `f(i) = min(f(i-1) + |h[i]-h[i-1]|, f(i-2) + |h[i]-h[i-2]|)` |
| Frog Jump with K | `f(i) = min over j in 1..k of f(i-j) + |h[i]-h[i-j]|` → O(n·k) |

**Count ways → add. Min/max cost → min/max.** That's the only difference.

### Pattern B · Pick / not pick (House Robber)

At each index you either **take** the item (and accept a constraint, here: skip the neighbour) or **skip** it.

```
f(i) = max( nums[i] + f(i-2),    // pick house i → can't pick i-1
            0       + f(i-1) )   // don't pick house i
f(0) = nums[0],  f(-1) = 0
```

```java
int rob(int[] nums) {
    int prev2 = 0, prev = 0;          // f(i-2), f(i-1)
    for (int x : nums) {
        int cur = Math.max(x + prev2, prev);
        prev2 = prev;
        prev = cur;
    }
    return prev;
}
```

**House Robber II (circle):** the first and last houses can't both be robbed, so solve two linear problems:
`max(rob(nums[0..n-2]), rob(nums[1..n-1]))`. Watch the `n == 1` case.

"Pick / not pick" is the **most reused idea in all of DP**: subsequences, knapsack, stocks and more are built on it.

---

## DP on grids: two indices

The state is a cell: `f(i, j)`. Moves are usually only **right/down** (so there are no cycles and DP works).

### Pattern C · Count paths (Unique Paths, Unique Paths II)

```
f(i, j) = f(i-1, j) + f(i, j-1)
f(0, 0) = 1
f(out of grid) = 0
f(obstacle) = 0
```

### Pattern D · Min/max path sum (Minimum Path Sum)

```
f(i, j) = grid[i][j] + min( f(i-1, j), f(i, j-1) )
f(0, 0) = grid[0][0]
f(out of grid) = +infinity   ← NOT 0, or the out-of-grid path would win the min
```

Use `(int) 1e9` as infinity, not `Integer.MAX_VALUE`, so that adding to it doesn't overflow.

### Pattern E · Fixed start, variable end (Triangle)

You start at the top cell but can finish at **any** cell of the last row.

- **Recursion from the top** is natural: `f(i, j) = triangle[i][j] + min(f(i+1, j), f(i+1, j+1))`, base case: the last row returns its own value. Answer `f(0, 0)`.
- **Tabulation goes bottom-up**: start from the last row and move up. The answer ends up in `dp[0][0]`. No need to take a min over the last row.

### Pattern F · Variable start, variable end (Minimum Falling Path Sum)

You can start at any column in row 0 and end at any column in the last row.

```
f(i, j) = matrix[i][j] + min( f(i-1, j-1), f(i-1, j), f(i-1, j+1) )
answer  = min over j of f(n-1, j)
```

Tabulation: fill row 0 = `matrix[0]`, then each row from the one above. Space-optimize with `prev` / `cur` rows.

### Pattern G · Two walkers at once (Cherry Pickup II, in good_to_practice)

Two robots move down together, so the state holds both columns: `f(row, col1, col2)`, with 3 × 3 = 9 move combinations per step.
If both stand on the same cell, count its cherries once. This is **3D DP**; space-optimize to two 2D layers.

---

## Grid DP checklist

1. Can moves go in all 4 directions? Then it's a **graph** problem (BFS/Dijkstra), not plain DP, because the states would form cycles.
2. Out-of-grid value: `0` for counting, `±infinity` for min/max.
3. Obstacles: return 0 / infinity for them.
4. Space: row `i` uses only row `i-1` → `O(cols)` space.
