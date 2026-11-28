# Day 19 · Ability · BSTs & construction

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Search in a BST | T-8 · go one way | start |
| Q2 | Validate BST | T-4 · pass bounds down | 🔀 information flows top-down |
| Q3 | Kth Smallest in a BST | T-9 · inorder is sorted | 🔀 traversal order = sorted order |
| Q4 | LCA of a BST | T-8 · walk until p and q split | ➕ (of Q1) BST navigation |
| Q5 | Construct from Preorder + Inorder | T-10 · root splits inorder | 🔀 build a tree |
| Q6 | BST Iterator | T-9 · iterative inorder, paused | ➕ (of Q3) stack as state |

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** passing a **range** down from ancestors (top-down), not just looking at children.
- **Learn:** [`study/03-binary-search-trees.md`](../study/03-binary-search-trees.md) · "Validate a BST: pass bounds down", and [`study/04-tree-patterns.md`](../study/04-tree-patterns.md) · "Pattern 2".
- **Bridge drill:** draw `[5,4,6,null,null,3,7]`. Check parent-child only: passes. Check with bounds: 3 fails `(5, 6)`.
- **Retry with:** "Each node gets `(lo, hi)` from above."

## Solved Q2 → unlock Q3 🔀

- **What's new:** inorder of a BST visits values in **sorted order**.
- **Learn:** `study/03-binary-search-trees.md` · "Common BST techniques".
- **Bridge drill:** write the inorder of a 5-node BST you draw. Is it sorted? Always.
- **Retry with:** "Iterative inorder, stop at the kth pop."

## Solved Q3 → unlock Q4

- **What's new:** nothing beyond Q1. Both targets on the same side → go there; otherwise stop.
- **Learn:** `study/03-binary-search-trees.md` · "Search".
- **Bridge drill:** write the 3 cases as if/else on paper before coding.
- **Retry with:** "Walk down until `p` and `q` go different ways."

## Solved Q4 → unlock Q5 🔀

- **What's new:** using two traversals together: preorder gives roots in order, inorder gives sizes of the left/right parts.
- **Learn:** `study/04-tree-patterns.md` · "Pattern 5 · Build a tree from traversals".
- **Bridge drill:** by hand: pre `[3,9,20,15,7]`, in `[9,3,15,20,7]`. Root 3; inorder left `[9]`, right `[15,20,7]`. Repeat.
- **Retry with:** "Next preorder value is the root of the current inorder range."

## Solved Q5 → unlock Q6

- **What's new:** turning a traversal into an object that produces values **on demand**.
- **Learn:** [`study/02-traversals.md`](../study/02-traversals.md) · "Iterative traversals".
- **Bridge drill:** take your Q3 iterative inorder; cut it at the `pop` into constructor / `next()` / `hasNext()`.
- **Retry with:** "Stack of the left spine; after a pop, push the right child's left spine."
