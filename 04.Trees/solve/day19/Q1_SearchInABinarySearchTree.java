package solve.day19;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 19 · Q1 · Search in a Binary Search Tree · Easy
 * https://leetcode.com/problems/search-in-a-binary-search-tree/
 *
 * Return the subtree rooted at the node with value val, or null.
 *
 * Example 1:
 *   Input:  root = [4,2,7,1,3], val = 2
 *   Output: [2,1,3]
 *   Why:    Return the subtree rooted at 2.
 *
 * Example 2:
 *   Input:  root = [4,2,7,1,3], val = 5
 *   Output: []
 *   Why:    5 is not in the tree, so return null (shown as []).
 *
 * Constraints:
 *   - 1 <= number of nodes <= 5000
 *   - 1 <= Node.val <= 10^7
 *   - root is a valid BST
 *
 * Hint (only after 25 min stuck): Go left if val is smaller, right if larger. Iterative is easy.
 */
public class Q1_SearchInABinarySearchTree {

    public TreeNode searchBST(TreeNode root, int val) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_SearchInABinarySearchTree();
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(4, 2, 7, 1, 3), 2)), list(2, 1, 3), "found 2");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(4, 2, 7, 1, 3), 5)), list(), "5 is missing");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(4, 2, 7, 1, 3), 4)), list(4, 2, 7, 1, 3), "the root itself");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(4, 2, 7, 1, 3), 7)), list(7), "a leaf on the right");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(4, 2, 7, 1, 3), 1)), list(1), "a leaf on the left");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(1), 1)), list(1), "single node, found");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(1), 2)), list(), "single node, missing");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(5, 3, 8, 1, 4, 7, 9), 8)),
                list(8, 7, 9), "subtree with two children");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(10000000), 10000000)), list(10000000), "max value");
        check(() -> TreeNode.toList(s.searchBST(TreeNode.of(64, 32, 96, 16, 48, 80, 112, 8, 24, 40, 56, 72, 88, 104, 120, 4, 12, 20, 28, 36, 44, 52, 60, 68, 76, 84, 92, 100, 108, 116, 124, 2, 6, 10, 14, 18, 22, 26, 30, 34, 38, 42, 46, 50, 54, 58, 62, 66, 70, 74, 78, 82, 86, 90, 94, 98, 102, 106, 110, 114, 118, 122, 126, 1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49, 51, 53, 55, 57, 59, 61, 63, 65, 67, 69, 71, 73, 75, 77, 79, 81, 83, 85, 87, 89, 91, 93, 95, 97, 99, 101, 103, 105, 107, 109, 111, 113, 115, 117, 119, 121, 123, 125, 127), 77)),
                list(77), "balanced BST of 1..127");
        summary();
    }
}
