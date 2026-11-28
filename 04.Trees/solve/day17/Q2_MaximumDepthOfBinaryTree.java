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
        summary();
    }
}
