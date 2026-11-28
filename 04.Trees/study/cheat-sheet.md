# Trees Cheat Sheet

## First question for every tree problem

**What does my recursive function return to the parent, and what does it receive from it?**

| Need | Direction | Traversal |
|---|---|---|
| Answer depends on children (height, sums, balance, DP) | return up | postorder |
| Answer depends on ancestors (bounds, path so far) | pass down | preorder |
| Levels, views, nearest, minimum depth | level by level | BFS |
| BST in sorted order | — | inorder |
| Need to go up the tree | parent map + BFS | graph |

## Templates in one line each

| Problem | Core |
|---|---|
| Max depth | `1 + max(depth(l), depth(r))` |
| Balanced | height or `-1` |
| Diameter | return height, record `l + r` |
| Max path sum | return `node + max(0, l, r)`, record `node + max(0,l) + max(0,r)` |
| LCA | `null`/p/q → return it; both sides non-null → root |
| LCA in BST | both smaller → left, both larger → right, else root |
| Validate BST | bounds `(low, high)` with `long` |
| Kth smallest in BST | iterative inorder, stop at k |
| Build from pre + in | `pre[0]` root, split by its inorder index (HashMap) |
| Serialize | preorder with `#` for null |
| Right side view | last node of each BFS level |
| Path Sum III | prefix sums + HashMap, backtrack on return |
| Distance K | parent map, then BFS |
| Trie | `Node[26] next; boolean isEnd` |
| Range sum with updates | Fenwick (`i & -i`) or segment tree |

## Complexity

- Every traversal: **O(n)** time.
- Space: **O(h)** for recursion (h = height: log n balanced, n skewed), **O(w)** for BFS (w = max width ≤ n/2).
- BST operations: **O(h)**.

## Edge cases

- Empty tree (`root == null`).
- Single node.
- Skewed tree (recursion depth n).
- Negative values (Max Path Sum: don't start the best at 0).
- Duplicate values in a "BST" (check whether `<` or `<=` is allowed).
- `Integer.MIN_VALUE` / `MAX_VALUE` as node values (Validate BST).
