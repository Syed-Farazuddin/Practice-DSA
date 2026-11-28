package solve.day19;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 19 · Q4 · Lowest Common Ancestor of a Binary Search Tree · Medium
 * https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
 *
 * Same as LCA of a binary tree, but use the BST property.
 *
 * Example 1:
 *   Input:  root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
 *   Output: 6
 *   Why:    2 is on the left of 6, 8 on the right.
 *
 * Example 2:
 *   Input:  root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
 *   Output: 2
 *   Why:    4 is inside 2's subtree, so 2 is the answer.
 *
 * Constraints:
 *   - 2 <= number of nodes <= 10^5
 *   - all values are unique
 *   - p != q, and both exist in the BST
 *
 * Hint (only after 25 min stuck): Both smaller → go left; both larger → go right; otherwise this
 * node splits them.
 */
public class Q4_LowestCommonAncestorOfABinarySearchTree {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_LowestCommonAncestorOfABinarySearchTree();
        check(() -> {
            TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 2), TreeNode.find(root, 8)));
        }, 6, "2 and 8");
        check(() -> {
            TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 2), TreeNode.find(root, 4)));
        }, 2, "2 and 4");
        check(() -> {
            TreeNode root = TreeNode.of(2, 1);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 2), TreeNode.find(root, 1)));
        }, 2, "two nodes");
        check(() -> {
            TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 3), TreeNode.find(root, 5)));
        }, 4, "3 and 5 → 4");
        check(() -> {
            TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 0), TreeNode.find(root, 5)));
        }, 2, "0 and 5 → 2");
        check(() -> {
            TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 7), TreeNode.find(root, 9)));
        }, 8, "7 and 9 → 8");
        check(() -> {
            TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 3), TreeNode.find(root, 9)));
        }, 6, "far apart → root");
        check(() -> {
            TreeNode root = TreeNode.of(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 8), TreeNode.find(root, 6)));
        }, 6, "one of them is the root");
        check(() -> {
            TreeNode root = TreeNode.of(64, 32, 96, 16, 48, 80, 112, 8, 24, 40, 56, 72, 88, 104, 120, 4, 12, 20, 28, 36, 44, 52, 60, 68, 76, 84, 92, 100, 108, 116, 124, 2, 6, 10, 14, 18, 22, 26, 30, 34, 38, 42, 46, 50, 54, 58, 62, 66, 70, 74, 78, 82, 86, 90, 94, 98, 102, 106, 110, 114, 118, 122, 126, 1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49, 51, 53, 55, 57, 59, 61, 63, 65, 67, 69, 71, 73, 75, 77, 79, 81, 83, 85, 87, 89, 91, 93, 95, 97, 99, 101, 103, 105, 107, 109, 111, 113, 115, 117, 119, 121, 123, 125, 127);
            return TreeNode.valOf(s.lowestCommonAncestor(root, TreeNode.find(root, 1), TreeNode.find(root, 127)));
        }, 64, "min and max of a big BST");
        summary();
    }
}
