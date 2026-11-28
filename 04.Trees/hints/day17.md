# Day 17 · Hints · Traversals

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Binary Tree Inorder Traversal · [`Q1_BinaryTreeInorderTraversal.java`](../solve/day17/Q1_BinaryTreeInorderTraversal.java)

<details><summary>Hint 1 · Nudge</summary>

Recursive is 3 lines. For the iterative version: the recursion keeps a call stack of "nodes I'll come back to". Can you keep that stack yourself?
</details>

<details><summary>Hint 2 · Approach</summary>

Go left as far as possible, pushing each node. Pop one, visit it, then switch to its right child. **T-1 · iterative traversal**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`while (cur != null || !st.isEmpty()) { while (cur != null) { st.push(cur); cur = cur.left; } cur = st.pop(); add(cur.val); cur = cur.right; }`
</details>

---

## Q2 · Maximum Depth of Binary Tree · [`Q2_MaximumDepthOfBinaryTree.java`](../solve/day17/Q2_MaximumDepthOfBinaryTree.java)

<details><summary>Hint 1 · Nudge</summary>

If you knew the depth of both subtrees, how would you get the depth of the whole tree?
</details>

<details><summary>Hint 2 · Approach</summary>

Ask the children, combine the answers. **T-3 · return a value up**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`null → 0`; else `1 + max(depth(left), depth(right))`.
</details>

---

## Q3 · Same Tree · [`Q3_SameTree.java`](../solve/day17/Q3_SameTree.java)

<details><summary>Hint 1 · Nudge</summary>

Walk both trees at the same time. At each pair of nodes, what has to hold?
</details>

<details><summary>Hint 2 · Approach</summary>

Recurse on two nodes at once: compare values, then left with left and right with right. **T-3**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Both null → true. One null → false. Values differ → false. Else `same(p.left, q.left) && same(p.right, q.right)`.
</details>

---

## Q4 · Symmetric Tree · [`Q4_SymmetricTree.java`](../solve/day17/Q4_SymmetricTree.java)

<details><summary>Hint 1 · Nudge</summary>

A tree is symmetric if its left subtree is a **mirror** of its right subtree. How is "mirror" different from "same"?
</details>

<details><summary>Hint 2 · Approach</summary>

Q3 with crossed children: outer with outer, inner with inner. **T-3** on two nodes.
</details>

<details><summary>Hint 3 · Almost there</summary>

`mirror(a, b) = a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left)`. Call `mirror(root.left, root.right)`.
</details>

---

## Q5 · Binary Tree Level Order Traversal · [`Q5_BinaryTreeLevelOrderTraversal.java`](../solve/day17/Q5_BinaryTreeLevelOrderTraversal.java)

<details><summary>Hint 1 · Nudge</summary>

You need nodes grouped by depth. Which traversal visits nodes in depth order?
</details>

<details><summary>Hint 2 · Approach</summary>

BFS with a queue. To group by level, process exactly one level per outer iteration. **T-2 · level order BFS**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`int size = q.size();` at the top of the loop, then poll exactly `size` nodes into this level's list, offering their children.
</details>

---

## Q6 · Binary Tree Zigzag Level Order Traversal · [`Q6_BinaryTreeZigzagLevelOrderTraversal.java`](../solve/day17/Q6_BinaryTreeZigzagLevelOrderTraversal.java)

<details><summary>Hint 1 · Nudge</summary>

Same levels as Q5. Only the order inside every other level changes. Do you need to change the traversal at all?
</details>

<details><summary>Hint 2 · Approach</summary>

No. Same BFS; on odd levels, insert at the front of the level list (or reverse it). **T-2**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`LinkedList<Integer> level`; `leftToRight ? level.addLast(v) : level.addFirst(v)`; flip the flag after each level.
</details>
