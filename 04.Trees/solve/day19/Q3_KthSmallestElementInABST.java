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
 * Example 1:
 *   Input:  root = [3,1,4,null,2], k = 1
 *   Output: 1
 *   Why:    Sorted values: 1, 2, 3, 4. The 1st is 1.
 *
 * Constraints:
 *   - 1 <= k <= n <= 10^4
 *   - 0 <= Node.val <= 10^4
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
        check(() -> s.kthSmallest(TreeNode.of(1), 1), 1, "single node");
        check(() -> s.kthSmallest(TreeNode.of(3, 1, 4, null, 2), 4), 4, "k = n: the largest");
        check(() -> s.kthSmallest(TreeNode.of(3, 1, 4, null, 2), 2), 2, "k = 2");
        check(() -> s.kthSmallest(TreeNode.of(5, 3, 6, 2, 4, null, null, 1), 6), 6, "k = 6");
        check(() -> s.kthSmallest(TreeNode.of(2, 1), 2), 2, "root is the answer");
        check(() -> s.kthSmallest(TreeNode.of(63, 31, 95, 15, 47, 79, 111, 7, 23, 39, 55, 71, 87, 103, 119, 3, 11, 19, 27, 35, 43, 51, 59, 67, 75, 83, 91, 99, 107, 115, 123, 1, 5, 9, 13, 17, 21, 25, 29, 33, 37, 41, 45, 49, 53, 57, 61, 65, 69, 73, 77, 81, 85, 89, 93, 97, 101, 105, 109, 113, 117, 121, 125, 0, 2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48, 50, 52, 54, 56, 58, 60, 62, 64, 66, 68, 70, 72, 74, 76, 78, 80, 82, 84, 86, 88, 90, 92, 94, 96, 98, 100, 102, 104, 106, 108, 110, 112, 114, 116, 118, 120, 122, 124, 126), 100),
                99, "balanced BST of 0..126, k = 100");
        summary();
    }
}
