# Tree Traversals

```
        1
       / \
      2   3
     / \
    4   5
```

| Traversal | Order | Result | Use it for |
|---|---|---|---|
| **Preorder** | root, left, right | 1 2 4 5 3 | Copying/serializing a tree, building paths top-down |
| **Inorder** | left, root, right | 4 2 5 1 3 | **BST → sorted order** |
| **Postorder** | left, right, root | 4 5 2 3 1 | Anything that needs the children's answers first (height, delete, tree DP) |
| **Level order** (BFS) | level by level | 1 2 3 4 5 | Levels, views, minimum depth, width |

## Recursive DFS (all three in one picture)

```java
void dfs(TreeNode node, List<Integer> out) {
    if (node == null) return;
    // out.add(node.val);   ← preorder
    dfs(node.left, out);
    // out.add(node.val);   ← inorder
    dfs(node.right, out);
    // out.add(node.val);   ← postorder
}
```

## Iterative traversals (interviewers ask for these)

### Preorder: stack, push right before left

```java
Deque<TreeNode> stack = new ArrayDeque<>();
if (root != null) stack.push(root);
while (!stack.isEmpty()) {
    TreeNode node = stack.pop();
    out.add(node.val);
    if (node.right != null) stack.push(node.right);   // right first, so left is popped first
    if (node.left != null) stack.push(node.left);
}
```

### Inorder: go left as far as possible, then visit, then go right

```java
Deque<TreeNode> stack = new ArrayDeque<>();
TreeNode cur = root;
while (cur != null || !stack.isEmpty()) {
    while (cur != null) { stack.push(cur); cur = cur.left; }
    cur = stack.pop();
    out.add(cur.val);
    cur = cur.right;
}
```

### Postorder: reversed "root, right, left"

Do the preorder above but push **left before right**, then reverse the output:
`root, right, left` reversed = `left, right, root`.

```java
// same loop as preorder, with the two pushes swapped, then:
Collections.reverse(out);
```

## Level order (BFS)

```java
List<List<Integer>> levels = new ArrayList<>();
Queue<TreeNode> q = new ArrayDeque<>();
if (root != null) q.add(root);
while (!q.isEmpty()) {
    int size = q.size();                         // nodes on this level
    List<Integer> level = new ArrayList<>();
    for (int i = 0; i < size; i++) {
        TreeNode node = q.poll();
        level.add(node.val);
        if (node.left != null) q.add(node.left);
        if (node.right != null) q.add(node.right);
    }
    levels.add(level);
}
```

Variations from the same loop:
- **Zigzag:** reverse `level` on odd levels (or add to the front with a `LinkedList`).
- **Right side view:** the last node of each level. **Left side view:** the first.
- **Max width:** store each node's position index (`2i`, `2i + 1`) with it.
- **Average / max of each level:** aggregate inside the loop.

## Morris inorder traversal: O(1) extra space

Instead of a stack, temporarily make the rightmost node of the left subtree point back to the current node:

```java
TreeNode cur = root;
while (cur != null) {
    if (cur.left == null) {
        out.add(cur.val);
        cur = cur.right;
    } else {
        TreeNode pred = cur.left;
        while (pred.right != null && pred.right != cur) pred = pred.right;
        if (pred.right == null) {          // first visit: make a thread back to cur
            pred.right = cur;
            cur = cur.left;
        } else {                           // second visit: remove the thread, visit cur
            pred.right = null;
            out.add(cur.val);
            cur = cur.right;
        }
    }
}
```

Good to mention when asked "can you do it without a stack?" (Recover BST, Flatten Binary Tree).

## Vertical traversal and the other views

Give each node a column: root `0`, left child `col - 1`, right child `col + 1`. Collect `(col, row, val)`.
- **Vertical order:** group by col, sort within by row, then by value.
- **Top view:** for each column, the node with the smallest row.
- **Bottom view:** for each column, the node with the largest row.
