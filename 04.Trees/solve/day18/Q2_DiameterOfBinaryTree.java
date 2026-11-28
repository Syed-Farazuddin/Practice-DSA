package solve.day18;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 18 · Q2 · Diameter of Binary Tree · Easy
 * https://leetcode.com/problems/diameter-of-binary-tree/
 *
 * Return the number of edges on the longest path between any two nodes.
 *
 * Hint (only after 25 min stuck): Compute heights; at each node update best = max(best, leftHeight
 * + rightHeight).
 */
public class Q2_DiameterOfBinaryTree {

    public int diameterOfBinaryTree(TreeNode root) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_DiameterOfBinaryTree();
        check(() -> s.diameterOfBinaryTree(TreeNode.of(1, 2, 3, 4, 5)), 3, "4 → 2 → 1 → 3");
        check(() -> s.diameterOfBinaryTree(TreeNode.of(1, 2)), 1, "two nodes");
        summary();
    }
}
