# Approaches · Trees & Tries

Every tree approach in the program. First question for every tree problem: **does information flow up
(return values) or down (parameters)?** Deep explanations: [`04.Trees/study/`](../04.Trees/study/).

---

## T-1 · Traversals (recursive and iterative)

**Spot it:** "return the inorder / preorder / postorder", or any problem needing a specific visit order without recursion.

```java
Deque<TreeNode> st = new ArrayDeque<>(); TreeNode cur = root;
while (cur != null || !st.isEmpty()) {
    while (cur != null) { st.push(cur); cur = cur.left; }
    cur = st.pop(); visit(cur); cur = cur.right;
}
```

**Used in:** [Inorder Traversal](../04.Trees/solve/day17/Q1_BinaryTreeInorderTraversal.java)
**Study:** `04.Trees/study/02-traversals.md`

---

## T-2 · Level order BFS

**Spot it:** anything "per level": level lists, zigzag, right side view, width, minimum depth.

```java
Deque<TreeNode> q = new ArrayDeque<>(List.of(root));
while (!q.isEmpty()) {
    int size = q.size();
    for (int i = 0; i < size; i++) { TreeNode n = q.poll(); /* use n */ if (n.left != null) q.add(n.left); if (n.right != null) q.add(n.right); }
}
```

**Used in:** [Level Order](../04.Trees/solve/day17/Q5_BinaryTreeLevelOrderTraversal.java) · [Zigzag](../04.Trees/solve/day17/Q6_BinaryTreeZigzagLevelOrderTraversal.java) · [Right Side View](../04.Trees/solve/day18/Q3_BinaryTreeRightSideView.java) · [Maximum Width](../04.Trees/good_to_practice/MaximumWidthOfBinaryTree.java)
**Study:** `04.Trees/study/02-traversals.md` · "Level order (BFS)"

---

## T-3 · Return a value up (postorder)

**Spot it:** height, size, balanced, diameter, max path sum, "same / symmetric tree". The answer for a node depends on its children's answers.

**Idea:** recurse on children, combine. When the **answer** isn't what you **return** (diameter, max path), update a field at each node.

```java
int best = 0;
int height(TreeNode n) {
    if (n == null) return 0;
    int l = height(n.left), r = height(n.right);
    best = Math.max(best, l + r);          // answer through this node
    return 1 + Math.max(l, r);             // what the parent needs
}
```

**Used in:** [Max Depth](../04.Trees/solve/day17/Q2_MaximumDepthOfBinaryTree.java) · [Same Tree](../04.Trees/solve/day17/Q3_SameTree.java) · [Symmetric Tree](../04.Trees/solve/day17/Q4_SymmetricTree.java) · [Balanced](../04.Trees/solve/day18/Q1_BalancedBinaryTree.java) · [Diameter](../04.Trees/solve/day18/Q2_DiameterOfBinaryTree.java) · [Max Path Sum](../04.Trees/solve/day20/Q3_BinaryTreeMaximumPathSum.java)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 1"

---

## T-4 · Pass information down (preorder)

**Spot it:** a node's validity depends on its **ancestors**: BST bounds, path from root, depth.

**Idea:** parameters carry the context (`lo`, `hi`, running sum, depth).

**Used in:** [Validate BST](../04.Trees/solve/day19/Q2_ValidateBinarySearchTree.java)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 2"

---

## T-5 · Lowest Common Ancestor

**Spot it:** "lowest common ancestor", "distance between two nodes".

```java
TreeNode lca(TreeNode n, TreeNode p, TreeNode q) {
    if (n == null || n == p || n == q) return n;
    TreeNode l = lca(n.left, p, q), r = lca(n.right, p, q);
    return l != null && r != null ? n : (l != null ? l : r);
}
```

**Used in:** [LCA of a Binary Tree](../04.Trees/solve/day18/Q4_LowestCommonAncestorOfABinaryTree.java) (BST version → T-8)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 3"

---

## T-6 · Tree as an undirected graph

**Spot it:** you need to move **up** as well as down: "nodes at distance k", "time to burn the tree".

**Idea:** one DFS to record parents, then BFS with neighbours = left, right, parent.

**Used in:** [All Nodes Distance K](../04.Trees/solve/day18/Q6_AllNodesDistanceKInBinaryTree.java)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 4"

---

## T-7 · Prefix sums on a root-to-node path

**Spot it:** count downward paths with a given sum.

**Idea:** Subarray Sum Equals K (A-6) along the current path; decrement the map on the way back.

**Used in:** [Path Sum III](../04.Trees/solve/day18/Q5_PathSumIII.java)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 2"

---

## T-8 · BST navigation

