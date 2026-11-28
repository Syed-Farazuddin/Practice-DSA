# Advanced DP: on Trees, Bitmasks, Digits and Graphs

## DP on trees

The subproblems are **subtrees**. Do a postorder DFS: compute the children's answers, then combine them at the
node. When a node has to choose (take / skip, camera / no camera), **return several values** per subtree.

### House Robber III: return a pair

```java
int rob(TreeNode root) {
    int[] r = dfs(root);
    return Math.max(r[0], r[1]);
}

// returns {best if I rob this node, best if I skip this node}
int[] dfs(TreeNode node) {
    if (node == null) return new int[] {0, 0};
    int[] l = dfs(node.left), r = dfs(node.right);
    int robIt = node.val + l[1] + r[1];                          // children must be skipped
    int skipIt = Math.max(l[0], l[1]) + Math.max(r[0], r[1]);    // children are free
    return new int[] {robIt, skipIt};
}
```

### Binary Tree Maximum Path Sum: return one value, update a global

Each call **returns** the best path going *down* from this node (one side only), but **updates the answer** with the
path that bends here (`left + node + right`). Clamp negative branches to 0.

### Rerooting (Sum of Distances in Tree)

Compute the answer for one root with a DFS, then a second DFS moves the root to each child in O(1):
`ans[child] = ans[parent] - size[child] + (n - size[child])`.

## Bitmask DP

Use it when **n is small (≤ 20)** and the state is "**which items have been used**". Encode that set as an
integer: bit `i` is 1 if item `i` is used.

| Operation | Code |
|---|---|
| Is item `i` used? | `(mask >> i & 1) == 1` |
| Use item `i` | `mask | (1 << i)` |
| All used | `mask == (1 << n) - 1` |
| How many used | `Integer.bitCount(mask)` |

### Assignment pattern (Minimum XOR Sum, TSP-like)

`dp[mask]` = best cost after assigning the first `bitCount(mask)` items of array A to the items of B in `mask`.

```java
int[] dp = new int[1 << n];
Arrays.fill(dp, Integer.MAX_VALUE);
dp[0] = 0;
for (int mask = 0; mask < (1 << n); mask++) {
    if (dp[mask] == Integer.MAX_VALUE) continue;
    int i = Integer.bitCount(mask);              // next item of A to assign
    if (i == n) continue;
    for (int j = 0; j < n; j++)
        if ((mask >> j & 1) == 0)
            dp[mask | 1 << j] = Math.min(dp[mask | 1 << j], dp[mask] + cost(i, j));
}
return dp[(1 << n) - 1];
```

O(2ⁿ · n). Also used in: Partition to K Equal Sum Subsets, Shortest Path Visiting All Nodes (BFS over `(node, mask)`),
Travelling Salesman (`dp[mask][last]`).

## Digit DP

"Count numbers in `[0, n]` with some property of their digits" (Number of Digit One, numbers without repeated digits ...).

State: `f(pos, tight, ...extra)`:
- `pos`: which digit of `n` we're placing (left to right),
- `tight`: are we still equal to `n`'s prefix? If yes, the current digit can go at most up to `n`'s digit; otherwise 0..9,
- extra: whatever the property needs (count of ones so far, mask of used digits, a "started" flag for leading zeros).

```java
int count(int pos, boolean tight, int ones) {
    if (pos == digits.length) return ones;
    if (!tight && memo[pos][ones] != -1) return memo[pos][ones];
    int limit = tight ? digits[pos] : 9, total = 0;
    for (int d = 0; d <= limit; d++)
        total += count(pos + 1, tight && d == limit, ones + (d == 1 ? 1 : 0));
    if (!tight) memo[pos][ones] = total;
    return total;
}
```

## DP on graphs: DFS + memo

If the graph has **no cycles** in the direction you move (a DAG), DFS + memo is DP.
**Longest Increasing Path in a Matrix:** moving only to bigger values can never loop back, so
`f(cell) = 1 + max f(neighbour with a bigger value)`, memoised. No visited array needed.

If the graph **has cycles**, DP doesn't work directly; use BFS / Dijkstra (see `02.Graphs/study`).
