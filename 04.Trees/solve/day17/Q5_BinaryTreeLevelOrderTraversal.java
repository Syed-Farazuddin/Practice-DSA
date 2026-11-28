package solve.day17;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 17 · Q5 · Binary Tree Level Order Traversal · Medium
 * https://leetcode.com/problems/binary-tree-level-order-traversal/
 *
 * Return the values level by level, left to right.
 *
 * Hint (only after 25 min stuck): BFS; the queue size at the start of each loop is the size of the
 * level.
 */
public class Q5_BinaryTreeLevelOrderTraversal {

    public List<List<Integer>> levelOrder(TreeNode root) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_BinaryTreeLevelOrderTraversal();
        check(() -> s.levelOrder(TreeNode.of(3, 9, 20, null, null, 15, 7)), lists(new int[][] {{3}, {9, 20}, {15, 7}}), "3 levels");
        check(() -> s.levelOrder(TreeNode.of(1)), lists(new int[][] {{1}}), "one node");
        check(() -> s.levelOrder(TreeNode.of()), lists(new int[][] {}), "empty");
        summary();
    }
}
