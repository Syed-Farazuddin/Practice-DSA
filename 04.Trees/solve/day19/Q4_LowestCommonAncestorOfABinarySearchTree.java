package solve.day19;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 19 · Q4 · Lowest Common Ancestor of a Binary Search Tree · Medium
 * https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
 *
 * Same as LCA of a binary tree, but use the BST property.
 *
 * Hint (only after 25 min stuck): Both smaller → go left; both larger → go right; otherwise this
 * node splits them.
 */
public class Q4_LowestCommonAncestorOfABinarySearchTree {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_LowestCommonAncestorOfABinarySearchTree();
        TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        check(() -> TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 2), TreeNode.find(root, 8))), 6, "2 and 8");
        check(() -> TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 2), TreeNode.find(root, 4))), 2, "2 and 4");
        summary();
    }
}
