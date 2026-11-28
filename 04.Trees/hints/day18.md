# Day 18 · Hints · Heights, paths & LCA

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Balanced Binary Tree · [`Q1_BalancedBinaryTree.java`](../solve/day18/Q1_BalancedBinaryTree.java)

<details><summary>Hint 1 · Nudge</summary>

Calling `height()` from every node is `O(n²)`. Your height function already visits every subtree. Can it report "unbalanced" at the same time?
</details>

<details><summary>Hint 2 · Approach</summary>

Return the height, or a special value `-1` meaning "already unbalanced". **T-3 · return a value up** (with a sentinel).
</details>

<details><summary>Hint 3 · Almost there</summary>

`l = h(left)`, if `-1` return `-1`; same for `r`; `if |l - r| > 1` return `-1`; else `1 + max(l, r)`. Balanced if `h(root) != -1`.
</details>

---

## Q2 · Diameter of Binary Tree · [`Q2_DiameterOfBinaryTree.java`](../solve/day18/Q2_DiameterOfBinaryTree.java)

<details><summary>Hint 1 · Nudge</summary>

The longest path has a highest node where it "bends". If the path bends at node `x`, how long is it?
</details>

<details><summary>Hint 2 · Approach</summary>

`height(x.left) + height(x.right)` edges. Compute heights, and at each node update a global best. **T-3**: the returned value (height) differs from the answer (diameter).
</details>

<details><summary>Hint 3 · Almost there</summary>

`int h(node)`: null → 0; `l, r` = children; `best = max(best, l + r)`; return `1 + max(l, r)`.
</details>

---

## Q3 · Binary Tree Right Side View · [`Q3_BinaryTreeRightSideView.java`](../solve/day18/Q3_BinaryTreeRightSideView.java)

<details><summary>Hint 1 · Nudge</summary>

Which node do you see from the right on each level?
</details>

<details><summary>Hint 2 · Approach</summary>

The last node of each level: level-order BFS (**T-2**). Or DFS visiting right before left, taking the first node at each new depth.
</details>

<details><summary>Hint 3 · Almost there</summary>

DFS: `if (depth == result.size()) result.add(node.val); dfs(right, d+1); dfs(left, d+1);`.
</details>

---

## Q4 · Lowest Common Ancestor of a Binary Tree · [`Q4_LowestCommonAncestorOfABinaryTree.java`](../solve/day18/Q4_LowestCommonAncestorOfABinaryTree.java)

<details><summary>Hint 1 · Nudge</summary>

Ask each subtree: "do you contain `p` or `q`?" At which node do the answers first come from **both** sides?
</details>

<details><summary>Hint 2 · Approach</summary>

Return the found node (or null) up the tree. The first node where both children return non-null is the LCA. **T-5 · LCA**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`null` or `p` or `q` → return root. `l = lca(left)`, `r = lca(right)`. Both non-null → root. Else whichever is non-null.
</details>

---

## Q5 · Path Sum III · [`Q5_PathSumIII.java`](../solve/day18/Q5_PathSumIII.java)

<details><summary>Hint 1 · Nudge</summary>

A downward path from `a` to `b` has sum `prefix(b) - prefix(parent of a)`, where prefix = sum from root. Have you seen "count subarrays with sum k" with prefix sums?
</details>

<details><summary>Hint 2 · Approach</summary>

Subarray Sum Equals K on the root-to-node path: a HashMap of prefix-sum counts along the current path. **T-7 · prefix sums on a path**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Seed `{0: 1}`. At a node: `sum += val`; `count += map.get(sum - target)`; `map[sum]++`; recurse; `map[sum]--` (backtrack). Use `long` sums.
</details>

---

## Q6 · All Nodes Distance K in Binary Tree · [`Q6_AllNodesDistanceKInBinaryTree.java`](../solve/day18/Q6_AllNodesDistanceKInBinaryTree.java)

<details><summary>Hint 1 · Nudge</summary>

Nodes at distance `k` can be above the target, not just below. A tree node can't go up... unless you give it a way to.
</details>

<details><summary>Hint 2 · Approach</summary>

Record each node's parent (one DFS), then the tree is an undirected graph: BFS from `target` for `k` levels. **T-6 · tree as graph**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`Map<TreeNode, TreeNode> parent`. BFS neighbours = left, right, parent. `Set<TreeNode> seen`. After `k` levels, the queue holds the answer.
</details>