**Spot it:** a BST + search / insert / LCA / floor / ceil.

**Idea:** at each node only one side can contain the answer, `O(h)`.

**Used in:** [Search in a BST](../04.Trees/solve/day19/Q1_SearchInABinarySearchTree.java) · [LCA of a BST](../04.Trees/solve/day19/Q4_LowestCommonAncestorOfABinarySearchTree.java)
**Study:** `04.Trees/study/03-binary-search-trees.md`

---

## T-9 · Inorder of a BST is sorted

**Spot it:** kth smallest, validate, iterator, two swapped nodes, "closest value" in a BST.

**Idea:** run inorder (often iterative) and treat it as a sorted stream.

**Used in:** [Kth Smallest in a BST](../04.Trees/solve/day19/Q3_KthSmallestElementInABST.java) · [BST Iterator](../04.Trees/solve/day19/Q6_BinarySearchTreeIterator.java) · [Recover BST](../04.Trees/good_to_practice/RecoverBinarySearchTree.java) · [Validate BST](../04.Trees/solve/day19/Q2_ValidateBinarySearchTree.java) (alt.)
**Study:** `04.Trees/study/03-binary-search-trees.md` · "Common BST techniques"

---

## T-10 · Build a tree from traversals

**Spot it:** "construct the tree from preorder + inorder / postorder + inorder".

**Idea:** preorder gives the next root; its inorder position splits left/right. Map value → inorder index.

**Used in:** [Construct from Preorder and Inorder](../04.Trees/solve/day19/Q5_ConstructBinaryTreeFromPreorderAndInorderTraversal.java)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 5"

---

## T-11 · Serialize / deserialize

**Spot it:** "encode a tree as a string and back".

**Idea:** preorder with a null marker; read back with the same recursion from a queue of tokens.

**Used in:** [Serialize and Deserialize](../04.Trees/solve/day20/Q4_SerializeAndDeserializeBinaryTree.java)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 6"

---

## T-12 · Modify the tree in place

**Spot it:** flatten, invert, connect next pointers, prune.

**Idea:** pick a traversal order where rewiring never loses nodes (e.g. reverse preorder with `prev`).

**Used in:** [Flatten to Linked List](../04.Trees/solve/day20/Q2_FlattenBinaryTreeToLinkedList.java)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 7"

---

## T-13 · Greedy postorder with states

**Spot it:** cover/monitor all nodes with the fewest items (cameras, guards).

**Idea:** return a state enum up (`NEEDS`, `HAS_CAM`, `COVERED`); decide greedily at the parent.

**Used in:** [Binary Tree Cameras](../04.Trees/solve/day20/Q5_BinaryTreeCameras.java)
**Study:** `04.Trees/study/04-tree-patterns.md` · "Pattern 1"

---

## T-14 · Trie

**Spot it:** prefixes, autocomplete, many words searched together, wildcard letter search.

```java
class Node { Node[] next = new Node[26]; boolean end; }
void insert(String w) { Node n = root; for (char c : w.toCharArray()) { if (n.next[c-'a'] == null) n.next[c-'a'] = new Node(); n = n.next[c-'a']; } n.end = true; }
```

**Used in:** [Implement Trie](../04.Trees/solve/day20/Q1_ImplementTrie.java) · [Add and Search Words](../04.Trees/good_to_practice/DesignAddAndSearchWordsDataStructure.java) · [Word Search II](../03.Backtracking/solve/day16/Q4_WordSearchII.java)
**Study:** `04.Trees/study/05-tries.md`

---

## T-15 · Segment tree / Fenwick tree

**Spot it:** range sums/min with **updates**; "count smaller elements after self", inversions.

**Idea:** Fenwick: `i += i & -i` to update, `i -= i & -i` to query prefix. Compress values when counting.

**Used in:** [Range Sum Query - Mutable](../04.Trees/good_to_practice/RangeSumQueryMutable.java) · [Count of Smaller Numbers After Self](../04.Trees/good_to_practice/CountOfSmallerNumbersAfterSelf.java)
**Study:** `04.Trees/study/06-segment-tree-and-fenwick.md`

---

## T-16 · Coordinates / position indexing

**Spot it:** vertical order, width with null gaps, "views" by column.

**Idea:** give each node `(row, col)` or a heap index (`2i`, `2i+1`), then sort or subtract.

**Used in:** [Vertical Order Traversal](../04.Trees/good_to_practice/VerticalOrderTraversalOfABinaryTree.java) · [Maximum Width](../04.Trees/good_to_practice/MaximumWidthOfBinaryTree.java)
**Study:** `04.Trees/study/02-traversals.md` · "Vertical traversal and the other views"
