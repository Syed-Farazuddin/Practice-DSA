package solve.day19;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 19 · Q2 · Validate Binary Search Tree · Medium
 * https://leetcode.com/problems/validate-binary-search-tree/
 *
 * Is the tree a valid BST (left subtree < node < right subtree, recursively)?
 *
 * Hint (only after 25 min stuck): Pass down (min, max) bounds. Use long or null bounds so
 * Integer.MIN_VALUE works.
 */
public class Q2_ValidateBinarySearchTree {

    public boolean isValidBST(TreeNode root) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_ValidateBinarySearchTree();
        check(() -> s.isValidBST(TreeNode.of(2, 1, 3)), true, "[2,1,3]");
        check(() -> s.isValidBST(TreeNode.of(5, 1, 4, null, null, 3, 6)), false, "4 is in the right subtree of 5");
        check(() -> s.isValidBST(TreeNode.of(5, 4, 6, null, null, 3, 7)), false, "3 is deep in the right subtree of 5");
        summary();
    }
}
