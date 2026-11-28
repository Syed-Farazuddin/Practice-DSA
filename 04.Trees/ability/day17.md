# Day 17 · Ability · Traversals

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Inorder Traversal (iterative) | T-1 · explicit stack | start |
| Q2 | Maximum Depth | T-3 · return a value up | 🔀 recursion that combines children |
| Q3 | Same Tree | T-3 on two trees at once | ➕ two nodes per call |
| Q4 | Symmetric Tree | T-3 on two nodes, crossed | ➕ compare outer/outer, inner/inner |
| Q5 | Level Order | T-2 · BFS by levels | 🔀 queue, not recursion |
| Q6 | Zigzag Level Order | T-2 | ➕ reverse every other level |

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** a recursive function that **returns** something and combines the children's answers.
- **Learn:** [`study/04-tree-patterns.md`](../study/04-tree-patterns.md) · "Pattern 1 · Return a value up (bottom-up / postorder)".
- **Bridge drill:** write `countNodes(root)` = `1 + count(left) + count(right)`. Then change `+` to `max`.
- **Retry with:** "Trust the recursion: depth(left) and depth(right) are already correct."

## Solved Q2 → unlock Q3

- **What's new:** the recursion takes **two** nodes and walks both trees in lockstep.
- **Learn:** same file · Pattern 1.
- **Bridge drill:** list all 4 combinations of `(p null?, q null?)` and the answer for each.
- **Retry with:** "Base cases on nulls, then values, then both subtrees."

## Solved Q3 → unlock Q4

- **What's new:** mirror = compare left of one with **right** of the other.
- **Learn:** same file · Pattern 1.
- **Bridge drill:** draw `[1,2,2,3,4,4,3]`. Draw lines between the pairs that must be equal.
- **Retry with:** "Q3 with the children crossed."

## Solved Q4 → unlock Q5 🔀

- **What's new:** BFS with a queue, processing **one level at a time** using the queue size.
- **Learn:** [`study/02-traversals.md`](../study/02-traversals.md) · "Level order (BFS)".
- **Bridge drill:** trace the queue contents for `[3,9,20,null,null,15,7]` at the start of each level.
- **Retry with:** "`size = q.size()`, poll exactly `size` nodes."

## Solved Q5 → unlock Q6

- **What's new:** only the order inside a level changes.
- **Learn:** same file · "Level order (BFS)".
- **Bridge drill:** in your Q5, replace `ArrayList` with `LinkedList` and add a boolean flag.
- **Retry with:** "addFirst on odd levels."
