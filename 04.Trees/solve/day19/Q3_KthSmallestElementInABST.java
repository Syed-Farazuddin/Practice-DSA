package solve.day19;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 19 · Q3 · Kth Smallest Element in a BST · Medium
 * https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 *
 * Return the kth smallest value (1-indexed) in the BST.
 *
 * Hint (only after 25 min stuck): Inorder traversal of a BST is sorted. Stop at the kth node.
 */
public class Q3_KthSmallestElementInABST {

    public int kthSmallest(TreeNode root, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_KthSmallestElementInABST();
        check(() -> s.kthSmallest(TreeNode.of(3, 1, 4, null, 2), 1), 1, "k = 1");
        check(() -> s.kthSmallest(TreeNode.of(5, 3, 6, 2, 4, null, null, 1), 3), 3, "k = 3");
        summary();
    }
}
