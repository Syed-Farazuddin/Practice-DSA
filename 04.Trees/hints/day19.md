# Day 19 · Hints · BSTs & construction

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Search in a Binary Search Tree · [`Q1_SearchInABinarySearchTree.java`](../solve/day19/Q1_SearchInABinarySearchTree.java)

<details><summary>Hint 1 · Nudge</summary>

In a BST, everything smaller is on the left. At each node, how many subtrees do you need to look into?
</details>

<details><summary>Hint 2 · Approach</summary>

One. It's binary search on a tree. **T-8 · BST navigation**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`while (root != null && root.val != val) root = val < root.val ? root.left : root.right; return root;`
</details>

---

## Q2 · Validate Binary Search Tree · [`Q2_ValidateBinarySearchTree.java`](../solve/day19/Q2_ValidateBinarySearchTree.java)

<details><summary>Hint 1 · Nudge</summary>

Checking `left.val < node.val < right.val` at each node isn't enough. Find a tree where it passes but isn't a BST. What's missing?
</details>

<details><summary>Hint 2 · Approach</summary>

Every node must lie within a range set by **all** its ancestors. Pass `(min, max)` down. **T-4 · pass information down**. (Or: inorder must be strictly increasing, **T-9**.)
</details>

<details><summary>Hint 3 · Almost there</summary>

`valid(node, Long lo, Long hi)`: left gets `(lo, node.val)`, right gets `(node.val, hi)`. Use `long` or nullable bounds so `Integer.MIN_VALUE` works. Strict `<`.
</details>

---

## Q3 · Kth Smallest Element in a BST · [`Q3_KthSmallestElementInABST.java`](../solve/day19/Q3_KthSmallestElementInABST.java)

<details><summary>Hint 1 · Nudge</summary>

Which traversal of a BST lists the values in sorted order?
</details>

<details><summary>Hint 2 · Approach</summary>

Inorder. Count as you visit; stop at the `k`th. **T-9 · inorder = sorted**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Reuse your iterative inorder (Day 17 Q1); decrement `k` at each pop, return when it hits 0.
</details>

---

## Q4 · Lowest Common Ancestor of a BST · [`Q4_LowestCommonAncestorOfABinarySearchTree.java`](../solve/day19/Q4_LowestCommonAncestorOfABinarySearchTree.java)

<details><summary>Hint 1 · Nudge</summary>

Day 18's LCA works, but ignores the BST ordering. If both `p` and `q` are smaller than the node, where's the LCA?
</details>

<details><summary>Hint 2 · Approach</summary>

Walk down: both smaller → left; both larger → right; otherwise this node is the split point. **T-8**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Iterative loop, `O(h)` time, `O(1)` space.
</details>

---

## Q5 · Construct Binary Tree from Preorder and Inorder · [`Q5_ConstructBinaryTreeFromPreorderAndInorderTraversal.java`](../solve/day19/Q5_ConstructBinaryTreeFromPreorderAndInorderTraversal.java)

<details><summary>Hint 1 · Nudge</summary>

What does `preorder[0]` tell you? Where is that value inside `inorder`, and what's on each side of it?
</details>

<details><summary>Hint 2 · Approach</summary>

`preorder[0]` is the root; in `inorder` it splits the left subtree (left side) from the right. Recurse on both. **T-10 · build from traversals**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`Map value → inorder index`. Global `preIdx`. `build(inL, inR)`: if empty null; `root = pre[preIdx++]`; `mid = map.get(root)`; `root.left = build(inL, mid-1)`; `root.right = build(mid+1, inR)`. Left before right.
</details>

---

## Q6 · Binary Search Tree Iterator · [`Q6_BinarySearchTreeIterator.java`](../solve/day19/Q6_BinarySearchTreeIterator.java)

<details><summary>Hint 1 · Nudge</summary>

Storing the whole inorder list is `O(n)` memory. Your iterative inorder (Day 17 Q1) pauses naturally between visits. What state does it hold at each pause?
</details>

<details><summary>Hint 2 · Approach</summary>

Only the stack. Split iterative inorder across `next()` calls. **T-9**, `O(h)` memory.
</details>

<details><summary>Hint 3 · Almost there</summary>

Constructor: `pushLeft(root)`. `next()`: `n = pop(); pushLeft(n.right); return n.val`. `hasNext()`: stack not empty.
</details>
