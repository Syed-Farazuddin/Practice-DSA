# Day 18 · Ability · Heights, paths & LCA

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Balanced Binary Tree | T-3 · return height, `-1` sentinel | start |
| Q2 | Diameter | T-3 · return height, update a global answer | ➕ return value ≠ answer |
| Q3 | Right Side View | T-2 BFS (or depth-tracking DFS) | 🔀 views by level |
| Q4 | LCA of a Binary Tree | T-5 · LCA | 🔀 return "found" nodes up |
| Q5 | Path Sum III | T-7 · prefix sums + HashMap on the path | 🔀 needs prefix-sum counting |
| Q6 | All Nodes Distance K | T-6 · parent map + BFS | 🔀 tree → undirected graph |

Q4, Q5, Q6 are three unrelated ideas. Getting stuck after Q3 doesn't mean you're weak at trees; each one is a new tool.

---

## Solved Q1 → unlock Q2

- **What's new:** the value you **return** (height) is not the **answer** (diameter). The answer lives in a field updated at every node.
- **Learn:** [`study/04-tree-patterns.md`](../study/04-tree-patterns.md) · "Pattern 1 · Return a value up".
- **Bridge drill:** in your height function, add one line that records `left + right` in a field `best`.
- **Retry with:** "Longest path bending at this node = leftHeight + rightHeight."

## Solved Q2 → unlock Q3 🔀

- **What's new:** "views" = something per level. BFS gives levels directly.
- **Learn:** [`study/02-traversals.md`](../study/02-traversals.md) · "Vertical traversal and the other views".
- **Bridge drill:** in your Day 17 level order, keep only the last value of each level.
- **Retry with:** "Last node of every BFS level."

## Solved Q3 → unlock Q4 🔀

- **What's new:** returning a **node** (found `p`/`q` or null) and deciding at the first node where both sides report.
- **Learn:** `study/04-tree-patterns.md` · "Pattern 3 · Lowest Common Ancestor (LCA)".
- **Bridge drill:** draw a tree, pick `p`, `q`, and write what every node returns, bottom-up.
- **Retry with:** "If both children found something, I'm the LCA."

## Solved Q4 → unlock Q5 🔀

- **What's new:** prefix sums + HashMap counting (from arrays), plus **removing** the count on the way back up (backtracking).
- **Learn:** `study/04-tree-patterns.md` · "Pattern 2 · Pass information down", and
  [`10.Arrays-Hashing/study/01-hashing-and-prefix-sums.md`](../../10.Arrays-Hashing/study/01-hashing-and-prefix-sums.md) · "Prefix sums". Solving
  [`10.Arrays-Hashing/solve/day26/Q6_SubarraySumEqualsK.java`](../../10.Arrays-Hashing/solve/day26/Q6_SubarraySumEqualsK.java) first is the best bridge.
- **Bridge drill:** solve Subarray Sum Equals K on `[1, 1, 1]`, k = 2 by hand with the map.
- **Retry with:** "Each root-to-node path is an array; the map holds that path's prefix sums only."

## Solved Q5 → unlock Q6 🔀

- **What's new:** treat the tree as an **undirected graph** by adding parent links, then plain BFS.
- **Learn:** `study/04-tree-patterns.md` · "Pattern 4 · Treat the tree as a graph", and [`02.Graphs/study/02-traversals-bfs-dfs.md`](../../02.Graphs/study/02-traversals-bfs-dfs.md) · "BFS".
- **Bridge drill:** write a DFS that fills `Map<TreeNode, TreeNode> parent`.
- **Retry with:** "Neighbours = left, right, parent. BFS `k` levels from target."
