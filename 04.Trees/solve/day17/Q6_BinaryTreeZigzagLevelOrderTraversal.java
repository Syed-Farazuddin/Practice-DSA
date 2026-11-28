package solve.day17;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 17 · Q6 · Binary Tree Zigzag Level Order Traversal · Medium
 * https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
 *
 * Level order, but alternate direction: left→right, then right→left, and so on.
 *
 * Hint (only after 25 min stuck): Same BFS; add to the front of the level list on odd levels (or
 * reverse it).
 */
public class Q6_BinaryTreeZigzagLevelOrderTraversal {

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q6_BinaryTreeZigzagLevelOrderTraversal();
        check(() -> s.zigzagLevelOrder(TreeNode.of(3, 9, 20, null, null, 15, 7)), lists(new int[][] {{3}, {20, 9}, {15, 7}}), "3 levels");
        check(() -> s.zigzagLevelOrder(TreeNode.of(1)), lists(new int[][] {{1}}), "one node");
        summary();
    }
}
