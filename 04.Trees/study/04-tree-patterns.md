# Tree Problem Patterns

Before coding any tree problem, decide **what each recursive call returns to its parent** and **what it receives from
its parent**. That decision is the whole solution.

## Pattern 1 · Return a value up (bottom-up / postorder)

The answer for a node is built from its children's answers.

```java
int height(TreeNode node) {
    if (node == null) return 0;
    return 1 + Math.max(height(node.left), height(node.right));
}
```

| Problem | Each call returns | Combine at the node |
|---|---|---|
| Max Depth | height | `1 + max(l, r)` |
| Balanced Binary Tree | height, or `-1` for "unbalanced" | `-1` if a child is `-1` or `|l - r| > 1` |
| Diameter | height | update global `best = max(best, l + r)` |
| Max Path Sum | best downward path, `max(0, ...)` | update global `best = max(best, l + node + r)`; return `node + max(l, r)` |
| Same Tree / Symmetric | boolean | values equal && children compare (mirrored for symmetric) |
| House Robber III | pair `{rob, skip}` | `rob = val + l.skip + r.skip`, `skip = max(l) + max(r)` |
| Binary Tree Cameras | state: 0 = needs camera, 1 = has camera, 2 = covered | a child needs one → put a camera here |

**The global-variable trick (Diameter, Max Path Sum):** the value you **return** (one branch, so the parent can extend
it) differs from the value you **record** (both branches, a path bending at this node).

## Pattern 2 · Pass information down (top-down / preorder)

The node needs something from its ancestors.

```java
void paths(TreeNode node, int sumSoFar, int target) {
    if (node == null) return;
    sumSoFar += node.val;
    if (node.left == null && node.right == null && sumSoFar == target) count++;
    paths(node.left, sumSoFar, target);
    paths(node.right, sumSoFar, target);
}
```

| Problem | Passed down |
|---|---|
| Validate BST | `(low, high)` bounds |
| Path Sum I / II | remaining sum (+ the current path list for II, with backtracking) |
| Max depth top-down | current depth |
| Sum Root to Leaf Numbers | `number * 10 + val` |

### Path Sum III: prefix sums on the tree

Count downward paths (any start, any end) with sum `target`. It's "Subarray Sum Equals K" on every root-to-node path:

```java
int count(TreeNode node, long sum, int target, Map<Long, Integer> prefix) {
    if (node == null) return 0;
    sum += node.val;
    int res = prefix.getOrDefault(sum - target, 0);
    prefix.merge(sum, 1, Integer::sum);
    res += count(node.left, sum, target, prefix) + count(node.right, sum, target, prefix);
    prefix.merge(sum, -1, Integer::sum);             // backtrack: leave this path
    return res;
}
// start with prefix = {0: 1}
```

## Pattern 3 · Lowest Common Ancestor (LCA)

```java
TreeNode lca(TreeNode root, TreeNode p, TreeNode q) {
    if (root == null || root == p || root == q) return root;
    TreeNode left = lca(root.left, p, q), right = lca(root.right, p, q);
    if (left != null && right != null) return root;  // p and q are on different sides
    return left != null ? left : right;
}
```

Distance between two nodes = `depth(p) + depth(q) - 2 · depth(lca)`.

## Pattern 4 · Treat the tree as a graph

When you need to go **up** as well as down (All Nodes Distance K, burning tree, nearest leaf):
1. DFS once to store `parent` of every node in a `HashMap<TreeNode, TreeNode>`.
2. BFS from the target over `left`, `right` and `parent`, with a visited set, stopping at distance k.

## Pattern 5 · Build a tree from traversals

**Preorder + inorder:** `preorder[0]` is the root. Its position in `inorder` splits the left subtree (everything before)
from the right subtree (everything after). Recurse with index ranges; a `HashMap` value → inorder index makes each
lookup O(1). Total O(n).

```java
int pre = 0;
TreeNode build(int[] preorder, int inL, int inR, Map<Integer, Integer> inIndex) {
    if (inL > inR) return null;
    TreeNode root = new TreeNode(preorder[pre++]);
    int mid = inIndex.get(root.val);
    root.left = build(preorder, inL, mid - 1, inIndex);    // build left FIRST (preorder order)
    root.right = build(preorder, mid + 1, inR, inIndex);
    return root;
}
```

Postorder + inorder: same idea, read the postorder **from the end** and build the **right** subtree first.
Preorder + postorder doesn't define a unique tree unless the tree is full.

## Pattern 6 · Serialize and deserialize

Preorder with a null marker: `1,2,#,#,3,4,#,#,5,#,#`. Deserialize by reading tokens in the same order:

```java
TreeNode read(Queue<String> tokens) {
    String t = tokens.poll();
    if (t.equals("#")) return null;
    TreeNode node = new TreeNode(Integer.parseInt(t));
    node.left = read(tokens);
    node.right = read(tokens);
    return node;
}
```

## Pattern 7 · Modify the tree in place

**Flatten to a linked list (preorder):** visit in reverse preorder (right, left, root) keeping a `prev` pointer:
`node.right = prev; node.left = null; prev = node;`.
