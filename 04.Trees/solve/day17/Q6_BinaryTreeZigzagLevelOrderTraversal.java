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
 * Example 1:
 *   Input:  root = [3,9,20,null,null,15,7]
 *   Output: [[3],[20,9],[15,7]]
 *   Why:    Level 1 is read right to left: 20, 9.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 2000
 *   - -100 <= Node.val <= 100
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
        check(() -> s.zigzagLevelOrder(TreeNode.of(3, 9, 20, null, null, 15, 7)),
                lists(new int[][] {{3}, {20, 9}, {15, 7}}), "3 levels");
        check(() -> s.zigzagLevelOrder(TreeNode.of(1)), lists(new int[][] {{1}}), "one node");
        check(() -> s.zigzagLevelOrder(TreeNode.of()), lists(new int[][] {}), "empty");
        check(() -> s.zigzagLevelOrder(TreeNode.of(1, 2, 3)), lists(new int[][] {{1}, {3, 2}}), "two levels");
        check(() -> s.zigzagLevelOrder(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15)),
                lists(new int[][] {{1}, {3, 2}, {4, 5, 6, 7}, {15, 14, 13, 12, 11, 10, 9, 8}}), "4 full levels");
        check(() -> s.zigzagLevelOrder(TreeNode.of(1, 2, 3, 4, null, null, 5)), lists(new int[][] {{1}, {3, 2}, {4, 5}}), "gaps");
        check(() -> s.zigzagLevelOrder(TreeNode.of(1, 2, null, 3, null, 4)),
                lists(new int[][] {{1}, {2}, {3}, {4}}), "left chain");
        check(() -> s.zigzagLevelOrder(TreeNode.of(0, 2, 4, 1, null, 3, -1, 5, 1, null, 6, null, 8)),
                lists(new int[][] {{0}, {4, 2}, {1, 3, -1}, {8, 6, 1, 5}}), "5 levels with gaps");
        summary();
    }
}
