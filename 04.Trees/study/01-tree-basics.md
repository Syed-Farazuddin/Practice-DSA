# Tree Basics: Definitions and Types

A **tree** is a connected, acyclic graph. A **rooted tree** has one special node, the **root**, and every other node
has exactly one **parent**. With `n` nodes it always has `n - 1` edges.

## Vocabulary

| Term | Meaning |
|---|---|
| **Root** | The top node, with no parent |
| **Parent / child** | A node directly above / below another |
| **Leaf** | A node with no children |
| **Internal node** | A node with at least one child |
| **Siblings** | Nodes with the same parent |
| **Ancestor / descendant** | Any node on the path up to the root / down from a node. A node is its own ancestor in LCA problems |
| **Subtree** | A node plus all its descendants |
| **Depth of a node** | Number of edges from the root to it (root depth = 0) |
| **Height of a node** | Number of edges on the longest path down to a leaf (leaf height = 0) |
| **Height of the tree** | Height of the root. LeetCode's "max depth" counts **nodes**, so it's height + 1 |
| **Level** | All nodes at the same depth |
| **Degree** | Number of children |

## Types of binary trees

A **binary tree**: every node has at most 2 children (`left`, `right`).

| Type | Definition |
|---|---|
| **Full (proper)** | Every node has 0 or 2 children |
| **Complete** | Every level is full except possibly the last, which is filled **left to right**. (Heaps are complete trees, which is why they fit in an array) |
| **Perfect** | All internal nodes have 2 children and all leaves are on the same level: `2^(h+1) - 1` nodes |
| **Balanced** | For every node, the left and right subtree heights differ by at most 1, so height is O(log n) |
| **Degenerate (skewed)** | Every node has one child: really a linked list, height O(n) |
| **Binary Search Tree (BST)** | For every node: everything in the left subtree `<` node `<` everything in the right subtree |
| **Self-balancing BST** | AVL, Red-Black: keep height O(log n) automatically. Java's `TreeMap` / `TreeSet` are red-black trees |

## Other tree types

| Type | Where it shows up |
|---|---|
| **N-ary tree** | Each node has a list of children (file systems, org charts) |
| **Heap** | Complete binary tree with the heap property, stored as an array (see `05.Heaps-Intervals`) |
| **Trie (prefix tree)** | Each edge is a character; paths spell words ([`05-tries.md`](05-tries.md)) |
| **Segment tree / Fenwick tree** | Range queries with updates ([`06-segment-tree-and-fenwick.md`](06-segment-tree-and-fenwick.md)) |

## Useful facts

- A binary tree of height `h` has at most `2^(h+1) - 1` nodes. Level `d` has at most `2^d` nodes.
- A tree with `n` nodes has `n - 1` edges.
- In a heap-style array: children of index `i` are `2i + 1` and `2i + 2`; parent is `(i - 1) / 2`.
- Recursion depth = tree height: O(log n) if balanced, O(n) if skewed.

## The TreeNode class

```java
public class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}
```

In this repo, `TreeNode.of(3, 9, 20, null, null, 15, 7)` builds a tree from LeetCode's level-order format, and
`TreeNode.toList(root)` prints one back (see `lib/common/TreeNode.java`).

## How to read LeetCode's format `[3, 9, 20, null, null, 15, 7]`

Level order, left to right, with `null` for missing children (of nodes that exist):

```
        3
       / \
      9   20
         /  \
        15   7
```
