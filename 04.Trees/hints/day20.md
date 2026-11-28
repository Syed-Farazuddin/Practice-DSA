# Day 20 · Hints · Tries & hard trees

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Implement Trie (Prefix Tree) · [`Q1_ImplementTrie.java`](../solve/day20/Q1_ImplementTrie.java)

<details><summary>Hint 1 · Nudge</summary>

Words sharing a prefix should share storage. Picture a tree where each edge is one letter. What does each node need?
</details>

<details><summary>Hint 2 · Approach</summary>

`children[26]` and a flag "a word ends here". **T-14 · Trie**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`insert`: walk, creating missing nodes, set `isEnd` at the end. `search` = walk + `isEnd`. `startsWith` = walk only. Index with `c - 'a'`.
</details>

---

## Q2 · Flatten Binary Tree to Linked List · [`Q2_FlattenBinaryTreeToLinkedList.java`](../solve/day20/Q2_FlattenBinaryTreeToLinkedList.java)

<details><summary>Hint 1 · Nudge</summary>

The result is preorder: root, left, right. If you built the list **backwards**, which node would you attach first?
</details>

<details><summary>Hint 2 · Approach</summary>

Visit in reverse preorder (right, left, root) keeping a `prev` pointer; each node points `right = prev`, `left = null`. **T-12 · modify in place**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`flatten(n)`: null return; `flatten(n.right); flatten(n.left); n.right = prev; n.left = null; prev = n;`. (`O(1)` space: Morris-style, splice the left subtree's rightmost node to `n.right`.)
</details>

---

## Q3 · Binary Tree Maximum Path Sum · [`Q3_BinaryTreeMaximumPathSum.java`](../solve/day20/Q3_BinaryTreeMaximumPathSum.java)

<details><summary>Hint 1 · Nudge</summary>

Same shape as Diameter: a path bends at one highest node. But values can be negative. When should you **not** take a child's path?
</details>

<details><summary>Hint 2 · Approach</summary>

Return the best **downward** path (one side only) to the parent, never below 0. At each node, the path bending here is `left + val + right`. **T-3**, like Diameter.
</details>

<details><summary>Hint 3 · Almost there</summary>

`gain(n)`: null → 0; `l = max(0, gain(left))`, `r = max(0, gain(right))`; `best = max(best, l + n.val + r)`; return `n.val + max(l, r)`. Init `best = Integer.MIN_VALUE` (all-negative trees).
</details>

---

## Q4 · Serialize and Deserialize Binary Tree · [`Q4_SerializeAndDeserializeBinaryTree.java`](../solve/day20/Q4_SerializeAndDeserializeBinaryTree.java)

<details><summary>Hint 1 · Nudge</summary>

A single traversal isn't enough to rebuild a tree... unless you also write down where the **nulls** are. Then which traversal is easiest to read back?
</details>

<details><summary>Hint 2 · Approach</summary>

Preorder with a `#` marker for null. Reading back is the same recursion. **T-11 · serialize**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Serialize: `val,` or `#,` in preorder. Deserialize: split on `,` into a `Queue`; `build()`: poll; `#` → null; else node, `left = build()`, `right = build()`.
</details>

---

## Q5 · Binary Tree Cameras · [`Q5_BinaryTreeCameras.java`](../solve/day20/Q5_BinaryTreeCameras.java)

<details><summary>Hint 1 · Nudge</summary>

A camera on a leaf covers 2 nodes; a camera on the leaf's parent covers up to 4. So place cameras from the **bottom** up. What does a node need to know from its children?
</details>

<details><summary>Hint 2 · Approach</summary>

Postorder returning one of 3 states: `NEEDS` (not covered), `HAS_CAM`, `COVERED`. Greedy: if any child needs coverage, put a camera here. **T-13 · greedy postorder states**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Null → `COVERED`. Any child `NEEDS` → camera++, return `HAS_CAM`. Any child `HAS_CAM` → `COVERED`. Else `NEEDS`. At the end, if root `NEEDS`, camera++.
</details>
