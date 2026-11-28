# Day 20 · Ability · Tries & hard trees

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Implement Trie | T-14 · Trie | start (new structure) |
| Q2 | Flatten to Linked List | T-12 · modify in place (reverse preorder + prev) | 🔀 rewiring pointers |
| Q3 | Maximum Path Sum | T-3 · return best one-sided path, global answer | 🔀 (Diameter with negatives) |
| Q4 | Serialize / Deserialize | T-11 · preorder with null markers | 🔀 encode the shape |
| Q5 | Binary Tree Cameras | T-13 · greedy postorder with 3 states | 🔀 return a **state** up |

All different. Q3 is the closest to something you know (Day 18 Q2 Diameter).

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** changing pointers while traversing, without losing nodes. Reverse order + a `prev` pointer makes it safe.
- **Learn:** [`study/04-tree-patterns.md`](../study/04-tree-patterns.md) · "Pattern 7 · Modify the tree in place".
- **Bridge drill:** write the preorder of `[1,2,5,3,4,null,6]` (`1 2 3 4 5 6`). Now read it backwards: that's the order you'll attach nodes.
- **Retry with:** "Right, left, then me: `me.right = prev; me.left = null; prev = me`."

## Solved Q2 → unlock Q3 🔀

- **What's new:** Diameter's idea (bend at a node) + dropping negative branches with `max(0, ...)`.
- **Learn:** `study/04-tree-patterns.md` · "Pattern 1 · Return a value up". Re-solve Day 18 Q2 first.
- **Bridge drill:** for `[-10,9,20,null,null,15,7]` compute each node's returned gain by hand: 9, 15, 7, 35, then root.
- **Retry with:** "Return the best one-sided path; record the two-sided one."

## Solved Q3 → unlock Q4 🔀

- **What's new:** writing nulls explicitly so a single traversal fully describes the shape.
- **Learn:** `study/04-tree-patterns.md` · "Pattern 6 · Serialize and deserialize".
- **Bridge drill:** serialize `[1,2,3,null,null,4,5]` by hand: `1,2,#,#,3,4,#,#,5,#,#`.
- **Retry with:** "Deserialize is the same preorder recursion, reading tokens from a queue."

## Solved Q4 → unlock Q5 🔀

- **What's new:** returning a **state** (enum) instead of a number, and a greedy decision made bottom-up.
- **Learn:** `study/04-tree-patterns.md` · Pattern 1, and the greedy reason: a camera on a leaf's parent covers more than on the leaf.
- **Bridge drill:** label every node of a 5-node path-shaped tree with `NEEDS / HAS_CAM / COVERED`, from the bottom.
- **Retry with:** "Child needs coverage → camera here. Child has camera → I'm covered. Else I need coverage."
