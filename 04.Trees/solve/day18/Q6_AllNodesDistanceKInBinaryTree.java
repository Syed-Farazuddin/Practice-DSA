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
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        checkUnordered(() -> s.distanceK(root, TreeNode.find(root, 5), 2), list(7, 4, 1), "k = 2 from 5");
        TreeNode single = TreeNode.of(1);
        checkUnordered(() -> s.distanceK(single, single, 3), list(), "nothing that far");
        summary();
    }
}
