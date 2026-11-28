package common;

import java.util.*;

/** LeetCode's binary tree node, plus helpers to build and print trees in LeetCode's format. */
public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode() {}

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    /** Builds a tree from LeetCode's level-order format: of(3, 9, 20, null, null, 15, 7). of() is the empty tree. */
    public static TreeNode of(Integer... values) {
        if (values.length == 0 || values[0] == null) return null;
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode node = queue.poll();
            if (i < values.length && values[i] != null) {
                node.left = new TreeNode(values[i]);
                queue.add(node.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                node.right = new TreeNode(values[i]);
                queue.add(node.right);
            }
            i++;
        }
        return root;
    }

    /** The tree in LeetCode's level-order format, e.g. [3, 9, 20, null, null, 15, 7]. */
    public static List<Integer> toList(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                out.add(null);
                continue;
            }
            out.add(node.val);
            queue.add(node.left);
            queue.add(node.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1) == null) out.remove(out.size() - 1);
        return out;
    }

    /** A degenerate tree 1 → 2 → ... → n where every next node is the left child. Handy for deep-recursion tests. */
    public static TreeNode leftChain(int n) {
        if (n <= 0) return null;
        TreeNode root = new TreeNode(1), cur = root;
        for (int i = 2; i <= n; i++) {
            cur.left = new TreeNode(i);
            cur = cur.left;
        }
        return root;
    }

    /** First node with this value (DFS), or null. */
    public static TreeNode find(TreeNode root, int val) {
        if (root == null) return null;
        if (root.val == val) return root;
        TreeNode left = find(root.left, val);
        return left != null ? left : find(root.right, val);
    }

    /** The node's value, or null for a null node. Handy for checking answers that are nodes. */
    public static Integer valOf(TreeNode node) {
        return node == null ? null : node.val;
    }

    @Override
    public String toString() {
        return toList(this).toString();
    }
}
