package solve.day18;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 18 · Q4 · Lowest Common Ancestor of a Binary Tree · Medium
 * https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
 *
 * Return the lowest node that has both p and q as descendants (a node is a descendant of itself).
 *
 * Hint (only after 25 min stuck): If root is p or q, return root. If both sides return a node,
 * root is the answer.
 */
public class Q4_LowestCommonAncestorOfABinaryTree {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_LowestCommonAncestorOfABinaryTree();
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        check(() -> TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 5), TreeNode.find(root, 1))), 3, "5 and 1");
        check(() -> TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 5), TreeNode.find(root, 4))), 5, "5 and 4");
        summary();
    }
}
