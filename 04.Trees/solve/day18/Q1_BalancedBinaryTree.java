package solve.day18;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 18 · Q1 · Balanced Binary Tree · Easy
 * https://leetcode.com/problems/balanced-binary-tree/
 *
 * Is the tree height-balanced (every node's subtrees differ in height by at most 1)?
 *
 * Hint (only after 25 min stuck): Return the height, or -1 as soon as any subtree is unbalanced.
 * One pass, O(n).
 */
public class Q1_BalancedBinaryTree {

    public boolean isBalanced(TreeNode root) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_BalancedBinaryTree();
        check(() -> s.isBalanced(TreeNode.of(3, 9, 20, null, null, 15, 7)), true, "balanced");
        check(() -> s.isBalanced(TreeNode.of(1, 2, 2, 3, 3, null, null, 4, 4)), false, "left-heavy");
        check(() -> s.isBalanced(TreeNode.of()), true, "empty");
        summary();
    }
}
