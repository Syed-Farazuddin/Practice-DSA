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
        summary();
    }
}
