package solve.day18;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 18 · Q6 · All Nodes Distance K in Binary Tree · Medium
 * https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/
 *
 * Return the values of all nodes exactly k edges away from target, in any order.
 *
 * Example 1:
 *   Input:  root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
 *   Output: [1,4,7]
 *   Why:    7 and 4 are two steps down; 1 is up through 3 and back down.
 *
 * Constraints:
 *   - 1 <= number of nodes <= 500
 *   - 0 <= Node.val <= 500, all unique
 *   - 0 <= k <= 1000
 *
 * Hint (only after 25 min stuck): Record each node's parent, then BFS from target treating the
 * tree as an undirected graph.
 */
public class Q6_AllNodesDistanceKInBinaryTree {

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q6_AllNodesDistanceKInBinaryTree();
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
            return s.distanceK(root, TreeNode.find(root, 5), 2);
        }, list(1, 4, 7), "k = 2 from 5");
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(1);
            return s.distanceK(root, TreeNode.find(root, 1), 3);
        }, list(), "nothing that far");
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
            return s.distanceK(root, TreeNode.find(root, 5), 0);
        }, list(5), "k = 0: just the target");
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
            return s.distanceK(root, TreeNode.find(root, 5), 1);
        }, list(2, 3, 6), "k = 1: children and parent");
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
            return s.distanceK(root, TreeNode.find(root, 3), 3);
        }, list(4, 7), "from the root, k = 3");
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
            return s.distanceK(root, TreeNode.find(root, 7), 4);
        }, list(1), "from a deep leaf, k = 4");
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
            return s.distanceK(root, TreeNode.find(root, 8), 2);
        }, list(0, 3), "from 8, k = 2");
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(0, 1, null, 3, 2);
            return s.distanceK(root, TreeNode.find(root, 2), 1);
        }, list(1), "[0,1,null,3,2], target 2, k = 1");
        checkUnordered(() -> {
            TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
            return s.distanceK(root, TreeNode.find(root, 6), 1000);
        }, list(), "k larger than the tree");
        summary();
    }
}
