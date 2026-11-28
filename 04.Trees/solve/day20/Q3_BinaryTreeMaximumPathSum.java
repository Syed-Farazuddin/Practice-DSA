package solve.day20;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 20 · Q3 · Binary Tree Maximum Path Sum · Hard
 * https://leetcode.com/problems/binary-tree-maximum-path-sum/
 *
 * A path goes between any two nodes (at least one node). Return the maximum path sum.
 *
 * Hint (only after 25 min stuck): Return the best downward path max(0, ...) to the parent; update
 * the answer with left + node + right.
 */
public class Q3_BinaryTreeMaximumPathSum {

    public int maxPathSum(TreeNode root) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_BinaryTreeMaximumPathSum();
        check(() -> s.maxPathSum(TreeNode.of(1, 2, 3)), 6, "2 → 1 → 3");
        check(() -> s.maxPathSum(TreeNode.of(-10, 9, 20, null, null, 15, 7)), 42, "15 → 20 → 7");
        check(() -> s.maxPathSum(TreeNode.of(-3)), -3, "only negative");
        summary();
    }
}
