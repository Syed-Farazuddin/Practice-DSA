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
 * Example 1:
 *   Input:  root = [3,9,20,null,null,15,7]
 *   Output: [[3],[9,20],[15,7]]
 *
 * Example 2:
 *   Input:  root = [1]
 *   Output: [[1]]
 *
 * Constraints:
 *   - 0 <= number of nodes <= 2000
 *   - -1000 <= Node.val <= 1000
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
        check(() -> s.levelOrder(TreeNode.of(3, 9, 20, null, null, 15, 7)),
                lists(new int[][] {{3}, {9, 20}, {15, 7}}), "3 levels");
        check(() -> s.levelOrder(TreeNode.of(1)), lists(new int[][] {{1}}), "one node");
        check(() -> s.levelOrder(TreeNode.of()), lists(new int[][] {}), "empty");
        check(() -> s.levelOrder(TreeNode.of(1, 2)), lists(new int[][] {{1}, {2}}), "left child only");
        check(() -> s.levelOrder(TreeNode.of(1, null, 2)), lists(new int[][] {{1}, {2}}), "right child only");
        check(() -> s.levelOrder(TreeNode.of(1, 2, 3, 4, 5, 6, 7)),
                lists(new int[][] {{1}, {2, 3}, {4, 5, 6, 7}}), "perfect tree of 7");
        check(() -> s.levelOrder(TreeNode.of(1, 2, 3, 4, null, null, 5)),
                lists(new int[][] {{1}, {2, 3}, {4, 5}}), "gaps in the last level");
        check(() -> s.levelOrder(TreeNode.of(1, 2, null, 3, null, 4, null, 5)),
                lists(new int[][] {{1}, {2}, {3}, {4}, {5}}), "chain: one node per level");
        check(() -> s.levelOrder(TreeNode.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15)),
                lists(new int[][] {{1}, {2, 3}, {4, 5, 6, 7}, {8, 9, 10, 11, 12, 13, 14, 15}}), "4 full levels");
        check(() -> s.levelOrder(TreeNode.of(-1000, 1000, -1000)), lists(new int[][] {{-1000}, {1000, -1000}}), "extreme values");
        summary();
    }
}
