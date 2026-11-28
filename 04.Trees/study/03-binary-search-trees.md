# Binary Search Trees (BST)

**BST property:** for every node, **all** values in its left subtree are smaller and **all** values in its right
subtree are larger. Not just the direct children: the whole subtrees.

**Inorder traversal of a BST is sorted.** Half of BST problems are solved by that one fact.

| Operation | Balanced BST | Skewed BST |
|---|---|---|
| Search / insert / delete | O(log n) | O(n) |
| Min / max | O(log n): go all the way left / right | O(n) |
| Sorted iteration | O(n) via inorder | O(n) |

## Search

```java
TreeNode search(TreeNode root, int val) {
    while (root != null && root.val != val)
        root = val < root.val ? root.left : root.right;
    return root;
}
```

## Insert

```java
TreeNode insert(TreeNode root, int val) {
    if (root == null) return new TreeNode(val);
    if (val < root.val) root.left = insert(root.left, val);
    else root.right = insert(root.right, val);
    return root;
}
```

## Delete

Three cases for the node to delete:
1. **Leaf:** return `null`.
2. **One child:** return that child.
3. **Two children:** copy the **inorder successor** (smallest value in the right subtree) into this node, then delete
   the successor from the right subtree.

```java
TreeNode delete(TreeNode root, int key) {
    if (root == null) return null;
    if (key < root.val) root.left = delete(root.left, key);
    else if (key > root.val) root.right = delete(root.right, key);
    else {
        if (root.left == null) return root.right;
        if (root.right == null) return root.left;
        TreeNode succ = root.right;
        while (succ.left != null) succ = succ.left;
        root.val = succ.val;
        root.right = delete(root.right, succ.val);
    }
    return root;
}
```

## Validate a BST: pass bounds down

Comparing a node only with its children is **wrong** (the classic trap: `[5, 4, 6, null, null, 3, 7]`; 3 is a fine
child of 6 but sits in 5's right subtree). Pass the allowed range down:

```java
boolean valid(TreeNode node, long low, long high) {
    if (node == null) return true;
    if (node.val <= low || node.val >= high) return false;
    return valid(node.left, low, node.val) && valid(node.right, node.val, high);
}
// call: valid(root, Long.MIN_VALUE, Long.MAX_VALUE)
```

`long` bounds so that a node equal to `Integer.MIN_VALUE` / `MAX_VALUE` still works. Alternative: inorder traversal and
check that each value is greater than the previous one.

## Common BST techniques

| Problem | Technique |
|---|---|
| Kth Smallest | Inorder, stop at the kth visited node (iterative inorder makes stopping easy) |
| LCA in a BST | Both values smaller → go left; both larger → go right; otherwise the current node splits them |
| BST Iterator | Iterative inorder split into steps: a stack with the left spine; `next()` pops and pushes the left spine of the popped node's right child. O(h) memory, O(1) amortised |
| Recover BST (two nodes swapped) | Inorder; find where `prev > cur`: the first node of the first such pair and the second node of the last pair; swap their values |
| Sorted array → balanced BST | Middle element is the root; recurse on both halves |
| Floor / ceiling | Walk down remembering the best candidate. In Java: `TreeMap.floorKey`, `ceilingKey` |
| Two Sum in a BST | Inorder to a sorted list + two pointers, or a HashSet during DFS |
