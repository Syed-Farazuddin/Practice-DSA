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
 * Example 1:
 *   Input:  root = [1,2,3,4,5]
 *   Output: 3
 *   Why:    The path 4 → 2 → 1 → 3 (or 5 → 2 → 1 → 3) has 3 edges.
 *
 * Constraints:
 *   - 1 <= number of nodes <= 10^4
 *   - -100 <= Node.val <= 100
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
        check(() -> s.diameterOfBinaryTree(TreeNode.of(1)), 0, "one node → 0 edges");
        check(() -> s.diameterOfBinaryTree(TreeNode.of(1, 2, null, 3, null, 4, null, 5)), 4, "chain of 5 → 4");
        check(() -> s.diameterOfBinaryTree(TreeNode.of(1, 2, 3, 4, 5, null, null, 6, null, null, 7)),
                4, "[1,2,3,4,5,null,null,6,null,null,7]");
        check(() -> s.diameterOfBinaryTree(TreeNode.of(1, 2, null, 3, 4, 5, null, null, 6)),
                4, "longest path does not pass through the root");
        check(() -> s.diameterOfBinaryTree(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15)),
                6, "perfect tree of 15 → 6");
        check(() -> s.diameterOfBinaryTree(TreeNode.of(4, -7, -3, null, null, -9, -3, 9, -7, -4, null, 6, null, -6, -6, null, null, 0, 6, 5, null, 9, null, null, -1, -4, null, null, null, -2)),
                8, "LeetCode bigger tree → 8");
        check(() -> s.diameterOfBinaryTree(TreeNode.leftChain(10000)), 9999, "10000-node chain (deep recursion)");
        summary();
    }
}
