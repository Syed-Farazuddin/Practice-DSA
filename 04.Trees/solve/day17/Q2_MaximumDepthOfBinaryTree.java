package solve.day17;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 17 · Q2 · Maximum Depth of Binary Tree · Easy
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
 *
 * Return the number of nodes on the longest root-to-leaf path.
 *
 * Example 1:
 *   Input:  root = [3,9,20,null,null,15,7]
 *   Output: 3
 *   Why:    3 → 20 → 15 (or 7) has 3 nodes.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 10^4
 *   - -100 <= Node.val <= 100
 *
 * Hint (only after 25 min stuck): 1 + max(depth(left), depth(right)).
 */
public class Q2_MaximumDepthOfBinaryTree {

    public int maxDepth(TreeNode root) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_MaximumDepthOfBinaryTree();
        check(() -> s.maxDepth(TreeNode.of(3, 9, 20, null, null, 15, 7)), 3, "depth 3");
        check(() -> s.maxDepth(TreeNode.of(1, null, 2)), 2, "depth 2");
        check(() -> s.maxDepth(TreeNode.of()), 0, "empty tree → 0");
        check(() -> s.maxDepth(TreeNode.of(1)), 1, "one node → 1");
        check(() -> s.maxDepth(TreeNode.of(1, 2, 3, 4, 5, 6, 7)), 3, "perfect tree of 7");
        check(() -> s.maxDepth(TreeNode.of(1, 2, null, 3, null, 4)), 4, "left chain of 4");
        check(() -> s.maxDepth(TreeNode.of(1, 2, 3, null, null, null, 4, null, 5)), 4, "deepest path on the right");
        check(() -> s.maxDepth(TreeNode.of(1, 2, 3, 4, null, null, 5, 6, null, null, 7)), 4, "two deep branches");
        check(() -> s.maxDepth(TreeNode.leftChain(10000)), 10000, "10000-node chain (deep recursion)");
        summary();
    }
}
