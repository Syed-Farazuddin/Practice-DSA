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
 * Example 1:
 *   Input:  root = [1,2,2,3,3,null,null,4,4]
 *   Output: false
 *   Why:    The left subtree has height 3, the right subtree height 1.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 5000
 *   - -10^4 <= Node.val <= 10^4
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
        check(() -> s.isBalanced(TreeNode.of(1)), true, "one node");
        check(() -> s.isBalanced(TreeNode.of(1, 2)), true, "one child: heights differ by 1");
        check(() -> s.isBalanced(TreeNode.of(1, 2, null, 3)), false, "left chain of 3");
        check(() -> s.isBalanced(TreeNode.of(1, 2, 2, 3, null, null, 3, 4, null, null, 4)),
                false, "root balanced, children are not");
        check(() -> s.isBalanced(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15)), true, "perfect tree");
        check(() -> s.isBalanced(TreeNode.of(1, 2, 3, 4, 5, null, 6, 7)), true, "depth differs by 1 everywhere");
        check(() -> s.isBalanced(TreeNode.of(1, null, 2, null, 3)), false, "right chain of 3");
        summary();
    }
}
